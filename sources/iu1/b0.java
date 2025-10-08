package iu1;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f272458d;

    public b0(di5.a aVar) {
        this.f272458d = aVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f272458d.invoke();
        return oh5.f0.f319900a;
    }
}
