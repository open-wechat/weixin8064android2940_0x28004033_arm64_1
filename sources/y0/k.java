package y0;

import j1.u2;
import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes12.dex */
public final class k implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f428555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f428556e;

    public k(List list, u2 u2Var) {
        this.f428555d = list;
        this.f428556e = u2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m mVar = (m) obj;
        boolean z16 = mVar instanceof i;
        List list = this.f428555d;
        if (z16) {
            list.add(mVar);
        } else if (mVar instanceof j) {
            list.remove(((j) mVar).f428554a);
        }
        this.f428556e.setValue(Boolean.valueOf(!list.isEmpty()));
        return f0.f319900a;
    }
}
