package gt0;

import j1.p4;
import x0.q1;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f255664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q1 q1Var) {
        super(0);
        this.f255664d = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        q1 q1Var = this.f255664d;
        ft0.n nVar = q1Var instanceof ft0.n ? (ft0.n) q1Var : null;
        if (nVar != null) {
            return (Integer) ((p4) nVar.f233353e).getValue();
        }
        return null;
    }
}
