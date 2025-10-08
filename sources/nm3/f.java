package nm3;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final j f312754a;

    /* renamed from: b, reason: collision with root package name */
    public final BluetoothDevice f312755b;

    /* renamed from: c, reason: collision with root package name */
    public BluetoothSocket f312756c;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f312757d;

    public f(j mSession, BluetoothDevice mDevice) {
        o.g(mSession, "mSession");
        o.g(mDevice, "mDevice");
        this.f312754a = mSession;
        this.f312755b = mDevice;
        this.f312757d = new e("RtosBluetoothThreads_handlerThread", this);
    }

    public final void a() {
        m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "------disconnect------", null);
        q3 q3Var = this.f312757d;
        if (!q3Var.sendMessage(q3Var.obtainMessage(1))) {
            m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "sendMessage = %d failed!!!", 1);
        }
        q3Var.quitSafely();
    }

    public final void b(Exception e16) {
        o.g(e16, "e");
        m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "socket connect failed (" + e16 + ')', null);
        try {
            BluetoothSocket bluetoothSocket = this.f312756c;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
            }
        } catch (IOException e17) {
            m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "Close socket failed!!! (" + e17 + ')', null);
        } catch (NullPointerException e18) {
            m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "Close socket null!!! (" + e18 + ')', null);
        }
        ((d) this.f312754a.f312770a).i();
    }
}
