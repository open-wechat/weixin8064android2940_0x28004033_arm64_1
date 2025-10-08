package y0;

import j1.u2;
import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes12.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f428549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f428550e;

    public f(List list, u2 u2Var) {
        this.f428549d = list;
        this.f428550e = u2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m mVar = (m) obj;
        boolean z16 = mVar instanceof d;
        List list = this.f428549d;
        if (z16) {
            list.add(mVar);
        } else if (mVar instanceof e) {
            list.remove(((e) mVar).f428548a);
        }
        this.f428550e.setValue(Boolean.valueOf(!list.isEmpty()));
        return f0.f319900a;
    }
}
