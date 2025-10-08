package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class id implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f430904d;

    public id(xd xdVar) {
        this.f430904d = xdVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            this.f430904d.U3("increasedPrivilegeDanmaku");
        }
        return oh5.f0.f319900a;
    }
}
