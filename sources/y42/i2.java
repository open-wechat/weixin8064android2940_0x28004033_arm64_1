package y42;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes6.dex */
public final class i2 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f429579a;

    public i2(View view) {
        this.f429579a = view;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        t2 t2Var = t2.f429717a;
        boolean z16 = bitmap != null;
        View view = this.f429579a;
        if (view != null) {
            ah0.v.V(new j1(z16, view));
        }
    }
}
