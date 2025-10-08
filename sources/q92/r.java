package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333958d;

    /* renamed from: e */
    public final /* synthetic */ ka2.w f333959e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(b0 b0Var, ka2.w wVar) {
        super(0);
        this.f333958d = b0Var;
        this.f333959e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f333958d.f333879d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ka2.w wVar = this.f333959e;
        return new oa2.g(context, wVar, wVar);
    }
}
