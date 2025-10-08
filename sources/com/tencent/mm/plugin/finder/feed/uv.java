package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class uv implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f104998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f104999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105001g;

    public uv(yx yxVar, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f104998d = yxVar;
        this.f104999e = baseFinderFeed;
        this.f105000f = i1Var;
        this.f105001g = s0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        yx yxVar = this.f104998d;
        yxVar.getClass();
        BaseFinderFeed baseFinderFeed = this.f104999e;
        boolean zC0 = baseFinderFeed.C0();
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity activity = yxVar.f105314g;
        c75.s0 s0Var = this.f105001g;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f105000f;
        if (zC0) {
            if (!md2.j4.f304079a.C(baseFinderFeed)) {
                kotlin.jvm.internal.o.d(g4Var);
                v4Var.s(activity, g4Var, baseFinderFeed);
                v4Var.g(activity, g4Var, baseFinderFeed);
                g4Var.b(108, R.string.f46338t0, R.raw.icons_outlined_delete);
                v4Var.d(activity, baseFinderFeed, g4Var);
                v4Var.l(activity, g4Var, baseFinderFeed);
                v4Var.c(activity, g4Var, baseFinderFeed);
                v4Var.z(activity, baseFinderFeed, g4Var);
                v4Var.G(activity, baseFinderFeed, g4Var);
                yx.r0(yxVar, baseFinderFeed, g4Var, i1Var, s0Var);
            }
        } else {
            if (baseFinderFeed.getFeedObject().isNativeDramaFeedLock()) {
                kotlin.jvm.internal.o.d(g4Var);
                v4Var.y(activity, g4Var, baseFinderFeed);
                return;
            }
            kotlin.jvm.internal.o.d(g4Var);
            yx.r0(yxVar, baseFinderFeed, g4Var, i1Var, s0Var);
            v4Var.w(activity, baseFinderFeed, g4Var);
            md2.j4 j4Var = md2.j4.f304079a;
            if (j4Var.C(baseFinderFeed)) {
                j4Var.a(g4Var);
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.w4((pp2.qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
            }
            g4Var.g(99, activity.getString(R.string.gyz), j4Var.C(baseFinderFeed) ? R.raw.finder_live_dislike : R.raw.finder_feed_dislike_new);
            g4Var.g(101, activity.getString(R.string.gys), R.raw.icons_outlined_report_problem);
            v4Var.l(activity, g4Var, baseFinderFeed);
            v4Var.c(activity, g4Var, baseFinderFeed);
            v4Var.z(activity, baseFinderFeed, g4Var);
            v4Var.G(activity, baseFinderFeed, g4Var);
        }
        kotlin.jvm.internal.o.d(g4Var);
        v4Var.b(activity, baseFinderFeed, g4Var);
        v4Var.q(activity, baseFinderFeed, g4Var);
        v4Var.n(activity, baseFinderFeed, g4Var);
        v4Var.e(activity, baseFinderFeed, g4Var);
        v4Var.i(activity, baseFinderFeed, g4Var);
        v4Var.f(activity, baseFinderFeed, g4Var);
        int iIndexOf = yxVar.C.getDataListJustForAdapter().indexOf(baseFinderFeed);
        if (iIndexOf < 0) {
            com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "pos is error " + iIndexOf + ' ' + baseFinderFeed, null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        yx.s0(yxVar, baseFinderFeed, g4Var);
        fk2.n3.f230498a.b(g4Var);
    }
}
