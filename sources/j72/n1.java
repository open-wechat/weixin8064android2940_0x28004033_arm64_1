package j72;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class n1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f278279a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f278280b;

    public n1(o1 o1Var, ImageView imageView) {
        this.f278279a = o1Var;
        this.f278280b = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new m1((Bitmap) obj, this.f278279a, this.f278280b));
    }
}
