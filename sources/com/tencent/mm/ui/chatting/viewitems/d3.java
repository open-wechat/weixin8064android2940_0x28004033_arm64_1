package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f190782d;

    /* renamed from: e */
    public final /* synthetic */ e3 f190783e;

    public d3(e3 e3Var, Bitmap bitmap) {
        this.f190783e = e3Var;
        this.f190782d = bitmap;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        e3 e3Var = this.f190783e;
        e3Var.f190864a.f190520r.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = e3Var.f190864a.f190520r.getHeight();
        int width = e3Var.f190864a.f190520r.getWidth();
        if (height == 0) {
            height = is4.a.h(e3Var.f190865b.g(), R.dimen.s9);
        }
        if (width == 0) {
            width = is4.a.h(e3Var.f190865b.g(), R.dimen.s_);
        }
        e3Var.f190864a.f190520r.setBackgroundDrawable(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.p(this.f190782d, R.drawable.bzx, width, height)));
        return true;
    }
}
