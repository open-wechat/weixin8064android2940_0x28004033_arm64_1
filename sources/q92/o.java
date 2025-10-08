package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333952d;

    /* renamed from: e */
    public final /* synthetic */ ka2.w f333953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b0 b0Var, ka2.w wVar) {
        super(0);
        this.f333952d = b0Var;
        this.f333953e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f333952d.f333879d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ka2.w wVar = this.f333953e;
        return new oa2.c(context, wVar, wVar);
    }
}
