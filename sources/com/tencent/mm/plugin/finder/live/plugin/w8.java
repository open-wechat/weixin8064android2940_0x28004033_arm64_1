package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w8 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108819p;

    /* renamed from: q, reason: collision with root package name */
    public final String f108820q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f108821r;

    /* renamed from: s, reason: collision with root package name */
    public int f108822s;

    /* renamed from: t, reason: collision with root package name */
    public long f108823t;

    /* renamed from: u, reason: collision with root package name */
    public final long f108824u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f108825v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108819p = statusMonitor;
        this.f108820q = "Finder.FinderLiveAnchorPausePlugin";
        TextView textView = (TextView) root.findViewById(R.id.kqa);
        TextView textView2 = (TextView) root.findViewById(R.id.kqb);
        this.f108821r = textView2;
        TextView textView3 = (TextView) root.findViewById(R.id.f42939m21);
        this.f108824u = 10L;
        root.setOnClickListener(q8.f107949d);
        textView3.setOnClickListener(new r8(this));
        if (v0()) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = is4.a.b(root.getContext(), 120);
            }
        }
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView3.getPaint(), 0.8f);
        this.f108825v = oh5.h.a(new v8(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 183) {
            s1();
            return;
        }
        String str = this.f108820q;
        if (iOrdinal != 192) {
            if (iOrdinal == 206 && u0() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "anchor verification start, hide pause plugin", null);
                K0(8);
                t1().d();
                return;
            }
            return;
        }
        boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_ANCHOR_PAUSE_RECOVERY", false) : false;
        com.tencent.mm.sdk.platformtools.m2.o(str, "resumeLiveLogic showRecoveryView:" + z16, new Object[0]);
        K0(8);
        t1().d();
        com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(R0(), false, 1, null);
        if (z16) {
            aj0.c.e(this.f108819p, aj0.b.f3749d4, null, 2, null);
            return;
        }
        th0.q qVarE = qb2.nc.f334681a.e();
        if (qVarE != null) {
            qVarE.o0();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        t1().d();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() throws Resources.NotFoundException {
        j8 j8Var;
        p62.j0 j0Var;
        if (((zd2.v0) P0(zd2.v0.class)).W4() && ah0.v.y(((zd2.v0) P0(zd2.v0.class)).W1, 524288) && !ah0.v.y(((zd2.v0) P0(zd2.v0.class)).W1, 32)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = ((zd2.v0) P0(zd2.v0.class)).J4;
            this.f108822s = (1L > j16 ? 1 : (1L == j16 ? 0 : -1)) <= 0 && (j16 > jElapsedRealtime ? 1 : (j16 == jElapsedRealtime ? 0 : -1)) < 0 ? (int) ((jElapsedRealtime - ((zd2.v0) P0(zd2.v0.class)).J4) / 1000) : ((zd2.v0) P0(zd2.v0.class)).K4;
            String str = this.f108820q;
            com.tencent.mm.sdk.platformtools.m2.o(str, "showLivePauseView curTime:" + jElapsedRealtime + ", anchorPauseStartTime:" + ((zd2.v0) P0(zd2.v0.class)).J4 + ", anchorPauseTimeCount:" + ((zd2.v0) P0(zd2.v0.class)).K4 + ", remainTime:" + this.f108822s, new Object[0]);
            int i16 = this.f108822s;
            ViewGroup viewGroup = this.f3734d;
            if (i16 < 0) {
                K0(8);
                tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.e3k), 0).show();
                com.tencent.mm.sdk.platformtools.m2.e(str, "show pause live error,remain time:" + this.f108822s + " illegal!", null);
                return;
            }
            this.f108821r.setText(xi0.m.f423963a.b(i16, ":"));
            R0().fillBlurBg(((zd2.v0) P0(zd2.v0.class)).f444185n, true);
            R0().showBlurBg();
            K0(0);
            qb2.be beVarD = ((zd2.v0) P0(zd2.v0.class)).N3().d();
            if (beVarD != null && (j8Var = (j8) W0(j8.class)) != null && (j0Var = j8Var.f107057q) != null) {
                ((p62.p1) j0Var).f(beVarD, ((zd2.v0) P0(zd2.v0.class)).N3().f334753d);
            }
            th0.q qVarE = qb2.nc.f334681a.e();
            if (qVarE != null) {
                qVarE.h0();
            }
            t1().d();
            t1().c(1000L, 1000L);
            if (md2.k4.f304092a.D1(S0())) {
                viewGroup.setBackground(null);
            }
        }
    }

    public final com.tencent.mm.sdk.platformtools.e4 t1() {
        return (com.tencent.mm.sdk.platformtools.e4) ((oh5.n) this.f108825v).getValue();
    }
}
