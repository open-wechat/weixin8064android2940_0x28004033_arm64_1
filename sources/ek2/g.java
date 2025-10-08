package ek2;

import android.graphics.Bitmap;
import wq4.dz3;

/* loaded from: classes2.dex */
public final class g implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f221908a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dz3 f221909b;

    public g(h hVar, dz3 dz3Var) {
        this.f221908a = hVar;
        this.f221909b = dz3Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new f(this.f221908a, bitmap, this.f221909b));
        }
    }
}
