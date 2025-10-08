package h21;

import java.util.Arrays;

/* loaded from: classes4.dex */
public final class m2 {

    /* renamed from: a, reason: collision with root package name */
    public static final m2 f258245a = new m2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f258246b = oh5.h.a(l2.f258242d);

    /* renamed from: c, reason: collision with root package name */
    public static final String f258247c = "%s_private_infos";

    public final int a(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.sdk.platformtools.r4 r4Var = (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) f258246b).getValue();
        String str = String.format(f258247c, Arrays.copyOf(new Object[]{appId}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        int iN = r4Var.n(str, 0);
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.RequirePrivateInfoLogic", "getExtFlag %s, %d", appId, Integer.valueOf(iN));
        return iN;
    }
}
