package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.ScrollView;

/* loaded from: classes3.dex */
public final class h40 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f106814d;

    public h40(v40 v40Var) {
        this.f106814d = v40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.f0 f0Var;
        y62.ct ctVar;
        qd2.t tVarI2;
        ul0 ul0VarB1;
        byte[] bArr = (byte[]) obj;
        v40 v40Var = this.f106814d;
        if (bArr == null || (tVarI2 = md2.k4.f304092a.I2(bArr)) == null || (ul0VarB1 = v40Var.B1(tVarI2)) == null) {
            f0Var = null;
        } else {
            ul0VarB1.j(tVarI2);
            v40Var.E1(null);
            v40Var.x1(ul0VarB1);
            ul0 ul0Var = v40Var.f108633v;
            if (ul0Var != null) {
                ul0Var.g0();
            }
            ViewGroup viewGroup = v40Var.f108637z;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("localBubbleContainer");
                throw null;
            }
            viewGroup.removeAllViews();
            viewGroup.addView(ul0VarB1.getView());
            viewGroup.setVisibility(0);
            ScrollView scrollView = v40Var.f108635x;
            if (scrollView == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainerScrollView");
                throw null;
            }
            scrollView.setVisibility(8);
            y62.ct ctVar2 = (y62.ct) v40Var.T0(y62.ct.class);
            if (ctVar2 != null) {
                ctVar2.R3(v40Var);
            }
            v40Var.f108633v = ul0VarB1;
            i.a1(v40Var, null, v40Var.f108630s, false, 4, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ViewGroup viewGroup2 = v40Var.f108637z;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("localBubbleContainer");
                throw null;
            }
            viewGroup2.removeAllViews();
            ViewGroup viewGroup3 = v40Var.f108637z;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("localBubbleContainer");
                throw null;
            }
            viewGroup3.setVisibility(8);
            ScrollView scrollView2 = v40Var.f108635x;
            if (scrollView2 == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainerScrollView");
                throw null;
            }
            scrollView2.setVisibility(0);
            ul0 ul0Var2 = v40Var.f108633v;
            if (ul0Var2 != null) {
                ul0Var2.g0();
            }
            if (v40Var.f108632u == null && (ctVar = (y62.ct) v40Var.T0(y62.ct.class)) != null) {
                ctVar.P3(v40Var);
            }
            i.a1(v40Var, null, v40Var.f108630s, false, 4, null);
        }
    }
}
