package b35;

import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class z0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f11833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f11835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.x f11836g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f11837h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f11838i;

    public z0(HashMap map, int i16, g1 g1Var, x25.x xVar, List list, h2 h2Var) {
        this.f11833d = map;
        this.f11834e = i16;
        this.f11835f = g1Var;
        this.f11836g = xVar;
        this.f11837h = list;
        this.f11838i = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar = (fs2.u) obj;
        int i16 = this.f11834e;
        this.f11833d.put(new Integer(i16), uVar);
        List listI3 = g1.I3(this.f11835f, i16, this.f11836g.f419660d, uVar);
        List list = this.f11837h;
        list.addAll(listI3);
        Object objEmit = this.f11838i.emit(ph5.n0.Q0(list), continuation);
        return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
    }
}
