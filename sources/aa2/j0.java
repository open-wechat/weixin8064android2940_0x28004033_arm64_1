package aa2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f2027d;

    /* renamed from: e */
    public final /* synthetic */ q0 f2028e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, q0 q0Var) {
        super(0);
        this.f2027d = context;
        this.f2028e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new x(this.f2027d, new i0(this.f2028e));
    }
}
