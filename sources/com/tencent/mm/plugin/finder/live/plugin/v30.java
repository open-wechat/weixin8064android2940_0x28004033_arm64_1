package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class v30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f108620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ul0 f108621e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ul0 f108622f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f108623g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f108624h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v30(v40 v40Var, ul0 ul0Var, ul0 ul0Var2, View view, View view2) {
        super(0);
        this.f108620d = v40Var;
        this.f108621e = ul0Var;
        this.f108622f = ul0Var2;
        this.f108623g = view;
        this.f108624h = view2;
    }

    @Override // di5.a
    public Object invoke() {
        v40 v40Var = this.f108620d;
        v40Var.getClass();
        ul0 ul0Var = this.f108621e;
        if (ul0Var instanceof y70) {
            v40Var.A1(this.f108622f, ul0Var);
        } else {
            v40Var.C1("addPromoteBubbleAnim", this.f108623g);
            ViewGroup viewGroup = v40Var.f108634w;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                throw null;
            }
            viewGroup.addView(this.f108624h);
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                throw null;
            }
            viewGroup.requestLayout();
            i.a1(v40Var, null, v40Var.f108630s, false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
