package t54;

import ht4.o0;
import ht4.u0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class p implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final p f361649d = new p();

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        boolean z16 = true;
        if (u0Var != null && u0Var.f264843b == 2) {
            c0 c0Var = c0.f361611a;
            String strA = tf1.a.a();
            kotlin.jvm.internal.o.f(strA, "username(...)");
            c0.c(c0Var, strA, null, false, 6, null);
        }
        Object obj = u0Var != null ? u0Var.f264845d : null;
        b64.r rVar = obj instanceof b64.r ? (b64.r) obj : null;
        String str2 = rVar != null ? rVar.field_sessionId : null;
        if (str2 != null && !n0.K(str2)) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        c0.c(c0.f361611a, str2, null, false, 6, null);
    }
}
