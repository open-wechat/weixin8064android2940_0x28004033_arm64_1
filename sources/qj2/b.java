package qj2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f337602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f337603e;

    public b(Bitmap bitmap, ImageView imageView) {
        this.f337602d = bitmap;
        this.f337603e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o65.d dVar = new o65.d();
        Bitmap resource = this.f337602d;
        o.f(resource, "$resource");
        dVar.b(resource);
        ImageView imageView = this.f337603e;
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        dVar.f316908e.f316957b.d();
        dVar.a(new a(imageView));
    }
}
