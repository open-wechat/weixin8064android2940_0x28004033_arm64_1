package fm3;

import c8.h0;
import oh5.f0;

/* loaded from: classes15.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f231802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar, float f16) {
        super(0);
        this.f231801d = jVar;
        this.f231802e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f231801d.f231821f;
        if (h0Var != null) {
            h0Var.k(this.f231802e);
        }
        return f0.f319900a;
    }
}
