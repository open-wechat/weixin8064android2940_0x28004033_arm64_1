package com.tencent.mm.plugin.appbrand.widget.recent;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes3.dex */
public final class x0 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f86808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86810f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f86811g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f86812h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f86813i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f86814m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f86815n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f86816o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f86817p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f86818q;

    public x0(int i16, int i17, int i18, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        this.f86808d = i16;
        this.f86809e = i17;
        this.f86810f = i18;
        this.f86811g = f16;
        this.f86812h = f17;
        this.f86813i = f18;
        this.f86814m = f19;
        this.f86815n = f26;
        this.f86816o = f27;
        this.f86817p = f28;
        this.f86818q = f29;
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
        if (!(h3VarV0 instanceof t)) {
            outRect.top = 0;
            outRect.left = 0;
            outRect.right = 0;
            return;
        }
        if (iT0 == -1) {
            iT0 = ((t) h3VarV0).getOldPosition();
        }
        int i16 = iT0 - this.f86808d;
        if (i16 / 4 >= 1) {
            outRect.top = this.f86809e;
        } else {
            outRect.top = this.f86810f;
        }
        outRect.bottom = 0;
        int i17 = i16 % 4;
        if (i17 == 0) {
            outRect.left = (int) this.f86811g;
            outRect.right = (int) this.f86812h;
            return;
        }
        if (i17 == 1) {
            outRect.left = (int) this.f86813i;
            outRect.right = (int) this.f86814m;
        } else if (i17 == 2) {
            outRect.left = (int) this.f86815n;
            outRect.right = (int) this.f86816o;
        } else {
            if (i17 != 3) {
                return;
            }
            outRect.left = (int) this.f86817p;
            outRect.right = (int) this.f86818q;
        }
    }
}
