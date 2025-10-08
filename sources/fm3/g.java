package fm3;

import c8.h0;
import oh5.f0;

/* loaded from: classes15.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f231814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f231815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z16, j jVar) {
        super(0);
        this.f231814d = z16;
        this.f231815e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f231814d;
        j jVar = this.f231815e;
        if (z16) {
            h0 h0Var = jVar.f231821f;
            jVar.f231820e = h0Var != null ? h0Var.f20512j : 1.0f;
            if (h0Var != null) {
                h0Var.k(0.0f);
            }
        } else {
            h0 h0Var2 = jVar.f231821f;
            if (h0Var2 != null) {
                h0Var2.k(jVar.f231820e);
            }
        }
        return f0.f319900a;
    }
}
