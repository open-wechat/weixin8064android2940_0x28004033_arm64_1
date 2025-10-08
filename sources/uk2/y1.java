package uk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f373894d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f373895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f373896f;

    /* renamed from: g, reason: collision with root package name */
    public int f373897g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f373896f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373895e = obj;
        this.f373897g |= Integer.MIN_VALUE;
        return this.f373896f.h(null, null, null, this);
    }
}
