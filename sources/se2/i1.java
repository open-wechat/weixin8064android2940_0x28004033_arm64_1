package se2;

import android.graphics.Bitmap;
import wq4.a34;

/* loaded from: classes3.dex */
public final class i1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f355035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a34 f355036b;

    public i1(l1 l1Var, a34 a34Var) {
        this.f355035a = l1Var;
        this.f355036b = a34Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new h1((Bitmap) obj, this.f355035a, this.f355036b));
    }
}
