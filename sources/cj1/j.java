package cj1;

import android.bluetooth.BluetoothSocket;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class j implements de5.h {

    /* renamed from: d */
    public volatile Runnable f24020d;

    /* renamed from: e */
    public final OutputStream f24021e;

    /* renamed from: h */
    public final f f24024h;

    /* renamed from: i */
    public final e f24025i;

    /* renamed from: f */
    public final LinkedList f24022f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f24023g = new LinkedList();

    /* renamed from: m */
    public volatile boolean f24026m = false;

    public j(f fVar, e eVar, BluetoothSocket bluetoothSocket) throws IOException {
        this.f24020d = null;
        this.f24021e = null;
        this.f24024h = null;
        this.f24025i = null;
        this.f24024h = fVar;
        this.f24025i = eVar;
        try {
            OutputStream outputStream = bluetoothSocket.getOutputStream();
            this.f24020d = this;
            this.f24021e = outputStream;
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.SendThread", "temp sockets not created", e16);
            this.f24021e = null;
            if (this.f24025i != null) {
                this.f24025i.f23993a.b(this.f24024h.f24002b, 11, "Can not get write stream");
            }
        }
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "BluetoothChatSession_send";
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        m2.j("MicroMsg.exdevice.SendThread", "BEGIN SendThread", null);
        if (this.f24021e == null) {
            return;
        }
        while (!this.f24026m) {
            if (this.f24020d == null) {
                m2.s("MicroMsg.exdevice.SendThread", "Send thread has been close. just leave", null);
                return;
            }
            if (!this.f24023g.isEmpty()) {
                try {
                    this.f24021e.write((byte[]) this.f24023g.pop());
                    e eVar = this.f24025i;
                    if (eVar != null) {
                        eVar.f23993a.c(this.f24024h.f24002b, true);
                    }
                } catch (IOException unused) {
                    e eVar2 = this.f24025i;
                    if (eVar2 != null) {
                        eVar2.f23993a.c(this.f24024h.f24002b, false);
                    }
                }
            } else if (this.f24022f.isEmpty()) {
                synchronized (this) {
                    try {
                        wait();
                    } catch (InterruptedException e16) {
                        m2.n("MicroMsg.exdevice.SendThread", e16, "", new Object[0]);
                        m2.s("MicroMsg.exdevice.SendThread", "BluetoothChatThread_SendRunnable InterruptedException...", null);
                    }
                }
            } else {
                synchronized (this.f24022f) {
                    nh5.a.g(null, this.f24023g.addAll(this.f24022f));
                    this.f24022f.clear();
                }
            }
        }
    }
}
