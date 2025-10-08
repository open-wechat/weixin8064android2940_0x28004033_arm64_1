package b35;

import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f11701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.x f11702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11703f;

    public b1(g1 g1Var, x25.x xVar, HashMap map) {
        this.f11701d = g1Var;
        this.f11702e = xVar;
        this.f11703f = map;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list = (List) obj;
        ft4.f fVarD3 = this.f11701d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.t(this.f11702e, this.f11703f, list));
        }
        return oh5.f0.f319900a;
    }
}
