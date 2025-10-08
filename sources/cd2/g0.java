package cd2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class g0 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f22981a;

    public g0(ImageView imageView) {
        this.f22981a = imageView;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        if (bitmap == null) {
            return;
        }
        o65.d dVar = new o65.d();
        dVar.b(bitmap);
        ImageView imageView = this.f22981a;
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        dVar.f316908e.f316957b.d();
        dVar.a(new f0(imageView));
    }
}
