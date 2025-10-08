package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k1 implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f292950d;

    public k1(kotlin.jvm.internal.h0 h0Var) {
        this.f292950d = h0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f292950d.f292782d = obj;
        throw new al5.a(this);
    }
}
