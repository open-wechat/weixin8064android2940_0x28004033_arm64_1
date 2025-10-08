package uk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f373877d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f373878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f373879f;

    /* renamed from: g, reason: collision with root package name */
    public int f373880g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f373879f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373878e = obj;
        this.f373880g |= Integer.MIN_VALUE;
        return this.f373879f.f(null, null, null, null, false, this);
    }
}
