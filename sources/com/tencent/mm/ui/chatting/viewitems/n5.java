package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n5 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f191856d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f191857e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f191858f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o5 f191859g;

    public n5(o5 o5Var, Context context, Bitmap bitmap) {
        this.f191859g = o5Var;
        this.f191857e = context;
        this.f191858f = bitmap;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean z16 = this.f191856d;
        o5 o5Var = this.f191859g;
        if (z16) {
            o5Var.f191968f.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
        o5Var.f191968f.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f191856d = true;
        Context context = this.f191857e;
        int iB = is4.a.b(context, 24);
        Bitmap bitmapO = this.f191858f;
        if (bitmapO == null || bitmapO.isRecycled()) {
            bitmapO = com.tencent.mm.sdk.platformtools.x.o(context.getResources().getColor(R.color.f35643hr), iB, iB);
        }
        int height = bitmapO.getHeight();
        if (iB > height) {
            iB = height;
        }
        Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(com.tencent.mm.sdk.platformtools.x.E0(Bitmap.createScaledBitmap(bitmapO, iB, iB, true), 0.9f), 20);
        int height2 = o5Var.f191968f.getHeight();
        int width = o5Var.f191968f.getWidth();
        if (height2 == 0) {
            height2 = is4.a.h(context, R.dimen.f37054s9);
        }
        if (width == 0) {
            width = is4.a.h(context, R.dimen.s_);
        }
        o5Var.f191968f.setBackgroundDrawable(new BitmapDrawable(o5Var.f191969g ? com.tencent.mm.sdk.platformtools.x.p(bitmapS, R.drawable.bzr, width, height2) : com.tencent.mm.sdk.platformtools.x.p(bitmapS, R.drawable.bzx, width, height2)));
        return true;
    }
}
