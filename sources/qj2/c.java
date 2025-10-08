package qj2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import mj0.n;

/* loaded from: classes3.dex */
public final class c implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f337604a;

    public c(ImageView imageView) {
        this.f337604a = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        ImageView imageView = this.f337604a;
        imageView.post(new b((Bitmap) obj, imageView));
    }
}
