package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ka2.w f333915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ka2.w wVar) {
        super(0);
        this.f333915d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        ka2.w wVar = this.f333915d;
        Context context = wVar.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ra2.c(context, wVar, wVar);
    }
}
