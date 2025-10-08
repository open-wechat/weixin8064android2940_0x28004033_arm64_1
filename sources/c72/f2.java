package c72;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f20051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f20052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(l2 l2Var, Bitmap bitmap) {
        super(0);
        this.f20051d = l2Var;
        this.f20052e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        l2 l2Var = this.f20051d;
        b2 b2VarV3 = l2Var.f20097a.V3();
        Bitmap bitmap = this.f20052e;
        b2VarV3.d("select_maas", bitmap, 1.0f);
        l2Var.f20097a.T3().c("select_maas", bitmap);
        return oh5.f0.f319900a;
    }
}
