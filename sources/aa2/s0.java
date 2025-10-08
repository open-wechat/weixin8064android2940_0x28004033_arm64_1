package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f2051d;

    /* renamed from: e */
    public final /* synthetic */ w0 f2052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Context context, w0 w0Var) {
        super(0);
        this.f2051d = context;
        this.f2052e = w0Var;
    }

    @Override // di5.a
    public Object invoke() {
        w0 w0Var = this.f2052e;
        return new t(this.f2051d, w0Var.H, new r0(w0Var));
    }
}
