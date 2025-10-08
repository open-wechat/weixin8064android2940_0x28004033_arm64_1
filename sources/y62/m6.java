package y62;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class m6 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f431241a;

    public m6(ImageView imageView) {
        this.f431241a = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new l6(this.f431241a, (Bitmap) obj));
    }
}
