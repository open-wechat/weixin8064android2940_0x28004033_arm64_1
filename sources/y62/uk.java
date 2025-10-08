package y62;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class uk implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wk f431914a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f431915b;

    public uk(wk wkVar, ImageView imageView) {
        this.f431914a = wkVar;
        this.f431915b = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new tk((Bitmap) obj, this.f431914a, this.f431915b));
    }
}
