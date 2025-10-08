package b92;

import android.content.Context;

/* loaded from: classes14.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f13291d;

    /* renamed from: e */
    public final /* synthetic */ k0 f13292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context, k0 k0Var) {
        super(0);
        this.f13291d = context;
        this.f13292e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f13292e;
        return new c1(this.f13291d, k0Var, k0Var.f13302d, k0Var.getPluginAbility());
    }
}
