package uk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f373648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i3 f373649e;

    /* renamed from: f, reason: collision with root package name */
    public int f373650f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(i3 i3Var, Continuation continuation) {
        super(continuation);
        this.f373649e = i3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373648d = obj;
        this.f373650f |= Integer.MIN_VALUE;
        return this.f373649e.v(0L, 0L, 0, null, this);
    }
}
