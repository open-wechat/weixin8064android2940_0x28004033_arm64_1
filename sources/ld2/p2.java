package ld2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import wq4.ug1;

/* loaded from: classes.dex */
public final class p2 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f297761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ug1 f297762b;

    public p2(ImageView imageView, ug1 ug1Var) {
        this.f297761a = imageView;
        this.f297762b = ug1Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new o2((Bitmap) obj, this.f297761a, this.f297762b));
    }
}
