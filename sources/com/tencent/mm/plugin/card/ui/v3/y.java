package com.tencent.mm.plugin.card.ui.v3;

import android.view.ViewGroup;

/* loaded from: classes4.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f90022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f90023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f90024f;

    public y(CouponCardListUI couponCardListUI, kotlin.jvm.internal.h0 h0Var, di5.a aVar) {
        this.f90022d = couponCardListUI;
        this.f90023e = h0Var;
        this.f90024f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = this.f90023e;
        int height = ((ViewGroup) h0Var.f292782d).getHeight();
        CouponCardListUI couponCardListUI = this.f90022d;
        couponCardListUI.I = height;
        couponCardListUI.f89873J = ((ViewGroup) h0Var.f292782d).getWidth();
        this.f90024f.invoke();
    }
}
