package cj1;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a */
    public BluetoothSocket f24008a;

    /* renamed from: b */
    public final boolean f24009b;

    /* renamed from: c */
    public final f f24010c;

    /* renamed from: d */
    public final e f24011d;

    /* renamed from: f */
    public final BluetoothDevice f24013f;

    /* renamed from: e */
    public boolean f24012e = false;

    /* renamed from: g */
    public final q3 f24014g = new g(ee5.b.a("BluetoothChatThreads_handlerThread"), this);

    public h(f fVar, e eVar, BluetoothDevice bluetoothDevice, boolean z16) {
        this.f24011d = eVar;
        this.f24010c = fVar;
        this.f24009b = z16;
        this.f24013f = bluetoothDevice;
    }

    public void a() {
        m2.j("MicroMsg.exdevice.ConnectThread", "------disconnect------", null);
        q3 q3Var = this.f24014g;
        if (!q3Var.sendMessage(q3Var.obtainMessage(1))) {
            m2.e("MicroMsg.exdevice.ConnectThread", "sendMessage = %d failed!!!", 1);
        }
        q3Var.quitSafely();
    }
}
