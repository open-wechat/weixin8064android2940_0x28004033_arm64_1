package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333954d;

    /* renamed from: e */
    public final /* synthetic */ ka2.w f333955e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b0 b0Var, ka2.w wVar) {
        super(0);
        this.f333954d = b0Var;
        this.f333955e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f333954d.f333879d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ka2.w wVar = this.f333955e;
        return new oa2.e(context, wVar, wVar);
    }
}
