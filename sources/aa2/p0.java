package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f2042d;

    /* renamed from: e */
    public final /* synthetic */ q0 f2043e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context context, q0 q0Var) {
        super(0);
        this.f2042d = context;
        this.f2043e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new e0(this.f2042d, new o0(this.f2043e));
    }
}
