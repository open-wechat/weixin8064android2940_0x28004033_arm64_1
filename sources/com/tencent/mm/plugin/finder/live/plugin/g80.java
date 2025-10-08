package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderMarqueeTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class g80 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f106721p;

    /* renamed from: q, reason: collision with root package name */
    public final aj0.c f106722q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f106723r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g80(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106721p = rootView;
        this.f106722q = statusMonitor;
        int i16 = R.id.mxt;
        if (((WeImageView) q5.b.a(rootView, R.id.mxt)) != null) {
            i16 = R.id.mxu;
            if (((FrameLayout) q5.b.a(rootView, R.id.mxu)) != null) {
                i16 = R.id.f43168my3;
                if (((MMPAGView) q5.b.a(rootView, R.id.f43168my3)) != null) {
                    i16 = R.id.f43170my4;
                    if (((FinderMarqueeTextView) q5.b.a(rootView, R.id.f43170my4)) != null) {
                        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
                        this.f106723r = true;
                        K0(8);
                        rootView.setOnClickListener(new b80(this));
                        s65.a1.h(rootView, new c80());
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (((zd2.x0) P0(zd2.x0.class)).N3()) {
            super.K0(8);
        } else {
            super.K0(i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        Boolean bool;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            if (!qb2.nc.f334689e) {
                ((zd2.e6) P0(zd2.e6.class)).f443754i.observe(this, new e80(this));
            } else if (md2.k4.f304092a.N()) {
                ((zd2.e6) P0(zd2.e6.class)).f443754i.observe(this, new d80(this));
            }
            ((zd2.e6) P0(zd2.e6.class)).f443752g.observe(this, new f80(this));
            return;
        }
        if (iOrdinal != 124) {
            return;
        }
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("PARAM_FINDER_LIVE_SUB_MODE")) : null;
        if (((zd2.x0) P0(zd2.x0.class)).S3()) {
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 8) {
                K0(8);
                return;
            }
            if (qb2.nc.f334689e) {
                md2.k4 k4Var = md2.k4.f304092a;
                if (!k4Var.N() || (bool = (Boolean) ((zd2.e6) P0(zd2.e6.class)).f443754i.getValue()) == null) {
                    return;
                }
                if (bool.booleanValue() && k4Var.h2(S0())) {
                    K0(0);
                    return;
                } else {
                    K0(8);
                    return;
                }
            }
            Boolean bool2 = (Boolean) ((zd2.e6) P0(zd2.e6.class)).f443754i.getValue();
            if (bool2 != null) {
                if (bool2.booleanValue() && md2.k4.f304092a.h2(S0()) && ((zd2.e6) P0(zd2.e6.class)).f443755m) {
                    K0(0);
                } else {
                    K0(8);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
