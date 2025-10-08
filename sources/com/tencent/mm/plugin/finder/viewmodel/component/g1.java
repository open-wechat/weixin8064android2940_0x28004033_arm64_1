package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class g1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f126412d;

    public g1(l1 l1Var) {
        this.f126412d = l1Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i16;
        boolean z16;
        androidx.recyclerview.widget.h3 h3VarO0;
        l1 l1Var = this.f126412d;
        ViewGroup viewGroupB3 = l1Var.B3();
        boolean z17 = false;
        if (viewGroupB3 != null) {
            int[] iArr = l1Var.f126965o;
            viewGroupB3.getLocationInWindow(iArr);
            int measuredHeight = iArr[1] + viewGroupB3.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = viewGroupB3.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            i16 = measuredHeight - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        } else {
            i16 = 0;
        }
        l1Var.f126966p = i16;
        int i17 = l1Var.f126966p;
        if (i17 != l1Var.f126967q) {
            a aVar = l1Var.f126964n;
            if (aVar != null) {
                com.tencent.mm.plugin.finder.convert.ig igVar = (com.tencent.mm.plugin.finder.convert.ig) aVar;
                RecyclerView recyclerView = igVar.f98015b;
                WxRecyclerView wxRecyclerView = recyclerView instanceof WxRecyclerView ? (WxRecyclerView) recyclerView : null;
                if (wxRecyclerView != null && (h3VarO0 = wxRecyclerView.o0(0)) != null && (h3VarO0 instanceof c75.s0)) {
                    c75.s0 s0Var = (c75.s0) h3VarO0;
                    Object obj = s0Var.f20435i;
                    if (obj instanceof sf2.g1) {
                        com.tencent.mm.plugin.finder.convert.qg qgVar = igVar.f98014a;
                        if (kotlin.jvm.internal.o.b(obj, qgVar.f98649i)) {
                            qgVar.o(s0Var, i17);
                        }
                    }
                }
            }
            if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DoubleClickTipUIC", "OnPreDrawListener lastY=" + l1Var.f126967q + ",currY=" + l1Var.f126966p, null);
            }
            l1Var.f126967q = l1Var.f126966p;
        }
        return true;
    }
}
