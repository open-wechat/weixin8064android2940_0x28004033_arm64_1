package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333956d;

    /* renamed from: e */
    public final /* synthetic */ ka2.w f333957e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(b0 b0Var, ka2.w wVar) {
        super(0);
        this.f333956d = b0Var;
        this.f333957e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f333956d.f333879d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ka2.w wVar = this.f333957e;
        return new oa2.f(context, wVar, wVar);
    }
}
