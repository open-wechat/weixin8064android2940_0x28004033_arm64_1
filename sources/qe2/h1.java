package qe2;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class h1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f336172a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f336173b;

    public h1(z0 z0Var, String str) {
        this.f336172a = z0Var;
        this.f336173b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new g1((Bitmap) obj, this.f336172a, this.f336173b));
    }
}
