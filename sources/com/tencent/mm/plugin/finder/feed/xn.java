package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class xn implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f105227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105228f;

    public xn(BaseFinderFeed baseFinderFeed, gp gpVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f105226d = baseFinderFeed;
        this.f105227e = gpVar;
        this.f105228f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        gp gpVar;
        BaseFinderFeed baseFinderFeed = this.f105226d;
        boolean zI = j42.w.i(baseFinderFeed);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f105228f;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        gp gpVar2 = this.f105227e;
        if (zI && gpVar2.f100981y) {
            com.tencent.mm.sdk.platformtools.m2.j(gpVar2.f100974r, "getCreateSecondMoreMenuListener: username=" + gpVar2.f100964e + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()), null);
            MMActivity mMActivity = gpVar2.f100963d;
            kotlin.jvm.internal.o.d(g4Var);
            v4Var.s(mMActivity, g4Var, baseFinderFeed);
            boolean z16 = false;
            gpVar2.B.a(g4Var, gpVar2.f100963d, 204, 203, baseFinderFeed.getFeedObject().getStickyTime() != 0);
            v4Var.g(gpVar2.f100963d, g4Var, baseFinderFeed);
            g4Var.b(108, R.string.f46338t0, R.raw.icons_outlined_delete);
            gpVar = gpVar2;
            com.tencent.mm.plugin.finder.assist.v4.t(v4Var, g4Var, gpVar2.f100963d, baseFinderFeed.getFeedObject().getMediaType(), 206, 205, baseFinderFeed.getFeedObject().getPrivate_flag() == 1, false, 64, null);
            v4Var.a(gpVar.f100963d, g4Var, baseFinderFeed);
            v4Var.d(gpVar.f100963d, baseFinderFeed, g4Var);
            sf2.r1 r1Var = baseFinderFeed instanceof sf2.r1 ? (sf2.r1) baseFinderFeed : null;
            if (r1Var != null && r1Var.N1()) {
                z16 = true;
            }
            if (z16) {
                if (j42.i0.f(baseFinderFeed.getFeedObject().getFeedObject()) && v4Var.a0(gpVar.f100963d)) {
                    g4Var.g(304, gpVar.f100963d.getString(R.string.gyt), R.raw.bullet_screen_lock_regular);
                } else {
                    g4Var.g(303, gpVar.f100963d.getString(R.string.gyx), R.raw.bullet_screen_regular);
                }
            }
            gp.f(gpVar, baseFinderFeed, g4Var, i1Var);
            v4Var.w(gpVar.f100963d, baseFinderFeed, g4Var);
            v4Var.l(gpVar.f100963d, g4Var, baseFinderFeed);
            v4Var.c(gpVar.f100963d, g4Var, baseFinderFeed);
            v4Var.G(gpVar.f100963d, baseFinderFeed, g4Var);
        } else {
            gpVar = gpVar2;
            if (!j42.w.i(baseFinderFeed)) {
                if (baseFinderFeed.getFeedObject().isNativeDramaFeedLock()) {
                    MMActivity mMActivity2 = gpVar.f100963d;
                    kotlin.jvm.internal.o.d(g4Var);
                    v4Var.y(mMActivity2, g4Var, baseFinderFeed);
                    return;
                }
                kotlin.jvm.internal.o.d(g4Var);
                gp.f(gpVar, baseFinderFeed, g4Var, i1Var);
                v4Var.w(gpVar.f100963d, baseFinderFeed, g4Var);
                md2.j4 j4Var = md2.j4.f304079a;
                if (j4Var.C(baseFinderFeed)) {
                    j4Var.a(g4Var);
                    MMActivity activity = gpVar.f100963d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                    bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa.w4((pp2.qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
                }
                g4Var.g(99, gpVar.f100963d.getString(R.string.gyz), j4Var.C(baseFinderFeed) ? R.raw.finder_live_dislike : R.raw.finder_feed_dislike_new);
                g4Var.b(101, R.string.gys, R.raw.icons_outlined_report_problem);
                v4Var.l(gpVar.f100963d, g4Var, baseFinderFeed);
                v4Var.c(gpVar.f100963d, g4Var, baseFinderFeed);
                if (!gpVar.f100981y) {
                    v4Var.z(gpVar.f100963d, baseFinderFeed, g4Var);
                }
                v4Var.G(gpVar.f100963d, baseFinderFeed, g4Var);
            }
        }
        MMActivity mMActivity3 = gpVar.f100963d;
        kotlin.jvm.internal.o.d(g4Var);
        v4Var.b(mMActivity3, baseFinderFeed, g4Var);
        v4Var.q(gpVar.f100963d, baseFinderFeed, g4Var);
        v4Var.n(gpVar.f100963d, baseFinderFeed, g4Var);
        v4Var.e(gpVar.f100963d, baseFinderFeed, g4Var);
        v4Var.i(gpVar.f100963d, baseFinderFeed, g4Var);
        v4Var.f(gpVar.f100963d, baseFinderFeed, g4Var);
        fk2.n3.f230498a.b(g4Var);
    }
}
