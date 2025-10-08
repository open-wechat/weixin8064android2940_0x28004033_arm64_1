package nm3;

import android.bluetooth.BluetoothSocket;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final j f312762d;

    /* renamed from: e, reason: collision with root package name */
    public final OutputStream f312763e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f312764f;

    /* renamed from: g, reason: collision with root package name */
    public volatile Runnable f312765g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f312766h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f312767i;

    /* renamed from: m, reason: collision with root package name */
    public final Object f312768m;

    public i(j mSession, BluetoothSocket socket) {
        o.g(mSession, "mSession");
        o.g(socket, "socket");
        this.f312762d = mSession;
        this.f312766h = new LinkedList();
        this.f312767i = new LinkedList();
        this.f312768m = new Object();
        try {
            this.f312763e = socket.getOutputStream();
        } catch (IOException e16) {
            m2.e("MicroMsg.Rtos.SendThread", "output sockets not created", e16);
            this.f312763e = null;
            ((d) this.f312762d.f312770a).j("Can not get write stream");
        }
        this.f312765g = this;
    }

    public final void a() {
        m2.j("MicroMsg.Rtos.SendThread", "SendThread cancel", null);
        this.f312765g = null;
        this.f312764f = true;
        synchronized (this.f312768m) {
            m2.j("MicroMsg.Rtos.SendThread", "mLock.notify", null);
            this.f312768m.notify();
        }
        this.f312767i.clear();
        this.f312766h.clear();
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        m2.j("MicroMsg.Rtos.SendThread", "BEGIN SendThread", null);
        if (this.f312763e == null) {
            return;
        }
        while (true) {
            if (this.f312764f) {
                break;
            }
            if (this.f312765g == null) {
                m2.s("MicroMsg.Rtos.SendThread", "Send thread has been close. just leave", null);
                break;
            }
            if (!this.f312767i.isEmpty()) {
                byte[] bArr = (byte[]) this.f312767i.pop();
                if (bArr != null) {
                    if (!(bArr.length == 0)) {
                        try {
                            OutputStream outputStream = this.f312763e;
                            o.d(outputStream);
                            outputStream.write(bArr);
                            ((d) this.f312762d.f312770a).k(true, bArr.length);
                        } catch (IOException unused) {
                            ((d) this.f312762d.f312770a).k(false, bArr.length);
                        }
                    }
                }
                ((d) this.f312762d.f312770a).k(false, 0);
            } else if (this.f312766h.isEmpty()) {
                synchronized (this.f312768m) {
                    if (this.f312766h.isEmpty()) {
                        try {
                            this.f312768m.wait();
                        } catch (InterruptedException e16) {
                            m2.n("MicroMsg.Rtos.SendThread", e16, "", new Object[0]);
                        }
                    }
                }
            } else {
                synchronized (this.f312768m) {
                    if (true ^ this.f312766h.isEmpty()) {
                        this.f312767i.addAll(this.f312766h);
                        this.f312766h.clear();
                    }
                }
            }
        }
        m2.j("MicroMsg.Rtos.SendThread", "FINISH SendThread", null);
    }
}
