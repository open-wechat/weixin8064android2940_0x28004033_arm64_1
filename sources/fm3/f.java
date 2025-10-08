package fm3;

import c8.h0;
import oh5.f0;

/* loaded from: classes15.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231813d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar) {
        super(0);
        this.f231813d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f231813d;
        h0 h0Var = jVar.f231821f;
        if (h0Var != null) {
            h0Var.l();
        }
        h0 h0Var2 = jVar.f231821f;
        if (h0Var2 != null) {
            h0Var2.release();
        }
        return f0.f319900a;
    }
}
