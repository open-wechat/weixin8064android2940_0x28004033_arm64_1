package t54;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;

/* loaded from: classes9.dex */
public final class n implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final n f361647d = new n();

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        m2.j("MicroMsg.TextStatus.TextStatusEventCenter", "conversation notify " + str, null);
        c0 c0Var = c0.f361611a;
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        c0.c(c0Var, strA, null, false, 6, null);
    }
}
