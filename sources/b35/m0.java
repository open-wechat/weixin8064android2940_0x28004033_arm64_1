package b35;

import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f11778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.x f11779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11780f;

    public m0(r0 r0Var, x25.x xVar, HashMap map) {
        this.f11778d = r0Var;
        this.f11779e = xVar;
        this.f11780f = map;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list = (List) obj;
        ft4.f fVarD3 = this.f11778d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.t(this.f11779e, this.f11780f, list));
        }
        return oh5.f0.f319900a;
    }
}
