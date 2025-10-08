package rg2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import pp2.qa;
import x52.nl;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a */
    public static final h f345705a = new h();

    public final void a(BaseFinderFeed feed, long j16, yc2.u1 actionType, String commentscene, String chnlExtra) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareReportUtils", "report21053OnExpose pos: " + j16 + " actionType: " + actionType.f434604d + " commentscene: " + commentscene + " chnlExtra: " + chnlExtra, null);
        nl nlVar = nl.f420402a;
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Hb(feed, actionType, commentscene, chnlExtra, ((Number) ((o32.g) ((oh5.n) nl.D0).getValue()).p()).intValue() == 1 ? feed.getFeedObject().getFeedObject().getSessionBuffer() : "");
    }
}
