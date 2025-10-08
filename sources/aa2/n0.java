package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f2038d;

    /* renamed from: e */
    public final /* synthetic */ q0 f2039e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context, q0 q0Var) {
        super(0);
        this.f2038d = context;
        this.f2039e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new v(this.f2038d, new m0(this.f2039e));
    }
}
