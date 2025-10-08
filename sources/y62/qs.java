package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qs implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ys f431573d;

    public qs(ys ysVar) {
        this.f431573d = ysVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ys.O3(this.f431573d, "liveGameDynamicPlayerVisible", ((Boolean) obj).booleanValue());
        return oh5.f0.f319900a;
    }
}
