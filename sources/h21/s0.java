package h21;

/* loaded from: classes6.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.r4 f258367a = com.tencent.mm.sdk.platformtools.r4.H("com.tencent.mm.plugin.appbrand.config.AppDebugInfoHelper");

    public static boolean a(String str) {
        com.tencent.mm.sdk.platformtools.r4 r4Var = f258367a;
        boolean z16 = r4Var.getBoolean(str + "ENABLE_AUDITS_FLAG", false);
        r4Var.putBoolean(str + "ENABLE_AUDITS_FLAG", false);
        return z16;
    }

    public static void b(String str, boolean z16) {
        f258367a.putBoolean(str + "_AppDebugEnabled", z16);
    }
}
