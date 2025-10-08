package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class mg0 extends i {

    /* renamed from: r, reason: collision with root package name */
    public static boolean f107441r;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107442p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f107443q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107442p = statusMonitor;
        View viewFindViewById = root.findViewById(R.id.ihi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.ihh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById2;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewGroup, "finder_live_mini_window");
        if (statusMonitor.getLiveRole() == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewGroup, 8, 25561);
        }
        weImageView.setImageResource(t1() ? R.raw.icons_outlined_multi_task : R.raw.icons_outlined_mini_window_new_2);
        viewGroup.setOnClickListener(new gg0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7 || iOrdinal == 30) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434461u, null, null, null, null, null, false, 126, null);
            this.f107443q = true;
            return;
        }
        if (iOrdinal == 27 || iOrdinal == 28) {
            K0(4);
            this.f107443q = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (!kotlin.jvm.internal.o.b(string != null ? string : "", "PORTRAIT_ACTION_OPEN_PERMISTTION_PAGE") || f107441r) {
            return;
        }
        f107441r = true;
        ah0.v.T(500L, new kg0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s1() {
        /*
            r13 = this;
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r13.P0(r0)
            zd2.v0 r1 = (zd2.v0) r1
            boolean r1 = r1.C4()
            java.lang.String r2 = "getService(...)"
            java.lang.Class<yc2.h0> r3 = yc2.h0.class
            if (r1 != 0) goto L50
            android.view.ViewGroup r1 = r13.f3734d
            android.content.Context r1 = r1.getContext()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity"
            kotlin.jvm.internal.o.e(r1, r4)
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            android.content.Intent r1 = r1.getIntent()
            java.lang.String r4 = "KEY_MINI_APP_AD_FLOW_INFO"
            boolean r1 = r1.hasExtra(r4)
            if (r1 == 0) goto L2c
            goto L50
        L2c:
            r13.u1()
            r0 = 0
            java.lang.String r1 = "Finder.FinderLiveVisitorMiniWindowPlugin"
            java.lang.String r4 = "miniWindow click!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
            bv4.m r0 = bv4.n0.c(r3)
            kotlin.jvm.internal.o.f(r0, r2)
            r3 = r0
            pp2.qa r3 = (pp2.qa) r3
            yc2.q1 r4 = yc2.q1.f434316s
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 126(0x7e, float:1.77E-43)
            r12 = 0
            pp2.qa.j5(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto L91
        L50:
            androidx.lifecycle.c1 r1 = r13.P0(r0)
            zd2.v0 r1 = (zd2.v0) r1
            boolean r1 = r1.A5
            if (r1 != 0) goto L6d
            java.lang.Class<ul2.t> r0 = ul2.t.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r13.W0(r0)
            ul2.t r0 = (ul2.t) r0
            if (r0 == 0) goto L91
            com.tencent.mm.plugin.finder.live.plugin.hg0 r1 = new com.tencent.mm.plugin.finder.live.plugin.hg0
            r1.<init>(r13)
            r0.v1(r1)
            goto L91
        L6d:
            androidx.lifecycle.c1 r0 = r13.P0(r0)
            zd2.v0 r0 = (zd2.v0) r0
            r1 = 2
            r0.C5 = r1
            r13.u1()
            bv4.m r0 = bv4.n0.c(r3)
            kotlin.jvm.internal.o.f(r0, r2)
            r3 = r0
            pp2.qa r3 = (pp2.qa) r3
            yc2.q1 r4 = yc2.q1.f434316s
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 126(0x7e, float:1.77E-43)
            r12 = 0
            pp2.qa.j5(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L91:
            md2.k4 r0 = md2.k4.f304092a
            r0.e(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.mg0.s1():void");
    }

    public final boolean t1() {
        if (com.tencent.mm.ui.oj.s0()) {
            ViewGroup viewGroup = this.f3734d;
            Context context = viewGroup.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            kotlin.jvm.internal.o.d(activity);
            if (!com.tencent.mm.ui.oj.N(activity.getTaskId())) {
                Context context2 = viewGroup.getContext();
                Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                if (com.tencent.mm.ui.oj.O(activity2 != null ? activity2.getContentResolver() : null)) {
                    Context context3 = viewGroup.getContext();
                    Activity activity3 = context3 instanceof Activity ? (Activity) context3 : null;
                    kotlin.jvm.internal.o.d(activity3);
                    if (!activity3.isInMultiWindowMode()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void u1() {
        if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVisitorMiniWindowPlugin", "showVideoTalking, permission denied", null);
            if (!v0()) {
                w1();
                return;
            } else {
                i.o1(this, "PORTRAIT_ACTION_OPEN_PERMISTTION_PAGE", null, 2, null);
                f107441r = false;
                return;
            }
        }
        aj0.c cVar = this.f107442p;
        if (cVar.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.U = true;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.V = false;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434004g;
            yc2.w1 w1Var = yc2.w1.f434651e;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(2), null, 4, null);
        } else if (cVar.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Mc(true, yc2.w1.f434653g);
        }
        if (cVar.getLiveRole() == 0) {
            com.tencent.mm.plugin.finder.live.view.k0 k0VarX0 = X0();
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0VarX0 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarX0 : null;
            if (finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getIsPresentedInTimeLineUI() : false) {
                qb2.nc ncVar = qb2.nc.f334681a;
                if (qb2.nc.f334699k != null) {
                    com.tencent.mm.sdk.platformtools.m2.s("FinderVideoPassive", "onShowMiniWindowFromTimeLineUI.", null);
                }
                com.tencent.mm.plugin.finder.live.view.k0 k0VarX02 = X0();
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = k0VarX02 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarX02 : null;
                if (finderLiveVisitorPluginLayout2 != null) {
                    finderLiveVisitorPluginLayout2.checkMiniWindow();
                }
            }
        }
        Context context = this.f3734d.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderLiveExitAnimateOpUIC) zVar.a((AppCompatActivity) activity).a(FinderLiveExitAnimateOpUIC.class)).f110553q = true;
            d05.z zVar2 = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderLiveExitAnimateOpUIC) zVar2.a((AppCompatActivity) activity).a(FinderLiveExitAnimateOpUIC.class)).f110554r = 2;
            activity.finish();
        }
    }

    public final void v1(View view) {
        if (view == null || !t1()) {
            s1();
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        o55.r rVar = new o55.r(viewGroup.getContext(), view);
        rVar.F = true;
        rVar.f316732J = viewGroup.getContext().getString(R.string.k28);
        rVar.f316751y = new ig0(this);
        rVar.f316750x = new jg0(this);
        rVar.m();
    }

    public final void w1() {
        aj0.c.e(this.f107442p, aj0.b.D, null, 2, null);
        h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        String string = viewGroup.getContext().getString(R.string.gff);
        lg0 lg0Var = new lg0(this);
        String strA = po4.a.a();
        ((g70.f) iVar).getClass();
        RequestFloatWindowPermissionDialog.I6(context, 21, string, lg0Var, false, false, strA);
    }
}
