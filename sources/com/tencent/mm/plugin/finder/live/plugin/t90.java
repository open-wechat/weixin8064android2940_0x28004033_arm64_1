package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes.dex */
public final class t90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f108394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w90 f108395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.g0 f108396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f108397h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108398i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t90(Bitmap bitmap, View view, w90 w90Var, qd2.g0 g0Var, boolean z16, Bitmap bitmap2) {
        super(0);
        this.f108393d = bitmap;
        this.f108394e = view;
        this.f108395f = w90Var;
        this.f108396g = g0Var;
        this.f108397h = z16;
        this.f108398i = bitmap2;
    }

    @Override // di5.a
    public Object invoke() {
        qd2.g0 g0Var = this.f108396g;
        w90 w90Var = this.f108395f;
        Bitmap bitmap = this.f108393d;
        if (bitmap != null) {
            this.f108394e.setBackgroundDrawable(new BitmapDrawable(w90Var.f108829d.getResources(), bitmap));
            w90Var.c(g0Var, false, this.f108397h);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(w90Var.f108833h, "resource is null!", null);
            w90 w90Var2 = this.f108395f;
            gf5.m20 m20VarS0 = md2.k4.f304092a.S0(g0Var.f335584v);
            String strC = m20VarS0 != null ? m20VarS0.c() : null;
            w90Var2.d(strC == null ? "" : strC, this.f108394e, this.f108398i, this.f108396g, this.f108397h);
        }
        return oh5.f0.f319900a;
    }
}
