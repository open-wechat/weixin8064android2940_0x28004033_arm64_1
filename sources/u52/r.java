package u52;

import android.content.Intent;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f370132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c0 c0Var) {
        super(3);
        this.f370132d = c0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        Intent it = (Intent) obj3;
        kotlin.jvm.internal.o.g((d15.v) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g(it, "it");
        c0 c0Var = this.f370132d;
        c0Var.f370080i = null;
        c0.a(c0Var, it);
        return f0.f319900a;
    }
}
