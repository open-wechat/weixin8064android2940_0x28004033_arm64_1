package com.tencent.mm.pluginsdk.ui.tools;

import nt0.kc;
import nt0.s9;

/* loaded from: classes7.dex */
public abstract class p0 {

    /* renamed from: a */
    public static com.tencent.mm.sdk.platformtools.r4 f181379a;

    /* renamed from: b */
    public static String f181380b;

    static {
        try {
            boolean zA = rg0.j1.a();
            if (zA && f181379a == null) {
                f181379a = com.tencent.mm.sdk.platformtools.r4.H(nt0.w1.s() + "mmkv_biz_half_chatting_util");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizHalfScreenChattingUtil", "checkInitMMKV accReady:" + zA + ", mmkv: " + f181379a, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizHalfScreenChattingUtil", e16, "checkInitMMKV exception", new Object[0]);
        }
    }

    public static final void a() {
        com.tencent.mm.sdk.platformtools.r4 r4Var;
        try {
            String str = f181380b;
            boolean z16 = true;
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            long jA = kc.a();
            String str2 = "early" + f181380b;
            String str3 = "late" + f181380b;
            com.tencent.mm.sdk.platformtools.r4 r4Var2 = f181379a;
            if (r4Var2 == null || r4Var2.f(str2)) {
                z16 = false;
            }
            if (z16 && (r4Var = f181379a) != null) {
                r4Var.putLong(str2, jA);
            }
            com.tencent.mm.sdk.platformtools.r4 r4Var3 = f181379a;
            if (r4Var3 != null) {
                r4Var3.putLong(str3, jA);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizHalfScreenChattingUtil", "markSendMsgFromBizArticle  articleIdentity:" + f181380b, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizHalfScreenChattingUtil", e16, "markSendMsgFromBizArticle", new Object[0]);
        }
    }

    public static final void b(String str, String str2) {
        f181380b = str;
        s9.f314458f = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizHalfScreenChattingUtil", "setMPPageIdentityData  articleIdentity:" + str + "  identity:" + str2, null);
    }
}
