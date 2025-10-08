package j1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f275824d;

    public v4(e3 e3Var) {
        this.f275824d = e3Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public final Object emit(Object obj, Continuation continuation) {
        ((f3) this.f275824d).setValue(obj);
        return oh5.f0.f319900a;
    }
}
