package t54;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;

/* loaded from: classes9.dex */
public final class o implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o f361648d = new o();

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        boolean z16 = false;
        if (u0Var != null && u0Var.f264843b == 2) {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.TextStatus.TextStatusEventCenter", "greeting notify", null);
            c0 c0Var = c0.f361611a;
            String strA = tf1.a.a();
            kotlin.jvm.internal.o.f(strA, "username(...)");
            c0.c(c0Var, strA, null, false, 6, null);
        }
    }
}
