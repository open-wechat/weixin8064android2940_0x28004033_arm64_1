package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class a60 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f105928p;

    /* renamed from: q, reason: collision with root package name */
    public final String f105929q;

    /* renamed from: r, reason: collision with root package name */
    public final int f105930r;

    /* renamed from: s, reason: collision with root package name */
    public final Button f105931s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f105932t;

    /* renamed from: u, reason: collision with root package name */
    public final qp2.f f105933u;

    /* renamed from: v, reason: collision with root package name */
    public int f105934v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f105935w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a60(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        qp2.f fVar = null;
        this.f105928p = statusMonitor;
        this.f105929q = "Finder.FinderLiveReadyPlugin";
        this.f105930r = 3;
        Button button = (Button) root.findViewById(R.id.fjs);
        this.f105931s = button;
        this.f105932t = (TextView) root.findViewById(R.id.fjt);
        ProgressBar progressBar = (ProgressBar) root.findViewById(R.id.f7v);
        if (progressBar != null) {
            fVar = new qp2.f();
            fVar.f338743c = 1000L;
            qp2.r rVar = new qp2.r();
            rVar.f338766b = progressBar;
            fVar.f338742b = rVar;
        }
        this.f105933u = fVar;
        this.f105934v = 3;
        this.f105935w = new com.tencent.mm.sdk.platformtools.e4(new z50(this), true);
        button.setOnClickListener(new x50(this));
        if (fVar != null) {
            fVar.b();
        }
    }

    @Override // aj0.a
    public boolean B0() {
        if (this.f3734d.getVisibility() != 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f105929q, "cancel live by click back.", null);
        s1();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (i16 == 4 || i16 == 8) {
            u1();
            this.f105935w.d();
            t1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 6) {
                com.tencent.mm.sdk.platformtools.m2.o(this.f105929q, "ILiveStatusLiveStatusREADY", new Object[0]);
                K0(0);
                Button button = this.f105931s;
                button.setVisibility(0);
                md2.k4 k4Var = md2.k4.f304092a;
                Context context = button.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (!k4Var.Z1(context)) {
                    ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        int i16 = marginLayoutParams.bottomMargin;
                        int iC = com.tencent.mm.ui.nk.c(button.getContext());
                        if (i16 < iC) {
                            i16 = iC;
                        }
                        marginLayoutParams.bottomMargin = i16;
                    }
                    button.setLayoutParams(marginLayoutParams);
                }
                this.f105935w.c(0L, 1000L);
                qp2.f fVar = this.f105933u;
                if (fVar != null) {
                    fVar.b();
                    return;
                }
                return;
            }
            if (iOrdinal != 7 && iOrdinal != 27) {
                if (iOrdinal != 59) {
                    return;
                }
                qb2.dd ddVarV0 = V0();
                if (ddVarV0 != null) {
                    qb2.dd.d(ddVarV0, 0, new y50(this), 1, null);
                }
                ((zd2.v0) S0().a(zd2.v0.class)).f444219s5 = false;
                return;
            }
        }
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        u1();
        this.f105935w.d();
        t1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.j(this.f105929q, "[cancelLive]", null);
        u1();
        this.f105935w.d();
        t1();
        aj0.b bVar = aj0.b.f3766i;
        aj0.c cVar = this.f105928p;
        aj0.c.e(cVar, bVar, null, 2, null);
        aj0.c.e(cVar, aj0.b.f3846z1, null, 2, null);
        com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
        com.tencent.mm.plugin.finder.assist.w8 w8Var = com.tencent.mm.plugin.finder.assist.y8.f97209a;
        com.tencent.mm.plugin.finder.assist.u8.c(u8Var, com.tencent.mm.plugin.finder.assist.y8.C.f97187b, null, false, true, 6, null);
        ((zd2.x0) P0(zd2.x0.class)).X3(new jp1());
        if (cVar.getLiveRole() == 1) {
            int i16 = ((LiveAnchorSlice) P0(LiveAnchorSlice.class)).f110594h;
            long j16 = ((LiveAnchorSlice) P0(LiveAnchorSlice.class)).f110595i;
            if (i16 == 0 || j16 == 0) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                jSONObject.put("entrance_type", i16);
                jSONObject.put("entrance_id", j16);
                zd2.z0 z0Var = (zd2.z0) P0(zd2.z0.class);
                Integer num = z0Var.f444376w;
                Long l16 = z0Var.f444377x;
                String str = z0Var.f444378y;
                if (num != null && l16 != null && str != null) {
                    long jLongValue = l16.longValue();
                    jSONObject.put("strategy_id", num.intValue());
                    jSONObject.put("guide_live_id", jLongValue);
                    jSONObject.put("guide_finderusername", str);
                }
            }
            if (jSONObject != null) {
                jSONObject.put("display_mode", ((wq4.o60) ((kotlinx.coroutines.flow.g3) ((zd2.x0) P0(zd2.x0.class)).D).getValue()).f406326d);
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 11L, jSONObject != null ? jSONObject.toString() : null, null, 4, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Cd(yc2.t1.f434529g);
        }
    }

    public void t1() {
        TextView textView = this.f105932t;
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        this.f105934v = this.f105930r;
        qp2.f fVar = this.f105933u;
        if (fVar != null) {
            fVar.b();
        }
    }

    public final void u1() {
        n82.c securityDataScope;
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        if (((MMActivity) context).isStopped()) {
            return;
        }
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        if (((MMActivity) context2).isFinishing()) {
            return;
        }
        kotlinx.coroutines.q2 q2Var = ((zd2.v0) S0().a(zd2.v0.class)).f444231u5;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.flow.i2 i2Var = ((zd2.v0) S0().a(zd2.v0.class)).f444237v5;
        Boolean bool = Boolean.FALSE;
        ((kotlinx.coroutines.flow.g3) i2Var).i(bool);
        com.tencent.mm.sdk.platformtools.m2.o(this.f105929q, "isReadyPluginCountDownOk resetData", new Object[0]);
        ((kotlinx.coroutines.flow.g3) ((zd2.v0) S0().a(zd2.v0.class)).f444225t5).i(new oh5.l(bool, null));
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var == null || (securityDataScope = k0Var.getSecurityDataScope()) == null) {
            return;
        }
        kotlinx.coroutines.y0.c(securityDataScope, null);
    }
}
