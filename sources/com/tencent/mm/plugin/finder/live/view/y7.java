package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class y7 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f110412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f110413b;

    public y7(ImageView imageView, FinderLiveMiniView finderLiveMiniView) {
        this.f110412a = imageView;
        this.f110413b = finderLiveMiniView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        de5.c cVarJ;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ImageView imageView = this.f110412a;
            FinderLiveMiniView finderLiveMiniView = this.f110413b;
            rd5.u0 u0Var = rd5.t0.f344539d;
            x7 x7Var = new x7(bitmap, imageView, finderLiveMiniView);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            cVarJ = t0Var.j(x7Var, 0L);
        } else {
            cVarJ = null;
        }
        if (cVarJ == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f110413b.getTAG(), "loadBackgroundImage resource is empty!", null);
        }
    }
}
