package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class us implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ys f431933d;

    public us(ys ysVar) {
        this.f431933d = ysVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ys.O3(this.f431933d, "liveGameInfoVisible", ((Boolean) obj).booleanValue());
        return oh5.f0.f319900a;
    }
}
