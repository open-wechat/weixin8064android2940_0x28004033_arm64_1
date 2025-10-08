package b35;

import java.util.HashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f11790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f11791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.x f11792f;

    public o0(HashMap map, r0 r0Var, x25.x xVar) {
        this.f11790d = map;
        this.f11791e = r0Var;
        this.f11792f = xVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar = (fs2.u) obj;
        Integer num = new Integer(0);
        HashMap map = this.f11790d;
        map.put(num, uVar);
        r0 r0Var = this.f11791e;
        ft4.f fVarD3 = r0Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.t(this.f11792f, map, r0.I3(r0Var, 0, ((Boolean) ((oh5.n) r0Var.f11806d).getValue()).booleanValue(), uVar)));
        }
        return oh5.f0.f319900a;
    }
}
