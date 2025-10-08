package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class p90 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ ImageView f107805a;

    /* renamed from: b */
    public final /* synthetic */ w90 f107806b;

    /* renamed from: c */
    public final /* synthetic */ qd2.g0 f107807c;

    /* renamed from: d */
    public final /* synthetic */ View f107808d;

    public p90(ImageView imageView, w90 w90Var, qd2.g0 g0Var, View view) {
        this.f107805a = imageView;
        this.f107806b = w90Var;
        this.f107807c = g0Var;
        this.f107808d = view;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new o90((Bitmap) obj, this.f107805a, this.f107806b, this.f107807c, this.f107808d));
    }
}
