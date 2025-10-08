package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public interface tn {
    static /* synthetic */ void b(tn tnVar, boolean z16, int i16, sn snVar, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGiftCallback");
        }
        tnVar.a(z16, i16, snVar, str, (i18 & 16) != 0 ? null : l16, i17, str2, (i18 & 128) != 0 ? null : str3, (i18 & 256) != 0 ? null : v1Var);
    }

    void a(boolean z16, int i16, sn snVar, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var);
}
