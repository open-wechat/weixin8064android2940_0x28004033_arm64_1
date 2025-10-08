package q92;

import android.content.Context;
import y92.f2;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ka2.w f333919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ka2.w wVar) {
        super(0);
        this.f333919d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        ka2.w wVar = this.f333919d;
        Context context = wVar.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new f2(context, wVar.S0(), wVar);
    }
}
