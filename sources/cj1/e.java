package cj1;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: i, reason: collision with root package name */
    public static final UUID f23991i = UUID.fromString("e5b152ed-6b46-09e9-4678-665e9a972cbc");

    /* renamed from: j, reason: collision with root package name */
    public static final UUID f23992j = UUID.fromString("e5b152ed-6b46-09e9-4678-665e9a972cbc");

    /* renamed from: a, reason: collision with root package name */
    public c f23993a;

    /* renamed from: b, reason: collision with root package name */
    public BluetoothAdapter f23994b;

    /* renamed from: d, reason: collision with root package name */
    public Context f23996d;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f23997e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f23999g = false;

    /* renamed from: h, reason: collision with root package name */
    public final BroadcastReceiver f24000h = new a(this);

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f23995c = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f23998f = new b(this);

    public e(q3 q3Var) {
        this.f23997e = new q3(q3Var.getSerialTag());
    }

    public boolean a() {
        nh5.a.g(null, this.f23999g);
        return this.f23994b != null;
    }

    public boolean b(boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothChatManager", "scanDevices".concat(z16 ? "true" : "false"), null);
        nh5.a.g(null, this.f23999g);
        if (!a()) {
            m2.e("MicroMsg.exdevice.BluetoothChatManager", "BC Unsupport!!!", null);
            return false;
        }
        if (!z16) {
            return c();
        }
        if (this.f23994b.isDiscovering() && !c()) {
            return false;
        }
        m2.j("MicroMsg.exdevice.BluetoothChatManager", "[BluetoothTrace] start scan", null);
        m2.n("MicroMsg.exdevice.BluetoothChatManager", new Throwable(), "[BluetoothTrace] startDiscovery stacktrace", new Object[0]);
        if (((Boolean) ie0.a.j(this.f23994b, "com/tencent/mm/plugin/bluetooth/sdk/classic/BluetoothChatManager", "scanDevices", "(Z)Z", "android/bluetooth/BluetoothAdapter", "startDiscovery", "()Z")).booleanValue()) {
            this.f23997e.postDelayed(this.f23998f, 10000L);
            return true;
        }
        m2.e("MicroMsg.exdevice.BluetoothChatManager", "mAdapter.startDiscovery() Failed", null);
        return false;
    }

    public final boolean c() {
        if (!this.f23994b.isDiscovering()) {
            return true;
        }
        if (this.f23994b.cancelDiscovery()) {
            this.f23997e.removeCallbacks(this.f23998f);
            return true;
        }
        m2.e("MicroMsg.exdevice.BluetoothChatManager", "mAdapter.cancelDiscovery Failed!!!", null);
        return false;
    }
}
