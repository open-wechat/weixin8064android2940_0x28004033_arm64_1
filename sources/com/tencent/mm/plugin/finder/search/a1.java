package com.tencent.mm.plugin.finder.search;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.b50;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import pp2.qa;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118173d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f118174e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f118175f;

    public a1(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f118173d = finderFeedSearchUI;
        this.f118174e = baseFinderFeed;
        this.f118175f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        FinderItem feedObject;
        FinderObject feedObject2;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        FinderFeedSearchUI finderFeedSearchUI = this.f118173d;
        AppCompatActivity context = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.d(g4Var);
        BaseFinderFeed baseFinderFeed = this.f118174e;
        v4Var.j(context, g4Var, baseFinderFeed);
        AppCompatActivity context2 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        v4Var.r(context2, g4Var, baseFinderFeed);
        AppCompatActivity context3 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        v4Var.o(context3, g4Var, baseFinderFeed);
        boolean zQ = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? false : j42.i0.q(feedObject2);
        if (baseFinderFeed.getFeedObject().isLongVideo() && !zQ) {
            b50 b50Var = FinderSpeedControlUIC.B;
            RecyclerView recyclerView = finderFeedSearchUI.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            g4Var.g(116, b50Var.b(recyclerView), R.raw.icons_outlined_play_control_2);
        }
        AppCompatActivity context4 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        v4Var.x(context4, this.f118174e, g4Var, this.f118175f, 200);
        if (FinderFeedSearchUI.T6(finderFeedSearchUI, baseFinderFeed)) {
            AppCompatActivity context5 = finderFeedSearchUI.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            v4Var.s(context5, g4Var, baseFinderFeed);
            AppCompatActivity context6 = finderFeedSearchUI.getContext();
            kotlin.jvm.internal.o.f(context6, "getContext(...)");
            v4Var.g(context6, g4Var, baseFinderFeed);
        }
        if (!FinderFeedSearchUI.T6(finderFeedSearchUI, baseFinderFeed)) {
            md2.j4 j4Var = md2.j4.f304079a;
            if (j4Var.C(baseFinderFeed)) {
                j4Var.a(g4Var);
                AppCompatActivity context7 = finderFeedSearchUI.getContext();
                kotlin.jvm.internal.o.f(context7, "getContext(...)");
                al2 al2VarJ3 = ((jz) d05.z.f207384a.a(context7).a(jz.class)).J3();
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.w4((qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
            }
            g4Var.j(99, finderFeedSearchUI.getContext().getString(R.string.gyz), R.raw.finder_feed_dislike_new, finderFeedSearchUI.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_8), false);
        }
        if (!FinderFeedSearchUI.T6(finderFeedSearchUI, baseFinderFeed)) {
            g4Var.g(101, finderFeedSearchUI.getContext().getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        AppCompatActivity context8 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context8, "getContext(...)");
        v4Var.l(context8, g4Var, baseFinderFeed);
        AppCompatActivity context9 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context9, "getContext(...)");
        v4Var.c(context9, g4Var, baseFinderFeed);
        AppCompatActivity context10 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context10, "getContext(...)");
        v4Var.z(context10, baseFinderFeed, g4Var);
        AppCompatActivity context11 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context11, "getContext(...)");
        v4Var.G(context11, baseFinderFeed, g4Var);
        AppCompatActivity context12 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context12, "getContext(...)");
        v4Var.b(context12, baseFinderFeed, g4Var);
        AppCompatActivity context13 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context13, "getContext(...)");
        v4Var.q(context13, baseFinderFeed, g4Var);
        AppCompatActivity context14 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context14, "getContext(...)");
        v4Var.n(context14, baseFinderFeed, g4Var);
        AppCompatActivity context15 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context15, "getContext(...)");
        v4Var.e(context15, baseFinderFeed, g4Var);
        AppCompatActivity context16 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context16, "getContext(...)");
        v4Var.i(context16, baseFinderFeed, g4Var);
        AppCompatActivity context17 = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context17, "getContext(...)");
        v4Var.f(context17, baseFinderFeed, g4Var);
        fk2.n3.f230498a.b(g4Var);
    }
}
