package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l3 f114843d;

    /* renamed from: e */
    public final /* synthetic */ int f114844e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(l3 l3Var, int i16) {
        super(1);
        this.f114843d = l3Var;
        this.f114844e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ViewGroup.LayoutParams layoutParams = it.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.f114843d.f114862e;
        }
        ViewGroup.LayoutParams layoutParams2 = it.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = this.f114844e;
        }
        return oh5.f0.f319900a;
    }
}
