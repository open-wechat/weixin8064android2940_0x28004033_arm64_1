package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class tj implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f103228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103229e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103230f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f103231g;

    public tj(zk zkVar, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f103228d = zkVar;
        this.f103229e = baseFinderFeed;
        this.f103230f = i1Var;
        this.f103231g = s0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.d(g4Var);
        zk zkVar = this.f103228d;
        zkVar.getClass();
        BaseFinderFeed feed = this.f103229e;
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.ui.widget.dialog.i1 sheet = this.f103230f;
        kotlin.jvm.internal.o.g(sheet, "sheet");
        c75.s0 holder = this.f103231g;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean zIsNativeDramaFeedLock = feed.getFeedObject().isNativeDramaFeedLock();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity mMActivity = zkVar.f105435d;
        if (zIsNativeDramaFeedLock) {
            v4Var.y(mMActivity, g4Var, feed);
            return;
        }
        if (com.tencent.mm.ui.oj.y()) {
            if (com.tencent.mm.ui.oj.z(mMActivity.getTaskId())) {
                g4Var.g(117, mMActivity.getString(R.string.b9c), R.raw.icons_outlined_merge);
            } else {
                g4Var.g(117, mMActivity.getString(R.string.jjg), R.raw.icons_outlined_sperated);
            }
        }
        v4Var.j(mMActivity, g4Var, feed);
        v4Var.r(mMActivity, g4Var, feed);
        v4Var.o(mMActivity, g4Var, feed);
        sf2.r1 r1Var = feed instanceof sf2.r1 ? (sf2.r1) feed : null;
        if (r1Var != null && r1Var.L1()) {
            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_FINDER_BULLET_SWITCH_BOOLEAN, true)) {
                g4Var.g(301, mMActivity.getString(R.string.gyu), R.raw.bullet_screen_off_regular);
            } else {
                g4Var.g(302, mMActivity.getString(R.string.gyy), R.raw.bullet_screen_on_regular);
            }
        }
        v4Var.x(zkVar.f105435d, feed, g4Var, sheet, 200);
        v4Var.w(mMActivity, feed, g4Var);
        if (!j42.w.i(feed)) {
            g4Var.g(99, mMActivity.getString(R.string.gyz), R.raw.finder_feed_dislike_new);
            g4Var.g(101, mMActivity.getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        v4Var.l(mMActivity, g4Var, feed);
        if (j42.w.i(feed)) {
            v4Var.s(mMActivity, g4Var, feed);
            v4Var.g(mMActivity, g4Var, feed);
        }
        v4Var.G(mMActivity, feed, g4Var);
        fk2.n3.f230498a.b(g4Var);
    }
}
