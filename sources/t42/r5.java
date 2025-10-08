package t42;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class r5 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ ImageView f361206a;

    public r5(v5 v5Var, ImageView imageView) {
        this.f361206a = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        oh5.f0 f0Var;
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = this.f361206a;
        if (bitmap != null) {
            ah0.v.V(new q5(imageView, bitmap));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            imageView.setVisibility(8);
        }
    }
}
