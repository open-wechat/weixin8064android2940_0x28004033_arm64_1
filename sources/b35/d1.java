package b35;

import java.util.HashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f11716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f11717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.x f11718f;

    public d1(HashMap map, g1 g1Var, x25.x xVar) {
        this.f11716d = map;
        this.f11717e = g1Var;
        this.f11718f = xVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar = (fs2.u) obj;
        Integer num = new Integer(0);
        HashMap map = this.f11716d;
        map.put(num, uVar);
        g1 g1Var = this.f11717e;
        ft4.f fVarD3 = g1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.t(this.f11718f, map, g1.I3(g1Var, 0, ((Boolean) ((oh5.n) g1Var.f11734d).getValue()).booleanValue(), uVar)));
        }
        return oh5.f0.f319900a;
    }
}
