package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveCloseEvent;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.concurrent.ConcurrentHashMap;
import wq4.sb5;

/* loaded from: classes3.dex */
public final class he0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106865p;

    /* renamed from: q, reason: collision with root package name */
    public final FinderLiveVisitorClosePlugin$closeEventListener$1 f106866q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f106867r;

    /* renamed from: s, reason: collision with root package name */
    public final View f106868s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.plugin.finder.live.plugin.FinderLiveVisitorClosePlugin$closeEventListener$1] */
    public he0(ViewGroup root, aj0.c statueMonitor) throws Resources.NotFoundException {
        super(root, statueMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statueMonitor, "statueMonitor");
        this.f106865p = statueMonitor;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f106866q = new IListener<FinderLiveCloseEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveVisitorClosePlugin$closeEventListener$1
            {
                this.__eventId = -956107388;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveCloseEvent event = (FinderLiveCloseEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorClosePlugin", "rcv FinderLiveCloseEvent", null);
                this.f105888d.s1(true);
                return false;
            }
        };
        this.f106867r = oh5.h.a(new ge0(root, this));
        View viewFindViewById = root.findViewById(R.id.igy);
        this.f106868s = viewFindViewById;
        com.tencent.mm.ui.nk.c(root.getContext());
        viewFindViewById.setOnClickListener(new de0(this, root));
        if (root.getLayoutParams() != null && (root.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            if (v0()) {
                ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(com.tencent.mm.ui.lk.a(root.getContext(), 32));
            } else {
                ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(com.tencent.mm.ui.lk.a(root.getContext(), 8));
            }
        }
        md2.k4.f304092a.e(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() {
        ViewGroup viewGroup = this.f3734d;
        if (com.tencent.mm.ui.nk.c(viewGroup.getContext()) == 0) {
            com.tencent.mm.ui.lk.a(viewGroup.getContext(), 16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 7) {
                K0(0);
                return;
            } else if (iOrdinal == 205) {
                s1(true);
                return;
            } else if (iOrdinal != 27 && iOrdinal != 28) {
                return;
            }
        }
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1(boolean z16) {
        ViewGroup viewGroup = this.f106919f;
        Context context = viewGroup.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderLiveExitAnimateOpUIC) zVar.a((AppCompatActivity) activity).a(FinderLiveExitAnimateOpUIC.class)).f110553q = z16;
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && v0Var.C3() == 1) {
                if (wh0.p.W == null) {
                    wh0.p.W = new wh0.p();
                }
                kotlin.jvm.internal.o.d(wh0.p.W);
                if (wh0.p.X) {
                    wh0.p pVar = wh0.p.W;
                    if (pVar != null) {
                        pVar.e();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "releaseP2P", null);
                }
            }
            ld2.h0 h0Var = ld2.h0.f297651a;
            Context context2 = viewGroup.getContext();
            Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
            sb5 sb5Var = sb5.Flow;
            xd2.n nVar = qb2.nc.D;
            h0Var.d(activity2, sb5Var, nVar != null ? nVar.c() : null, Y0());
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.t3 t3Var = yc2.t3.f434552g;
            p0Var.zf(t3Var);
            aj0.c.e(this.f106865p, aj0.b.f3788o, null, 2, null);
            p62.p8.f325054a.a(3, ((zd2.v0) S0().a(zd2.v0.class)).K4, ((zd2.v0) S0().a(zd2.v0.class)).W1, true);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Qe((yc2.p0) mVarC, this.f3734d.getContext(), t3Var, null, false, null, 28, null);
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld().x0();
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc().R0();
            qb2.j4 j4Var = qb2.k4.A;
            com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveBundle", "clearBundleStore", new Object[0]);
            ConcurrentHashMap concurrentHashMap = qb2.k4.B;
            synchronized (concurrentHashMap) {
                concurrentHashMap.clear();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        alive();
    }
}
