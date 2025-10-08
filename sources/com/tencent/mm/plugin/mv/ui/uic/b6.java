package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public final class b6 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h6 f142241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f142242b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e8 f142243c;

    public b6(h6 h6Var, ImageView imageView, e8 e8Var) {
        this.f142241a = h6Var;
        this.f142242b = imageView;
        this.f142243c = e8Var;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b imageData) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageData, "imageData");
        String str = this.f142241a.f142364d;
        Object[] objArr = new Object[2];
        objArr[0] = url;
        objArr[1] = Boolean.valueOf(imageData.f439715d != null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "onImageLoadFinish %s %b", objArr);
        Bitmap bitmap = imageData.f439715d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ah0.v.V(new a6(imageData.f439715d, this.f142242b, this.f142243c));
    }

    @Override // xu0.h
    public Bitmap b(String url, View view, yu0.b imageData) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageData, "imageData");
        return null;
    }

    @Override // xu0.h
    public void c(String url, View view) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
    }
}
