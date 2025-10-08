package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class yi implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ ImageView f105292a;

    /* renamed from: b */
    public final /* synthetic */ dj f105293b;

    /* renamed from: c */
    public final /* synthetic */ ImageView f105294c;

    public yi(ImageView imageView, dj djVar, ImageView imageView2) {
        this.f105292a = imageView;
        this.f105293b = djVar;
        this.f105294c = imageView2;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = this.f105292a;
        if (imageView != null) {
            imageView.setImageDrawable(new ColorDrawable(this.f105293b.f100708a.getResources().getColor(R.color.l)));
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        o65.d dVar = new o65.d();
        dVar.b(bitmap);
        ImageView imageView2 = this.f105294c;
        int width = imageView2.getWidth();
        int height = imageView2.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        ra5.b bVarB = dVar.f316908e.f316957b.b();
        bVarB.d(20.0f);
        bVarB.e(5.0f);
        dVar.a(new xi(imageView2));
    }
}
