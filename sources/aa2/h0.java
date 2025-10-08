package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f2022d;

    /* renamed from: e */
    public final /* synthetic */ q0 f2023e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, q0 q0Var) {
        super(0);
        this.f2022d = context;
        this.f2023e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f2023e;
        return new b0(this.f2022d, q0Var.I, new g0(q0Var));
    }
}
