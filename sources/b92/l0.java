package b92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f13325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f13326e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Context context, n0 n0Var) {
        super(0);
        this.f13325d = context;
        this.f13326e = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f13326e;
        return new f92.d(this.f13325d, n0Var.getPluginAbility(), n0Var.getService());
    }
}
