package com.tencent.mm.feature.emoji;

@cv4.b
/* loaded from: classes6.dex */
public class la extends bv4.w implements com.tencent.mm.feature.emoji.api.u6 {
    public boolean aa(Runnable runnable, long j16) {
        if (runnable == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = uu0.e.f375660d;
        if (q3Var == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(q3Var != null);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[1] = new com.tencent.mm.sdk.platformtools.c4();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GIF.SubCoreGIF", "check decoder thread available fail, handler[%B] stack[%s]", objArr);
            com.tencent.mm.sdk.platformtools.q3 q3Var2 = uu0.e.f375660d;
            if (q3Var2 != null) {
                q3Var2.removeCallbacksAndMessages(null);
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var3 = new com.tencent.mm.sdk.platformtools.q3("GIF-Decoder");
            uu0.e.f375660d = q3Var3;
            q3Var3.setLogging(false);
        }
        if (j16 > 0) {
            uu0.e.f375660d.postDelayed(runnable, j16);
        } else {
            uu0.e.f375660d.post(runnable);
        }
        return true;
    }
}
