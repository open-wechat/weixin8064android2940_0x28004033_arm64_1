package com.tencent.mm.plugin.appbrand.widget.recent;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes3.dex */
public final class y0 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f86819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f86822g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f86823h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f86824i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f86825m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f86826n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f86827o;

    public y0(int i16, int i17, int i18, float f16, float f17, float f18, float f19, float f26, float f27) {
        this.f86819d = i16;
        this.f86820e = i17;
        this.f86821f = i18;
        this.f86822g = f16;
        this.f86823h = f17;
        this.f86824i = f18;
        this.f86825m = f19;
        this.f86826n = f26;
        this.f86827o = f27;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        h3 h3VarV0 = parent.v0(view);
        if (!(h3VarV0 instanceof g0)) {
            outRect.top = 0;
            outRect.left = 0;
            outRect.right = 0;
            return;
        }
        if (iT0 == -1) {
            iT0 = ((g0) h3VarV0).getOldPosition();
        }
        int i16 = iT0 - this.f86819d;
        if (i16 / 3 >= 1) {
            outRect.top = this.f86820e;
        } else {
            outRect.top = this.f86821f;
        }
        outRect.bottom = 0;
        int i17 = i16 % 3;
        if (i17 == 0) {
            outRect.left = (int) this.f86822g;
            outRect.right = (int) this.f86823h;
        } else if (i17 == 1) {
            outRect.left = (int) this.f86824i;
            outRect.right = (int) this.f86825m;
        } else {
            if (i17 != 2) {
                return;
            }
            outRect.left = (int) this.f86826n;
            outRect.right = (int) this.f86827o;
        }
    }
}
