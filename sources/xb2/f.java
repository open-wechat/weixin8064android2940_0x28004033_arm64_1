package xb2;

import kotlin.jvm.internal.q;
import oh5.f0;
import v72.o1;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f422178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p pVar) {
        super(0);
        this.f422178d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f422178d;
        o1 o1Var = pVar.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var.f379920j.setVisibility(0);
        o1 o1Var2 = pVar.f422200o;
        if (o1Var2 != null) {
            o1Var2.f379912b.setVisibility(4);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("uiBinding");
        throw null;
    }
}
