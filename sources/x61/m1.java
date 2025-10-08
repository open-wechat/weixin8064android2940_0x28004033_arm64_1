package x61;

import android.bluetooth.BluetoothAdapter;
import java.util.Map;

/* loaded from: classes8.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final m1 f420954d = new m1();

    public m1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        outRes.put("bluetoothEnabled", Boolean.valueOf(defaultAdapter != null ? defaultAdapter.isEnabled() : false));
        return oh5.f0.f319900a;
    }
}
