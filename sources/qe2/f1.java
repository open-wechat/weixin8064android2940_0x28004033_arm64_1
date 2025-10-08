package qe2;

import android.graphics.Bitmap;
import wq4.ur1;

/* loaded from: classes.dex */
public final class f1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f336149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f336150b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j1 f336151c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ur1 f336152d;

    public f1(z0 z0Var, String str, j1 j1Var, ur1 ur1Var) {
        this.f336149a = z0Var;
        this.f336150b = str;
        this.f336151c = j1Var;
        this.f336152d = ur1Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new e1((Bitmap) obj, this.f336149a, this.f336150b, this.f336151c, this.f336152d));
    }
}
