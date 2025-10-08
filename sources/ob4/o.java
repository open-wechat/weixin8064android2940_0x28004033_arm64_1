package ob4;

import gm0.d0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(y yVar) {
        super(0);
        this.f317725d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f317725d.f317744i;
        if (d0Var != null) {
            d0Var.n();
        }
        km0.a aVar = this.f317725d.f317743h;
        if (aVar != null) {
            aVar.d();
        }
        this.f317725d.f317746k = true;
        this.f317725d.c();
        return f0.f319900a;
    }
}
