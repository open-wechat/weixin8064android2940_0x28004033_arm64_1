package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class p2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f192032d;

    /* renamed from: e */
    public final /* synthetic */ q2 f192033e;

    public p2(q2 q2Var, Bitmap bitmap) {
        this.f192033e = q2Var;
        this.f192032d = bitmap;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        q2 q2Var = this.f192033e;
        q2Var.f192145a.f190520r.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = q2Var.f192145a.f190520r.getHeight();
        int width = q2Var.f192145a.f190520r.getWidth();
        if (height == 0) {
            height = is4.a.h(q2Var.f192146b.g(), R.dimen.s9);
        }
        if (width == 0) {
            width = is4.a.h(q2Var.f192146b.g(), R.dimen.s_);
        }
        q2Var.f192145a.f190520r.setBackgroundDrawable(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.p(this.f192032d, R.drawable.bzr, width, height)));
        return true;
    }
}
