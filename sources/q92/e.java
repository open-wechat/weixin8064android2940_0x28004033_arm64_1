package q92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f333902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f333902d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f333902d;
        Context context = fVar.f333904a.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new b92.k0(context, fVar, fVar.f333904a);
    }
}
