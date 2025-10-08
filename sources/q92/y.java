package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333971d;

    /* renamed from: e */
    public final /* synthetic */ ka2.w f333972e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, ka2.w wVar) {
        super(0);
        this.f333971d = b0Var;
        this.f333972e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f333971d.f333879d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ka2.w wVar = this.f333972e;
        return new oa2.k(context, wVar, wVar);
    }
}
