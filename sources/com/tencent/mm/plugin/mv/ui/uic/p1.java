package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f142537d;

    public p1(s1 s1Var) {
        this.f142537d = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawable;
        View view = this.f142537d.f142599e;
        kotlin.jvm.internal.o.d(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.cl7);
        Bitmap bitmap = (imageView == null || (drawable = imageView.getDrawable()) == null) ? null : ((BitmapDrawable) drawable).getBitmap();
        if (bitmap == null) {
            return;
        }
        o65.d dVar = new o65.d();
        dVar.b(bitmap);
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        o65.p pVar = dVar.f316908e;
        ra5.b bVar = (ra5.b) pVar.f316957b.g(ra5.k.BlurEffect);
        if (bVar != null) {
            bVar.d(20.0f);
        }
        pVar.f316957b.c(bVar);
        dVar.a(new o1(imageView));
    }
}
