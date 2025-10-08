package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f426629d;

    /* renamed from: e */
    public Object f426630e;

    /* renamed from: f */
    public /* synthetic */ Object f426631f;

    /* renamed from: g */
    public final /* synthetic */ s f426632g;

    /* renamed from: h */
    public int f426633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, Continuation continuation) {
        super(continuation);
        this.f426632g = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426631f = obj;
        this.f426633h |= Integer.MIN_VALUE;
        return this.f426632g.b(null, this);
    }
}
