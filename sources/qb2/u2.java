package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334973d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f334974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e4 f334975f;

    /* renamed from: g, reason: collision with root package name */
    public int f334976g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334975f = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334974e = obj;
        this.f334976g |= Integer.MIN_VALUE;
        return this.f334975f.i0(null, null, this);
    }
}
