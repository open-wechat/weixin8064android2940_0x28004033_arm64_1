package x61;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Build;
import java.util.Map;

/* loaded from: classes8.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final g1 f420939d = new g1();

    public g1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        if (context != null) {
            boolean z16 = true;
            boolean z17 = BluetoothAdapter.getDefaultAdapter() != null;
            if (z17 && Build.VERSION.SDK_INT >= 31) {
                if (!ue.u.b(context, null, "android.permission.BLUETOOTH_CONNECT") && !ue.u.b(context, null, "android.permission.BLUETOOTH_SCAN") && !ue.u.b(context, null, "android.permission.BLUETOOTH_ADVERTISE")) {
                    z16 = false;
                }
                z17 = z16;
            }
            outRes.put("bluetoothAuthorized", i1.a(j1.f420946b, z17));
        }
        return oh5.f0.f319900a;
    }
}
