package re2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class z implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ c0 f344627a;

    public z(c0 c0Var) {
        this.f344627a = c0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        c0 c0Var = this.f344627a;
        ImageView imageViewY = c0Var.y();
        if (imageViewY != null) {
            imageViewY.post(new y(bitmap, c0Var));
        }
    }
}
