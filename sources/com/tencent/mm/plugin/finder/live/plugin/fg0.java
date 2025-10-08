package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class fg0 extends i implements View.OnClickListener {
    public com.tencent.mm.ui.widget.dialog.i1 A;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106631p;

    /* renamed from: q, reason: collision with root package name */
    public final String f106632q;

    /* renamed from: r, reason: collision with root package name */
    public final FinderLiveFloatContainer f106633r;

    /* renamed from: s, reason: collision with root package name */
    public final View f106634s;

    /* renamed from: t, reason: collision with root package name */
    public final View f106635t;

    /* renamed from: u, reason: collision with root package name */
    public final WeImageView f106636u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f106637v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f106638w;

    /* renamed from: x, reason: collision with root package name */
    public final View f106639x;

    /* renamed from: y, reason: collision with root package name */
    public final MMPAGView f106640y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f106641z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106631p = statusMonitor;
        this.f106632q = "Finder.FinderLiveVisitorLinkMicStatePlugin";
        FinderLiveFloatContainer finderLiveFloatContainer = (FinderLiveFloatContainer) root.findViewById(R.id.f7d);
        this.f106633r = finderLiveFloatContainer;
        this.f106634s = root.findViewById(R.id.f7f);
        this.f106635t = root.findViewById(R.id.f78);
        this.f106636u = (WeImageView) root.findViewById(R.id.f7g);
        this.f106637v = (TextView) root.findViewById(R.id.f7h);
        this.f106638w = (TextView) root.findViewById(R.id.f7a);
        View viewFindViewById = root.findViewById(R.id.f7_);
        this.f106639x = viewFindViewById;
        MMPAGView mMPAGView = (MMPAGView) root.findViewById(R.id.f7c);
        this.f106640y = mMPAGView;
        this.f106641z = (TextView) root.findViewById(R.id.f7b);
        finderLiveFloatContainer.setOnClick(new wf0(this));
        finderLiveFloatContainer.f();
        viewFindViewById.setOnClickListener(this);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.C));
        AssetManager assets = root.getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "finder_live_shopping_promoting.pag");
        mMPAGView.setRepeatCount(-1);
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        y62.k5 k5Var = (y62.k5) T0(y62.k5.class);
        if (k5Var != null) {
            k5Var.U3(micUserMap);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 123) {
            if (iOrdinal != 168) {
                return;
            }
            s1();
        } else {
            if (!((zd2.d4) P0(zd2.d4.class)).p4() || ((zd2.d4) P0(zd2.d4.class)).U3()) {
                return;
            }
            t1();
            aj0.c.e(this.f106631p, aj0.b.f3843y3, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return !((zd2.v0) P0(zd2.v0.class)).c5();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorLinkMicStatePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f7_ && ((zd2.d4) P0(zd2.d4.class)).q4()) {
            t1();
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434228v1 = true;
            aj0.c.e(this.f106631p, aj0.b.f3843y3, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorLinkMicStatePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void s1() {
        if (((zd2.d4) P0(zd2.d4.class)).p4()) {
            if (this.A == null) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f3734d.getContext(), 1, true);
                this.A = i1Var;
                i1Var.L1 = true;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.A;
            if (i1Var2 != null) {
                i1Var2.U1 = false;
            }
            if (i1Var2 != null) {
                i1Var2.f198461i = new xf0(this);
            }
            if (i1Var2 != null) {
                i1Var2.f198469q = new yf0(this);
            }
            if (i1Var2 != null) {
                i1Var2.p(new zf0(this));
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.A;
            if (i1Var3 != null) {
                i1Var3.u();
            }
        }
    }

    public final void t1() {
        ah0.v.V(new bg0(this));
    }
}
