package t42;

import android.graphics.Bitmap;
import wq4.is;

/* loaded from: classes2.dex */
public final class p7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ is f361166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f361167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y7 f361168f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f361169g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(is isVar, Bitmap bitmap, y7 y7Var, di5.l lVar) {
        super(0);
        this.f361166d = isVar;
        this.f361167e = bitmap;
        this.f361168f = y7Var;
        this.f361169g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
        String string = this.f361166d.getString(0);
        if (!(string instanceof String)) {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        ((s74.m0) tVar).Ka(string, this.f361167e, new o7(this.f361168f, this.f361169g));
        return oh5.f0.f319900a;
    }
}
