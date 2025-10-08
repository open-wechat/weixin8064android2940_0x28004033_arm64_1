package nm3;

import android.bluetooth.BluetoothSocket;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final j f312758d;

    /* renamed from: e, reason: collision with root package name */
    public final BluetoothSocket f312759e;

    /* renamed from: f, reason: collision with root package name */
    public final InputStream f312760f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f312761g;

    public h(j mSession, BluetoothSocket mSocket) {
        o.g(mSession, "mSession");
        o.g(mSocket, "mSocket");
        this.f312758d = mSession;
        this.f312759e = mSocket;
        this.f312760f = null;
        try {
            this.f312760f = mSocket.getInputStream();
        } catch (IOException e16) {
            this.f312760f = null;
            m2.e("MicroMsg.Rtos.RecvThread", "socket.getInputStream failed!!! (%s)", e16.toString());
            ((d) this.f312758d.f312770a).j("Can not get read stream");
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        j jVar = this.f312758d;
        m2.j("MicroMsg.Rtos.RecvThread", "BEGIN RecvThread", null);
        InputStream inputStream = this.f312760f;
        if (inputStream == null) {
            m2.e("MicroMsg.Rtos.RecvThread", "socket.getInputStream failed!!! Just Leave", null);
            return;
        }
        byte[] bArr = new byte[Task.EXTRAS_LIMIT_BYTES];
        while (!this.f312761g) {
            try {
                o.d(inputStream);
                int i16 = inputStream.read(bArr);
                if (i16 > 0) {
                    byte[] bArr2 = new byte[i16];
                    System.arraycopy(bArr, 0, bArr2, 0, i16);
                    d dVar = (d) jVar.f312770a;
                    dVar.getClass();
                    m2.j("MicroMsg.Rtos.RtosBCChannel", "recv--------, data size = " + Integer.valueOf(i16), null);
                    c cVar = dVar.f312748g;
                    cVar.sendMessage(cVar.obtainMessage(4, bArr2));
                }
            } catch (IOException e16) {
                m2.e("MicroMsg.Rtos.RecvThread", "mInStream.read Failed!!! (%s)", e16.toString());
                ((d) jVar.f312770a).i();
                try {
                    this.f312759e.close();
                    return;
                } catch (IOException e17) {
                    m2.e("MicroMsg.Rtos.RecvThread", "Close socket failed!!! (%s)", e17.toString());
                    return;
                }
            }
        }
        m2.s("MicroMsg.Rtos.RecvThread", "Cancel is called while receiving data, just leave", null);
    }
}
