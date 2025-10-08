package si5;

import ti5.c1;
import ti5.l0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f356732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jk5.c0 f356733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b0 b0Var, jk5.c0 c0Var) {
        super(0);
        this.f356732d = b0Var;
        this.f356733e = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f356732d;
        v0 v0Var = b0Var.g().f356714a;
        i.f356704d.getClass();
        return l0.c(v0Var, i.f356708h, new c1(this.f356733e, b0Var.g().f356714a)).k();
    }
}
