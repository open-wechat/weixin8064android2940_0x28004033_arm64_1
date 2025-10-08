package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public long f334657d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f334658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f334659f;

    /* renamed from: g, reason: collision with root package name */
    public int f334660g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(d4 d4Var, Continuation continuation) {
        super(continuation);
        this.f334659f = d4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334658e = obj;
        this.f334660g |= Integer.MIN_VALUE;
        return this.f334659f.a(0L, null, 0L, 0, 0, 0, null, null, null, this);
    }
}
