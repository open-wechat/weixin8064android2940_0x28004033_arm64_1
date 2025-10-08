package vj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f383397d;

    /* renamed from: e */
    public /* synthetic */ Object f383398e;

    /* renamed from: f */
    public final /* synthetic */ u f383399f;

    /* renamed from: g */
    public int f383400g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(u uVar, Continuation continuation) {
        super(continuation);
        this.f383399f = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f383398e = obj;
        this.f383400g |= Integer.MIN_VALUE;
        return this.f383399f.a(null, this);
    }
}
