package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j3 implements k {

    /* renamed from: d, reason: collision with root package name */
    public final Throwable f292949d;

    public j3(Throwable th6) {
        this.f292949d = th6;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Throwable {
        throw this.f292949d;
    }
}
