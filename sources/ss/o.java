package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public Object f358482d;

    /* renamed from: e */
    public Object f358483e;

    /* renamed from: f */
    public /* synthetic */ Object f358484f;

    /* renamed from: g */
    public final /* synthetic */ r f358485g;

    /* renamed from: h */
    public int f358486h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, Continuation continuation) {
        super(continuation);
        this.f358485g = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358484f = obj;
        this.f358486h |= Integer.MIN_VALUE;
        return this.f358485g.a(null, this);
    }
}
