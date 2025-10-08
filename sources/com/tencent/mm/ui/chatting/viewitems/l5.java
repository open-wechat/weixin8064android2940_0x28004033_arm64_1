package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class l5 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f191698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f191699e;

    public l5(m5 m5Var, Bitmap bitmap) {
        this.f191699e = m5Var;
        this.f191698d = bitmap;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m5 m5Var = this.f191699e;
        m5Var.f191763b.f191968f.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = m5Var.f191763b.f191968f.getHeight();
        int width = m5Var.f191763b.f191968f.getWidth();
        if (height == 0) {
            height = is4.a.h(m5Var.f191762a, R.dimen.f37054s9);
        }
        if (width == 0) {
            width = is4.a.h(m5Var.f191762a, R.dimen.s_);
        }
        boolean z16 = m5Var.f191763b.f191969g;
        Bitmap bitmap = this.f191698d;
        m5Var.f191763b.f191968f.setBackgroundDrawable(new BitmapDrawable(z16 ? com.tencent.mm.sdk.platformtools.x.p(bitmap, R.drawable.bzr, width, height) : com.tencent.mm.sdk.platformtools.x.p(bitmap, R.drawable.bzx, width, height)));
        return true;
    }
}
