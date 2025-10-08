package kotlinx.coroutines;

/* loaded from: classes12.dex */
public class t2 extends b3 implements b0 {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f293324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(q2 q2Var) {
        super(true);
        boolean z16 = true;
        M(q2Var);
        w wVarI = I();
        x xVar = wVarI instanceof x ? (x) wVarI : null;
        if (xVar == null) {
            z16 = false;
            break;
        }
        b3 b3VarW = xVar.w();
        while (!b3VarW.F()) {
            w wVarI2 = b3VarW.I();
            x xVar2 = wVarI2 instanceof x ? (x) wVarI2 : null;
            if (xVar2 == null) {
                z16 = false;
                break;
            }
            b3VarW = xVar2.w();
        }
        this.f293324e = z16;
    }

    @Override // kotlinx.coroutines.b3
    public boolean F() {
        return this.f293324e;
    }

    @Override // kotlinx.coroutines.b3
    public boolean G() {
        return true;
    }
}
