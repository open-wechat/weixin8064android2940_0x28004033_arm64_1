package se2;

import android.graphics.Bitmap;
import wq4.xr1;

/* loaded from: classes3.dex */
public final class f1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f355019a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xr1 f355020b;

    public f1(l1 l1Var, xr1 xr1Var) {
        this.f355019a = l1Var;
        this.f355020b = xr1Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new e1((Bitmap) obj, this.f355019a, this.f355020b));
    }
}
