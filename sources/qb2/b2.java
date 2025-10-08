package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334178d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f334179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e4 f334180f;

    /* renamed from: g, reason: collision with root package name */
    public int f334181g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334180f = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334179e = obj;
        this.f334181g |= Integer.MIN_VALUE;
        return this.f334180f.M(null, null, null, null, this);
    }
}
