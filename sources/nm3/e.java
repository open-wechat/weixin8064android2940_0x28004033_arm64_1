package nm3;

import android.bluetooth.BluetoothSocket;
import android.os.Build;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import rd5.t0;
import rd5.u0;

/* loaded from: classes10.dex */
public final class e extends q3 {

    /* renamed from: a */
    public final WeakReference f312753a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String name, f context) {
        super(name);
        o.g(name, "name");
        o.g(context, "context");
        this.f312753a = new WeakReference(context);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) throws IOException {
        o.g(msg, "msg");
        f fVar = (f) this.f312753a.get();
        m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "handleMessage " + msg.what, null);
        int i16 = msg.what;
        if (i16 != 0) {
            if (i16 == 1 && fVar != null) {
                try {
                    try {
                        try {
                            m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "begin close socket", null);
                            BluetoothSocket bluetoothSocket = fVar.f312756c;
                            if (bluetoothSocket != null) {
                                bluetoothSocket.close();
                            }
                        } catch (IOException e16) {
                            m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "socket close failed (%s)", e16.toString());
                        }
                    } catch (NullPointerException e17) {
                        m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "Close socket null!!! (" + e17 + ')', null);
                    }
                    return;
                } finally {
                    fVar.f312756c = null;
                }
            }
            return;
        }
        if (fVar != null) {
            if (Build.VERSION.SDK_INT >= 31 && u3.j.a(a3.f181960a, "android.permission.BLUETOOTH_CONNECT") != 0) {
                m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "don`t have bluetooth connect permission", null);
                return;
            }
            try {
                BluetoothSocket bluetoothSocketCreateInsecureRfcommSocketToServiceRecord = fVar.f312755b.createInsecureRfcommSocketToServiceRecord(j.f312769e);
                fVar.f312756c = bluetoothSocketCreateInsecureRfcommSocketToServiceRecord;
                if (bluetoothSocketCreateInsecureRfcommSocketToServiceRecord == null) {
                    m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "createRfcommSocket Failed: null", null);
                    ((d) fVar.f312754a.f312770a).j("Can not createRfcommSocket");
                    ((d) fVar.f312754a.f312770a).i();
                    return;
                }
                try {
                    m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "begin socket connect()", null);
                    ((d) fVar.f312754a.f312770a).h();
                    bluetoothSocketCreateInsecureRfcommSocketToServiceRecord.connect();
                    d dVar = (d) fVar.f312754a.f312770a;
                    dVar.getClass();
                    m2.j("MicroMsg.Rtos.RtosBCChannel", "onConnected", null);
                    dVar.f312750i = false;
                    dVar.f312749h = true;
                    dVar.f312751j.a();
                    c cVar = dVar.f312748g;
                    cVar.sendMessage(cVar.obtainMessage(5));
                    m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "startWorkThread", null);
                    j jVar = fVar.f312754a;
                    jVar.getClass();
                    h hVar = jVar.f312772c;
                    if (hVar != null) {
                        m2.j("MicroMsg.Rtos.RecvThread", "RecvRunnable cancel", null);
                        if (hVar.f312761g) {
                            m2.s("MicroMsg.Rtos.RecvThread", "Cancel is done aready, just leave", null);
                        } else {
                            hVar.f312761g = true;
                        }
                    }
                    jVar.f312772c = null;
                    i iVar = jVar.f312773d;
                    if (iVar != null) {
                        iVar.a();
                    }
                    jVar.f312773d = null;
                    jVar.f312772c = new h(jVar, bluetoothSocketCreateInsecureRfcommSocketToServiceRecord);
                    u0 u0Var = t0.f344539d;
                    h hVar2 = jVar.f312772c;
                    o.d(hVar2);
                    ((t0) u0Var).p(hVar2);
                    jVar.f312773d = new i(jVar, bluetoothSocketCreateInsecureRfcommSocketToServiceRecord);
                    u0 u0Var2 = t0.f344539d;
                    i iVar2 = jVar.f312773d;
                    o.d(iVar2);
                    ((t0) u0Var2).p(iVar2);
                } catch (IOException e18) {
                    fVar.b(e18);
                } catch (NullPointerException e19) {
                    fVar.b(e19);
                } catch (SecurityException e26) {
                    fVar.b(e26);
                }
            } catch (IOException e27) {
                fVar.f312756c = null;
                m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "createRfcommSocket Failed!!! (" + e27 + ')', null);
                ((d) fVar.f312754a.f312770a).j("Can not createRfcommSocket");
                ((d) fVar.f312754a.f312770a).i();
            }
        }
    }
}
