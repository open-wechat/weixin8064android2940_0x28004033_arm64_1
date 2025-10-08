package wk2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i5 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ u5 f392933a;

    public i5(u5 u5Var) {
        this.f392933a = u5Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) throws Resources.NotFoundException {
        Bitmap bitmap = (Bitmap) obj;
        u5 u5Var = this.f392933a;
        if (bitmap == null) {
            u5Var.i().setVisibility(8);
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float dimension = u5Var.i().getContext().getResources().getDimension(R.dimen.cn);
        ah0.v.V(new h5(u5Var, (width * dimension) / height, dimension));
    }
}
