package b92;

import android.content.Context;

/* loaded from: classes14.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f13280d;

    /* renamed from: e */
    public final /* synthetic */ k0 f13281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, k0 k0Var) {
        super(0);
        this.f13280d = context;
        this.f13281e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f13281e;
        return new h1(this.f13280d, k0Var, k0Var.f13302d, k0Var.getPluginAbility());
    }
}
