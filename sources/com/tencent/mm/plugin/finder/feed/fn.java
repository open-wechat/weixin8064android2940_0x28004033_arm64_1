package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class fn implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f100896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100897e;

    public fn(hn hnVar, BaseFinderFeed baseFinderFeed) {
        this.f100896d = hnVar;
        this.f100897e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        hn hnVar = this.f100896d;
        hnVar.getClass();
        BaseFinderFeed feed = this.f100897e;
        kotlin.jvm.internal.o.g(feed, "feed");
        boolean zC0 = feed.C0();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity activity = hnVar.f101370d;
        if (zC0 && !md2.j4.f304079a.C(feed)) {
            g4Var.b(108, R.string.f46338t0, R.raw.icons_outlined_delete);
            kotlin.jvm.internal.o.g(activity, "context");
            if (feed.getFeedObject().isCommentClose() || !v4Var.a0(activity)) {
                g4Var.g(107, activity.getString(R.string.cwf), R.raw.icons_outlined_comment);
            } else {
                g4Var.g(106, activity.getString(R.string.f47285cv4), R.raw.icons_outlined_comment_close);
            }
            if (!hnVar.f101073t.L && (feed.h() == 4 || feed.h() == 2)) {
                g4Var.g(112, activity.getString(R.string.cwi), R.raw.finder_icons_outlined_max_window);
            }
        }
        kotlin.jvm.internal.o.d(g4Var);
        v4Var.j(activity, g4Var, feed);
        if (!feed.C0()) {
            md2.j4 j4Var = md2.j4.f304079a;
            if (j4Var.C(feed)) {
                j4Var.a(g4Var);
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.w4((pp2.qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
            }
            int i16 = hnVar.f101376m;
            if (i16 != 3 && i16 != 1 && i16 != 35) {
                g4Var.g(99, activity.getString(R.string.gyz), R.raw.finder_feed_dislike_new);
            }
            g4Var.g(101, activity.getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        v4Var.l(activity, g4Var, feed);
        fk2.n3.f230498a.b(g4Var);
    }
}
