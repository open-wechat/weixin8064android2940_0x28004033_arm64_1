package pq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f329838d;

    /* renamed from: e */
    public /* synthetic */ Object f329839e;

    /* renamed from: f */
    public final /* synthetic */ q f329840f;

    /* renamed from: g */
    public int f329841g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f329840f = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f329839e = obj;
        this.f329841g |= Integer.MIN_VALUE;
        return this.f329840f.D(this);
    }
}
