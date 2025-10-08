package rc2;

import wq4.jx1;
import wq4.u42;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f344206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jx1 f344207e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u42 f344208f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(j1 j1Var, jx1 jx1Var, u42 u42Var) {
        super(0);
        this.f344206d = j1Var;
        this.f344207e = jx1Var;
        this.f344208f = u42Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f344206d;
        jx1 jx1Var = this.f344207e;
        j1Var.f344226p = jx1Var;
        if (this.f344208f.getInteger(1) > 0) {
            j1Var.f344227q.postValue(jx1Var);
        }
        return oh5.f0.f319900a;
    }
}
