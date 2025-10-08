package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.widget.d0 f86005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc1.e f86006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f86007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f86008g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(com.tencent.mm.plugin.appbrand.widget.d0 d0Var, yc1.e eVar, LinearLayout linearLayout, j0 j0Var) {
        super(1);
        this.f86005d = d0Var;
        this.f86006e = eVar;
        this.f86007f = linearLayout;
        this.f86008g = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        RelativeLayout.LayoutParams layoutParamsC = this.f86005d.c();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = this.f86007f;
        yc1.e eVar = this.f86006e;
        eVar.b(linearLayout, layoutParams);
        eVar.a((View) obj, layoutParamsC);
        eVar.setExternalHeaderAnchor(this.f86008g.f85925a.f70478r);
        return oh5.f0.f319900a;
    }
}
