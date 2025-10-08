package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class xn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final xn f120666d = new xn();

    public xn() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        s32.a aVar = new s32.a(10000L, "\u5206\u4eab\u5b8c\u64ad\u4e0b\u62c9\u5f15\u5bfc\u5c55\u793a\u65f6\u957f");
        aVar.a("FINDER_SHARE_POPUP_PULL_TIPS_DURATION", ph5.c0.i(3000L, 10000L), ph5.c0.i("3\u79d2", "10\u79d2"));
        o32.g.d(aVar, iw1.d0.clicfg_finder_share_popup_pull_tips_duration, false, 2, null);
        return aVar;
    }
}
