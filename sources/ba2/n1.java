package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f13827d;

    /* renamed from: e */
    public final /* synthetic */ q1 f13828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(Context context, q1 q1Var) {
        super(0);
        this.f13827d = context;
        this.f13828e = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        q1 q1Var = this.f13828e;
        return new w0(this.f13827d, q1Var.f13840i, new m1(q1Var));
    }
}
