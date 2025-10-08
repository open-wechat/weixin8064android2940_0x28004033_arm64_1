package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;

/* loaded from: classes3.dex */
public final class a70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h70 f105938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a70(h70 h70Var) {
        super(0);
        this.f105938d = h70Var;
    }

    @Override // di5.a
    public Object invoke() {
        h70 h70Var = this.f105938d;
        ei0.v0 v0VarD = h70Var.d();
        if (v0VarD != null) {
            FinderLiveFloatContainer finderLiveFloatContainer = h70Var.f106827g;
            ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int marginEnd = marginLayoutParams != null ? marginLayoutParams.getMarginEnd() : 0;
            ViewGroup.LayoutParams layoutParams2 = finderLiveFloatContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            v0VarD.Y(marginEnd, marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0);
        }
        return oh5.f0.f319900a;
    }
}
