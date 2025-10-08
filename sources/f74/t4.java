package f74;

import com.tencent.unit_rc.BaseObject;

/* loaded from: classes3.dex */
public final class t4 extends BaseObject implements b94.h0 {

    /* renamed from: e */
    public static boolean f226982e;

    /* renamed from: d */
    public static final t4 f226981d = new t4();

    /* renamed from: f */
    public static volatile boolean f226983f = true;

    @Override // b94.h0
    public void K0(long j16, di5.a aVar) {
        v4.e("waitForPluginAttached: " + j16, "TingFlutterPluginHelperImpl");
        if (f226983f) {
            v4.e("waitForPluginAttached: attached", "TingFlutterPluginHelperImpl");
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        try {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new s4(j16, aVar, null), 3, null);
        } catch (kotlinx.coroutines.v3 unused) {
            v4.e("waitForPluginAttached: timeout", "TingFlutterPluginHelperImpl");
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // b94.h0
    public void O(boolean z16) {
        v4.e("setPluginAttached: " + z16, "TingFlutterPluginHelperImpl");
        f226983f = z16;
    }

    @Override // b94.h0
    public boolean Q0() {
        v4.e("getPluginAttached: " + f226983f, "TingFlutterPluginHelperImpl");
        return f226983f;
    }
}
