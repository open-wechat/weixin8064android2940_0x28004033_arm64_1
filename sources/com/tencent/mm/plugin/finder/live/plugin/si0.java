package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes3.dex */
public final class si0 extends i implements v52.e5 {

    /* renamed from: p, reason: collision with root package name */
    public final RelativeLayout f108283p;

    /* renamed from: q, reason: collision with root package name */
    public final View f108284q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f108285r;

    /* renamed from: s, reason: collision with root package name */
    public final View f108286s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.c8q);
        this.f108283p = relativeLayout;
        this.f108284q = root.findViewById(R.id.c8r);
        this.f108285r = (TextView) root.findViewById(R.id.c8s);
        View viewFindViewById = root.findViewById(R.id.c8p);
        this.f108286s = viewFindViewById;
        viewFindViewById.setOnClickListener(new oi0(this));
        relativeLayout.setOnClickListener(new pi0(this));
    }

    @Override // v52.e5
    public void C0() {
        K0(8);
    }

    @Override // v52.e5
    public void F2() {
        K0(0);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // v52.e5
    public int priority() {
        return 2;
    }

    public final void s1() {
        y62.ct ctVar = (y62.ct) T0(y62.ct.class);
        if (ctVar != null) {
            ctVar.P3(this);
        }
    }

    public final void t1(int i16, String str) {
        if (((zd2.v0) P0(zd2.v0.class)).Q) {
            return;
        }
        v40 v40Var = (v40) W0(v40.class);
        boolean z16 = true;
        if (v40Var != null && v40Var.u0() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorCommonBubblePlugin", "FinderLivePromoteBubblePlugin is showing, return ", null);
            return;
        }
        if (i16 == 0) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VR_TIP_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objM).booleanValue()) {
                z16 = false;
            }
        }
        if (z16) {
            if (i16 == 0) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VR_TIP_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
                if (u0() != 0) {
                    yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                    yc2.g4[] g4VarArr = yc2.g4.f433900d;
                    p0Var.gf(String.valueOf(3));
                }
            }
            y62.ct ctVar = (y62.ct) T0(y62.ct.class);
            if (ctVar != null) {
                ctVar.R3(this);
            }
            if (str == null) {
                str = "";
            }
            this.f108285r.setText(str);
            if (u0() == 0) {
                this.f3734d.post(new qi0(this));
            }
            mx mxVar = (mx) W0(mx.class);
            if (mxVar != null) {
                mxVar.u1();
            }
        } else {
            y62.ct ctVar2 = (y62.ct) T0(y62.ct.class);
            if (ctVar2 != null) {
                ctVar2.P3(this);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorCommonBubblePlugin", "showBubbleTip scene:" + i16 + " showTip:" + z16, null);
    }

    @Override // v52.e5
    public String y() {
        return "FinderLiveVisitorCommonBubblePlugin";
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        e72.d0 d0Var = (e72.d0) T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219530v) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new ri0(this));
    }
}
