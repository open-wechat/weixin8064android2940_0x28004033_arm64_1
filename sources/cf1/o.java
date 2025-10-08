package cf1;

import com.tencent.unit_rc.BaseObject;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.v3;
import kotlinx.coroutines.y0;

/* loaded from: classes3.dex */
public final class o extends BaseObject implements b94.h0 {

    /* renamed from: e, reason: collision with root package name */
    public static boolean f23345e;

    /* renamed from: d, reason: collision with root package name */
    public static final o f23344d = new o();

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f23346f = true;

    @Override // b94.h0
    public void K0(long j16, di5.a aVar) {
        if (f23346f) {
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            try {
                kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new n(j16, aVar, null), 3, null);
            } catch (v3 unused) {
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }
    }

    @Override // b94.h0
    public void O(boolean z16) {
        f23346f = z16;
    }

    @Override // b94.h0
    public boolean Q0() {
        return f23346f;
    }
}
