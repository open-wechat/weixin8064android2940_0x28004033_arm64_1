package g02;

import hu0.j1;
import kotlin.coroutines.Continuation;
import vz1.s1;

/* loaded from: classes10.dex */
public final class n implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f234639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f234640e;

    public n(p pVar, s1 s1Var) {
        this.f234639d = pVar;
        this.f234640e = s1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Throwable {
        String field_dataId = this.f234640e.field_dataId;
        kotlin.jvm.internal.o.f(field_dataId, "field_dataId");
        Object objP3 = p.P3(this.f234639d, field_dataId, (j1) obj, continuation);
        return objP3 == uh5.a.f373049d ? objP3 : oh5.f0.f319900a;
    }
}
