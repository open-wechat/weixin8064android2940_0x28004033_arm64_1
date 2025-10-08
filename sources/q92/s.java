package q92;

import android.content.Context;
import y92.r1;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ka2.w f333960d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ka2.w wVar) {
        super(0);
        this.f333960d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        ka2.w wVar = this.f333960d;
        Context context = wVar.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new r1(context, wVar.S0(), wVar);
    }
}
