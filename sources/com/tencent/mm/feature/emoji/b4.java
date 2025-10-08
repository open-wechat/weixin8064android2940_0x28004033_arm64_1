package com.tencent.mm.feature.emoji;

import com.tencent.mm.api.IEmojiInfo;

@cv4.b
/* loaded from: classes4.dex */
public final class b4 extends bv4.w implements com.tencent.mm.feature.emoji.api.s6 {

    /* renamed from: d, reason: collision with root package name */
    public final qq.j f62380d = new qq.j();

    public String aa(IEmojiInfo iEmojiInfo) {
        kotlin.jvm.internal.o.g(iEmojiInfo, "iEmojiInfo");
        qq.j jVar = this.f62380d;
        jVar.getClass();
        String strD = jVar.d(iEmojiInfo);
        if (strD != null) {
            return strD;
        }
        qq.k kVarE = jVar.e(iEmojiInfo);
        if (kVarE.f338871a.length() > 0) {
            com.tencent.mm.feature.emoji.api.t6 t6Var = (com.tencent.mm.feature.emoji.api.t6) bv4.n0.c(com.tencent.mm.feature.emoji.api.t6.class);
            String md52 = iEmojiInfo.getMd5();
            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
            String strSa = ((f4) t6Var).sa(md52, kVarE.f338871a);
            if (com.tencent.mm.vfs.w6.k(strSa)) {
                com.tencent.mm.sdk.platformtools.m2.j("EmoticonThumbImageMgr", "get existing external downloaded thumb path. md5: " + iEmojiInfo.getMd5(), null);
                return strSa;
            }
        }
        return null;
    }
}
