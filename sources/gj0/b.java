package gj0;

import android.widget.ImageView;
import di5.p;
import ij0.e;
import kotlin.jvm.internal.o;
import mj0.d;
import mj0.n;

/* loaded from: classes15.dex */
public final class b extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(sj0.a reqValue, e mImageLoaderConfiguration) {
        super(reqValue, mImageLoaderConfiguration);
        o.g(reqValue, "reqValue");
        o.g(mImageLoaderConfiguration, "mImageLoaderConfiguration");
    }

    @Override // gj0.c, fj0.b
    public void a() {
        if (this.f247293l == null) {
            this.f247293l = new mj0.a();
        }
        f();
    }

    @Override // fj0.b
    public void b(ImageView imageView, boolean z16) {
        o.g(imageView, "imageView");
        if (this.f247293l == null) {
            this.f247293l = new d(new n(imageView, this.f247282a), z16);
        }
        f();
    }

    @Override // fj0.b
    public void c(ImageView imageView) {
        o.g(imageView, "imageView");
        if (this.f247293l == null) {
            this.f247293l = new d(new n(imageView, this.f247282a));
        }
        f();
    }

    public final void j(ImageView imageView, p pVar) {
        o.g(imageView, "imageView");
        if (this.f247293l == null) {
            this.f247293l = new a(pVar, new n(imageView));
        }
        f();
    }
}
