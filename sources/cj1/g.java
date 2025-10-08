package cj1;

import android.bluetooth.BluetoothSocket;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import rd5.t0;

/* loaded from: classes10.dex */
public class g extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f24007a;

    public g(ee5.b bVar, h hVar) {
        super(bVar);
        this.f24007a = null;
        this.f24007a = new WeakReference(hVar);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws IOException {
        h hVar = (h) this.f24007a.get();
        if (hVar == null) {
            m2.e("MicroMsg.exdevice.BluetoothChatThreads", "null == connectTread", null);
            return;
        }
        int i16 = message.what;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            if (!hVar.f24012e) {
                m2.s("MicroMsg.exdevice.ConnectThread", "Remoto device is aready disconnect, just leave", null);
                return;
            }
            try {
                hVar.f24008a.close();
                return;
            } catch (IOException e16) {
                m2.e("MicroMsg.exdevice.ConnectThread", "socket close failed (%s)", e16.toString());
                return;
            }
        }
        m2.j("MicroMsg.exdevice.ConnectThread", "------connectImp------", null);
        if (hVar.f24012e) {
            m2.s("MicroMsg.exdevice.ConnectThread", "Remoto device is aready connect, just leave", null);
            return;
        }
        try {
            if (hVar.f24009b) {
                hVar.f24008a = hVar.f24013f.createRfcommSocketToServiceRecord(e.f23991i);
            } else {
                hVar.f24008a = hVar.f24013f.createInsecureRfcommSocketToServiceRecord(e.f23992j);
            }
            try {
                hVar.f24008a.connect();
                hVar.f24012e = true;
                f fVar = hVar.f24010c;
                e eVar = hVar.f24011d;
                BluetoothSocket bluetoothSocket = hVar.f24008a;
                fVar.getClass();
                m2.j("MicroMsg.exdevice.BluetoothChatSession", "connected", null);
                i iVar = fVar.f24004d;
                if (iVar != null) {
                    iVar.a();
                    fVar.f24004d = null;
                }
                j jVar = fVar.f24005e;
                if (jVar != null) {
                    jVar.f24020d = null;
                    jVar.f24026m = true;
                    synchronized (jVar) {
                        jVar.notify();
                    }
                    jVar.f24023g.clear();
                    jVar.f24022f.clear();
                    fVar.f24005e = null;
                }
                fVar.f24004d = new i(fVar, eVar, bluetoothSocket);
                ((t0) t0.f344539d).p(fVar.f24004d);
                fVar.f24005e = new j(fVar, eVar, bluetoothSocket);
                ((t0) t0.f344539d).p(fVar.f24005e);
                e eVar2 = hVar.f24011d;
                if (eVar2 != null) {
                    eVar2.f23993a.a(hVar.f24010c.f24002b, true);
                }
            } catch (Exception e17) {
                m2.e("MicroMsg.exdevice.ConnectThread", "socket connect failed (%s)", e17.toString());
                try {
                    hVar.f24008a.close();
                } catch (IOException e18) {
                    m2.e("MicroMsg.exdevice.ConnectThread", "Close socket failed!!! (%s)", e18.toString());
                }
                e eVar3 = hVar.f24011d;
                if (eVar3 != null) {
                    eVar3.f23993a.a(hVar.f24010c.f24002b, false);
                }
            }
        } catch (IOException e19) {
            hVar.f24008a = null;
            m2.e("MicroMsg.exdevice.ConnectThread", "createRfcommSocket Failed!!! (%s)", e19.toString());
            e eVar4 = hVar.f24011d;
            if (eVar4 != null) {
                eVar4.f23993a.a(hVar.f24010c.f24002b, false);
            }
        }
    }
}
