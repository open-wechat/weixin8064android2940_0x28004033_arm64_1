package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f192217d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f192218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f192220g;

    public r2(h2 h2Var, a2 a2Var, nx4.c cVar, Bitmap bitmap) {
        this.f192218e = a2Var;
        this.f192219f = cVar;
        this.f192220g = bitmap;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean z16 = this.f192217d;
        a2 a2Var = this.f192218e;
        if (z16) {
            a2Var.f190520r.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
        a2Var.f190520r.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f192217d = true;
        nx4.c cVar = this.f192219f;
        int iB = is4.a.b(cVar.g(), 24);
        Bitmap bitmapO = this.f192220g;
        if (bitmapO == null || bitmapO.isRecycled()) {
            bitmapO = com.tencent.mm.sdk.platformtools.x.o(cVar.g().getResources().getColor(R.color.f35643hr), iB, iB);
        }
        int height = bitmapO.getHeight();
        if (iB > height) {
            iB = height;
        }
        Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(com.tencent.mm.sdk.platformtools.x.E0(Bitmap.createScaledBitmap(bitmapO, iB, iB, true), 0.9f), 20);
        int height2 = a2Var.f190520r.getHeight();
        int width = a2Var.f190520r.getWidth();
        if (height2 == 0) {
            height2 = is4.a.h(cVar.g(), R.dimen.f37054s9);
        }
        if (width == 0) {
            width = is4.a.h(cVar.g(), R.dimen.s_);
        }
        a2Var.f190520r.setBackgroundDrawable(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.p(bitmapS, R.drawable.bzr, width, height2)));
        return true;
    }
}
