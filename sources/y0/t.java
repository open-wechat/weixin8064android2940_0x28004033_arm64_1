package y0;

import j1.u2;
import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes12.dex */
public final class t implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f428564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f428565e;

    public t(List list, u2 u2Var) {
        this.f428564d = list;
        this.f428565e = u2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m mVar = (m) obj;
        boolean z16 = mVar instanceof r;
        List list = this.f428564d;
        if (z16) {
            list.add(mVar);
        } else if (mVar instanceof s) {
            list.remove(((s) mVar).f428563a);
        } else if (mVar instanceof q) {
            list.remove(((q) mVar).f428561a);
        }
        this.f428565e.setValue(Boolean.valueOf(!list.isEmpty()));
        return f0.f319900a;
    }
}
