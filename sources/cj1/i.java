package cj1;

import android.bluetooth.BluetoothSocket;
import com.tencent.mm.sdk.platformtools.m2;
import dj1.k;
import dj1.n;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public final class i implements de5.h {

    /* renamed from: d */
    public final BluetoothSocket f24015d;

    /* renamed from: e */
    public final InputStream f24016e;

    /* renamed from: f */
    public final f f24017f;

    /* renamed from: g */
    public final e f24018g;

    /* renamed from: h */
    public volatile boolean f24019h = false;

    public i(f fVar, e eVar, BluetoothSocket bluetoothSocket) {
        this.f24015d = bluetoothSocket;
        this.f24017f = fVar;
        this.f24018g = eVar;
        this.f24016e = null;
        try {
            this.f24016e = bluetoothSocket.getInputStream();
        } catch (IOException e16) {
            this.f24016e = null;
            m2.e("MicroMsg.exdevice.RecvThread", "socket.getInputStream failed!!! (%s)", e16.toString());
        }
    }

    public void a() throws IOException {
        m2.j("MicroMsg.exdevice.RecvThread", "------cancel------", null);
        if (this.f24019h) {
            m2.s("MicroMsg.exdevice.RecvThread", "Cancel is done aready, just leave", null);
            return;
        }
        this.f24019h = true;
        try {
            this.f24015d.close();
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.RecvThread", "close() of connect socket failed", e16);
        }
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "BluetoothChatSession_recv";
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        m2.j("MicroMsg.exdevice.RecvThread", "BEGIN RecvThread", null);
        if (this.f24016e == null) {
            m2.e("MicroMsg.exdevice.RecvThread", "socket.getInputStream failed!!! Just Leave", null);
            return;
        }
        byte[] bArr = new byte[2048];
        while (!this.f24019h) {
            try {
                int i16 = this.f24016e.read(bArr);
                if (i16 > 0) {
                    m2.j("MicroMsg.exdevice.RecvThread", "------On data receivce------data length = %d", Integer.valueOf(i16));
                    ew1.i.b(bArr, i16);
                    byte[] bArr2 = new byte[i16];
                    System.arraycopy(bArr, 0, bArr2, 0, i16);
                    e eVar = this.f24018g;
                    if (eVar != null) {
                        c cVar = eVar.f23993a;
                        long j16 = this.f24017f.f24002b;
                        dj1.d dVar = (dj1.d) cVar;
                        dVar.getClass();
                        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BC onRecv*** sessionId = " + j16, null);
                        nh5.a.g(null, n.a(dVar.f211889a, 1, 1, 0, new k(j16, bArr2)));
                    }
                }
            } catch (IOException e16) {
                m2.e("MicroMsg.exdevice.RecvThread", "mInStream.read Failed!!! (%s)", e16.toString());
                try {
                    this.f24015d.close();
                    return;
                } catch (IOException e17) {
                    m2.e("MicroMsg.exdevice.RecvThread", "Close socket failed!!! (%s)", e17.toString());
                    return;
                }
            }
        }
        m2.s("MicroMsg.exdevice.RecvThread", "Cancel is called while receiving data, just leave", null);
    }
}
