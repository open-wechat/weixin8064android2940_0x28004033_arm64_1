package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f190976d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f190977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f190979g;

    public f3(t2 t2Var, a2 a2Var, nx4.c cVar, Bitmap bitmap) {
        this.f190977e = a2Var;
        this.f190978f = cVar;
        this.f190979g = bitmap;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean z16 = this.f190976d;
        a2 a2Var = this.f190977e;
        if (z16) {
            a2Var.f190520r.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
        a2Var.f190520r.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f190976d = true;
        nx4.c cVar = this.f190978f;
        int iB = is4.a.b(cVar.g(), 24);
        Bitmap bitmapO = this.f190979g;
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
        a2Var.f190520r.setBackgroundDrawable(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.p(bitmapS, R.drawable.bzx, width, height2)));
        return true;
    }
}
