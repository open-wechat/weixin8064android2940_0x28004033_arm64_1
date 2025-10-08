package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class za extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final za f120751d = new za();

    public za() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        boolean z17 = true;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        q32.a aVar = new q32.a(z17, "\u662f\u5426\u4fee\u590d\u89c6\u9891\u53f7\u670b\u53cb\u70b9\u8d5e\u6c14\u6ce1\u5c55\u793a\u4e0d\u51fa\u95ee\u9898", "FINDER_FIX_FRIEND_TAB_LIKE_TIPS_SHOW");
        o32.g.d(aVar, iw1.c0.clicfg_finder_fix_friend_tab_like_tips_show, false, 2, null);
        return aVar;
    }
}
