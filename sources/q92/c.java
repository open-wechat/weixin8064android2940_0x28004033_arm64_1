package q92;

import android.content.Context;
import b92.n0;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f333896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f333896d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f333896d;
        Context context = fVar.f333904a.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ka2.w wVar = fVar.f333904a;
        return new n0(context, wVar, wVar);
    }
}
