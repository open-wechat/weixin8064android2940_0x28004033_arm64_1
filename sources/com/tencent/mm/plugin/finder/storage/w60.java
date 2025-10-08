package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class w60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w60 f120593d = new w60();

    public w60() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(5, "\u53d1\u8868\u5b8c\u6210\u540e\u5361\u7247/\u80f6\u56ca\u505c\u7559\u65f6\u957f", null);
        aVar.c(iw1.c0.clicfg_finder_post_tips_succ_stay_duration, false);
        aVar.a("FINDER_POST_TIPS_SUCC_STAY_DURATION", ph5.c0.i(5, 10, 30), ph5.c0.i("5\u79d2(\u9ed8\u8ba4)", "10\u79d2", "30\u79d2"));
        return aVar;
    }
}
