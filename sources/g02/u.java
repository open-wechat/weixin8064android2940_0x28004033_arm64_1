package g02;

import hu0.j1;
import kotlin.coroutines.Continuation;
import vz1.s1;

/* loaded from: classes10.dex */
public final class u implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f234682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f234683e;

    public u(y yVar, s1 s1Var) {
        this.f234682d = yVar;
        this.f234683e = s1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String field_dataId = this.f234683e.field_dataId;
        kotlin.jvm.internal.o.f(field_dataId, "field_dataId");
        Object objP3 = y.P3(this.f234682d, field_dataId, (j1) obj, continuation);
        return objP3 == uh5.a.f373049d ? objP3 : oh5.f0.f319900a;
    }
}
