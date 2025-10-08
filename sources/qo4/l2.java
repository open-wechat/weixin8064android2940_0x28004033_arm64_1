package qo4;

/* loaded from: classes9.dex */
public class l2 {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f338537c;

    /* renamed from: a, reason: collision with root package name */
    public boolean f338538a = false;

    /* renamed from: b, reason: collision with root package name */
    public final String f338539b;

    public l2(String str) {
        this.f338539b = "";
        this.f338539b = str;
    }

    public final boolean a(String str) {
        boolean z16 = f338537c;
        String str2 = this.f338539b;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SplashOptimizing", "[%s], check cancel", str2);
            return false;
        }
        if (!this.f338538a) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SplashOptimizing", "[%s], recreate activity, skip this %s", str2, str);
        return true;
    }
}
