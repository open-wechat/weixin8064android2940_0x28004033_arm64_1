package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import wq4.hr1;

/* loaded from: classes.dex */
public final class o90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f107703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f107704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w90 f107705f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.g0 f107706g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f107707h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o90(Bitmap bitmap, ImageView imageView, w90 w90Var, qd2.g0 g0Var, View view) {
        super(0);
        this.f107703d = bitmap;
        this.f107704e = imageView;
        this.f107705f = w90Var;
        this.f107706g = g0Var;
        this.f107707h = view;
    }

    @Override // di5.a
    public Object invoke() {
        w90 w90Var = this.f107705f;
        Bitmap bitmap = this.f107703d;
        if (bitmap != null) {
            this.f107704e.setImageBitmap(bitmap);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(w90Var.f108833h, "resource is null!", null);
        }
        View itemView = this.f107707h;
        kotlin.jvm.internal.o.f(itemView, "$itemView");
        Bitmap bitmap2 = this.f107703d;
        qd2.g0 g0Var = this.f107706g;
        boolean z16 = g0Var.f335584v.getBoolean(2);
        w90Var.getClass();
        hr1 hr1Var = g0Var.f335584v;
        String string = hr1Var.getString(1);
        if (string == null || string.length() == 0) {
            gf5.m20 m20VarS0 = md2.k4.f304092a.S0(hr1Var);
            String strC = m20VarS0 != null ? m20VarS0.c() : null;
            w90Var.d(strC == null ? "" : strC, itemView, bitmap2, g0Var, z16);
        } else {
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
            String string2 = hr1Var.getString(1);
            gj0.c cVarA = m1Var.a(new oe2.z3(string2 != null ? string2 : "", com.tencent.mm.plugin.finder.storage.f40.f119622f));
            cVarA.f247285d = new u90(itemView, w90Var, g0Var, z16, bitmap2);
            cVarA.f();
        }
        return oh5.f0.f319900a;
    }
}
