package com.tencent.mm.plugin.fav.ui.gallery;

/* loaded from: classes13.dex */
public class j1 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f95397b;

    public j1(r1 r1Var) {
        this.f95397b = r1Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        r1 r1Var = this.f95397b;
        return (i16 < r1Var.f95441b.size() && ((w0) r1Var.f95441b.get(i16)).f95460c != Integer.MAX_VALUE) ? 1 : 4;
    }
}
