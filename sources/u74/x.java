package u74;

import b94.e2;
import b94.k2;
import gf5.kb0;
import oh5.f0;
import urgen.ur_0025.UR_C8FE;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f370825d;

    /* renamed from: e */
    public final /* synthetic */ kb0 f370826e;

    /* renamed from: f */
    public final /* synthetic */ z f370827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(boolean z16, kb0 kb0Var, z zVar) {
        super(0);
        this.f370825d = z16;
        this.f370826e = kb0Var;
        this.f370827f = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f370825d) {
            z74.b.f442414b.b(this.f370826e, 14);
        }
        e2 e2VarM = this.f370827f.m();
        if (e2VarM != null) {
            UR_C8FE.UR_4C4D(((k2) e2VarM).getCppPointer());
        }
        return f0.f319900a;
    }
}
