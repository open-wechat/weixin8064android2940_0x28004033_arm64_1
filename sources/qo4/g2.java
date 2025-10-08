package qo4;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;

/* loaded from: classes6.dex */
public final class g2 {

    /* renamed from: a */
    public static final oh5.g f338509a = oh5.h.a(f2.f338504d);

    public static final void a(String str, boolean z16, String str2) {
        try {
            if (((Number) ((oh5.n) f338509a).getValue()).longValue() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSDKLaunchWXMiniProgramHelper", "cacheWXMiniProgramJumpResult cacheTime <= 0", null);
                return;
            }
            boolean z17 = true;
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            r4 r4VarH = r4.H("opensdk_launch_miniprogram_cache");
            kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
            y3 y3Var = new y3(r4VarH, 604800L);
            String str3 = "link" + str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSDKLaunchWXMiniProgramHelper", "cacheWXMiniProgramJumpResult key:" + str + ", jumpSuccess:" + z16 + ", deepLink:" + str2 + ", deepLinkKey:" + str3, null);
            if (!z16) {
                ((r4) y3Var.i()).y(str, 0L);
                return;
            }
            ((r4) y3Var.i()).y(str, System.currentTimeMillis());
            if (str2 != null && !wk5.n0.K(str2)) {
                z17 = false;
            }
            if (z17) {
                ((r4) y3Var.i()).A(str3, "");
            } else {
                ((r4) y3Var.i()).A(str3, str2);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenSDKLaunchWXMiniProgramHelper", e16, "", new Object[0]);
        }
    }
}
