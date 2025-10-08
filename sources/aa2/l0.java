package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f2033d;

    /* renamed from: e */
    public final /* synthetic */ q0 f2034e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Context context, q0 q0Var) {
        super(0);
        this.f2033d = context;
        this.f2034e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new z(this.f2033d, new k0(this.f2034e));
    }
}
