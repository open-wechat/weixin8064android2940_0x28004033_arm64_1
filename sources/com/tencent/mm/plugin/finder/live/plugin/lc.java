package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.wxmm.v2helper;

/* loaded from: classes8.dex */
public final class lc extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107301p;

    /* renamed from: q, reason: collision with root package name */
    public p62.b2 f107302q;

    /* renamed from: r, reason: collision with root package name */
    public p62.c2 f107303r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107301p = statusMonitor;
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        aj0.c.e(this.f107301p, aj0.b.R3, null, 2, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        tb2.e eVar;
        p62.c2 c2Var;
        tb2.e eVar2;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        t21.h hVar = null;
        if (iOrdinal != 180) {
            if (iOrdinal == 181 && (c2Var = this.f107303r) != null) {
                kc kcVar = new kc(this);
                p62.b3 b3Var = (p62.b3) c2Var;
                p62.b2 b2Var = b3Var.f324634g;
                if (((b2Var == null || (eVar2 = ((p62.k2) b2Var).f324877d) == null) ? null : ((h62.i) eVar2.a(h62.i.class)).f259273f) == null && b2Var != null) {
                    ((p62.k2) b2Var).e();
                }
                LiveBottomSheetPanel liveBottomSheetPanel = b3Var.f324640p;
                liveBottomSheetPanel.setOnVisibilityListener(kcVar);
                LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
                return;
            }
            return;
        }
        K0(0);
        p62.c2 c2Var2 = this.f107303r;
        if (c2Var2 != null) {
            p62.b3 b3Var2 = (p62.b3) c2Var2;
            b3Var2.f324640p.f();
            p62.b2 b2Var2 = b3Var2.f324634g;
            if (b2Var2 != null && (eVar = ((p62.k2) b2Var2).f324877d) != null) {
                hVar = ((h62.i) eVar.a(h62.i.class)).f259273f;
            }
            if (hVar != null) {
                ((p62.k2) b2Var2).f();
                b3Var2.e(b3Var2.f324639o);
            } else {
                b3Var2.C = b3Var2.f324636i;
                if (b2Var2 != null) {
                    ((p62.k2) b2Var2).f();
                }
                b3Var2.e(0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        p62.b2 b2Var = this.f107302q;
        if (b2Var != null) {
            ((p62.k2) b2Var).onDetach();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        RelativeLayout.LayoutParams layoutParams;
        super.y0();
        if (this.f107302q == null || this.f107303r == null) {
            tb2.e eVarS0 = S0();
            aj0.c cVar = this.f107301p;
            this.f107302q = new p62.k2(eVarS0, cVar);
            ViewGroup viewGroup = this.f3734d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f107303r = new p62.b3(viewGroup, cVar, (MMActivity) context, this.f107302q);
        }
        p62.b2 b2Var = this.f107302q;
        if (b2Var != null) {
            p62.c2 c2Var = this.f107303r;
            kotlin.jvm.internal.o.d(c2Var);
            p62.k2 k2Var = (p62.k2) b2Var;
            com.tencent.mm.sdk.platformtools.m2.j(k2Var.f324878e, "onAttach", null);
            k2Var.f324882i = c2Var;
        }
        if (v0()) {
            p62.c2 c2Var2 = this.f107303r;
            if (c2Var2 != null) {
                p62.b3 b3Var = (p62.b3) c2Var2;
                View view = b3Var.f324631d;
                int dimension = (int) (com.tencent.mm.ui.nk.b(view.getContext()).y - view.getContext().getResources().getDimension(R.dimen.f36518cz));
                LiveBottomSheetPanel liveBottomSheetPanel = b3Var.f324640p;
                liveBottomSheetPanel.getLayoutParams().width = com.tencent.mm.ui.nk.b(view.getContext()).y;
                liveBottomSheetPanel.getLayoutParams().height = dimension;
                int dimension2 = dimension - ((int) view.getContext().getResources().getDimension(R.dimen.f36543dn));
                ViewGroup.LayoutParams layoutParams2 = b3Var.f324645u.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 != null) {
                    layoutParams3.topMargin = (int) (dimension2 * 0.3d);
                }
                ViewGroup.LayoutParams layoutParams4 = b3Var.f324644t.getLayoutParams();
                layoutParams = layoutParams4 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams4 : null;
                if (layoutParams != null) {
                    layoutParams.topMargin = (int) (dimension2 * 0.3d);
                }
            }
        } else {
            p62.c2 c2Var3 = this.f107303r;
            if (c2Var3 != null) {
                p62.b3 b3Var2 = (p62.b3) c2Var3;
                View view2 = b3Var2.f324631d;
                float f16 = com.tencent.mm.ui.nk.b(view2.getContext()).y;
                LiveBottomSheetPanel liveBottomSheetPanel2 = b3Var2.f324640p;
                liveBottomSheetPanel2.setTranslationY(f16);
                liveBottomSheetPanel2.setPadding(liveBottomSheetPanel2.getPaddingLeft(), liveBottomSheetPanel2.getPaddingTop(), liveBottomSheetPanel2.getPaddingRight(), liveBottomSheetPanel2.getPaddingBottom() + com.tencent.mm.ui.nk.c(view2.getContext()));
                int iB = is4.a.b(view2.getContext(), v2helper.EMethodEhanceHeadsetEC);
                ViewGroup.LayoutParams layoutParams5 = b3Var2.f324645u.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.topMargin = (int) (iB * 0.3d);
                }
                ViewGroup.LayoutParams layoutParams7 = b3Var2.f324644t.getLayoutParams();
                layoutParams = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
                if (layoutParams != null) {
                    layoutParams.topMargin = (int) (iB * 0.3d);
                }
            }
        }
        p62.c2 c2Var4 = this.f107303r;
        if (c2Var4 != null) {
            p62.b3 b3Var3 = (p62.b3) c2Var4;
            View view3 = b3Var3.f324631d;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view3.getContext());
            RecyclerView recyclerView = b3Var3.f324648x;
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(b3Var3.B);
            b3Var3.f324643s.setOnClickListener(new p62.p2(b3Var3));
            b3Var3.f324642r.setOnClickListener(new p62.q2(b3Var3));
            b3Var3.A.setOnClickListener(new p62.r2(b3Var3));
            TextView textView = (TextView) view3.findViewById(R.id.eu8);
            if (textView != null) {
                com.tencent.mm.ui.sj.a(textView);
            }
        }
    }
}
