package xp4;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class e0 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f425949a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f425950b;

    public e0(String str, ImageView imageView) {
        this.f425949a = str;
        this.f425950b = imageView;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b imageData) {
        Bitmap bitmap;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageData, "imageData");
        if ((imageData.f439712a != 0 || (bitmap = imageData.f439715d) == null || bitmap.isRecycled()) && kotlin.jvm.internal.o.b(url, this.f425949a)) {
            ah0.v.V(new d0(this.f425950b));
        }
    }

    @Override // xu0.h
    public Bitmap b(String url, View view, yu0.b imageData) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageData, "imageData");
        Bitmap bitmap = imageData.f439715d;
        kotlin.jvm.internal.o.f(bitmap, "bitmap");
        return bitmap;
    }

    @Override // xu0.h
    public void c(String url, View view) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
    }
}
