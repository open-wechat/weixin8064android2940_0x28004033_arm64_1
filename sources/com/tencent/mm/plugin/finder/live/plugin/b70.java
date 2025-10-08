package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Point;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;

/* loaded from: classes3.dex */
public final class b70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h70 f106067d;

    public b70(h70 h70Var) {
        this.f106067d = h70Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Point pointA;
        ei0.v0 v0VarD;
        h70 h70Var = this.f106067d;
        ei0.v0 v0VarD2 = h70Var.d();
        if (v0VarD2 == null || (pointA = v0VarD2.O().a()) == null) {
            return;
        }
        int i16 = pointA.x;
        int i17 = h70Var.f106828h;
        FinderLiveFloatContainer finderLiveFloatContainer = h70Var.f106827g;
        if (i16 == 0 && pointA.y == 0 && (v0VarD = h70Var.d()) != null) {
            ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            v0VarD.Y(i17, marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
        }
        ei0.v0 v0VarD3 = h70Var.d();
        if (v0VarD3 != null) {
            ViewGroup.LayoutParams layoutParams2 = finderLiveFloatContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            v0VarD3.Y(i17, marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0);
        }
    }
}
