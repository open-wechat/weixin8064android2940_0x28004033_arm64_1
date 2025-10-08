package vj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public int f383412d;

    /* renamed from: e */
    public Object f383413e;

    /* renamed from: f */
    public /* synthetic */ Object f383414f;

    /* renamed from: g */
    public final /* synthetic */ u f383415g;

    /* renamed from: h */
    public int f383416h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(u uVar, Continuation continuation) {
        super(continuation);
        this.f383415g = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f383414f = obj;
        this.f383416h |= Integer.MIN_VALUE;
        return this.f383415g.g(0, 0, null, this);
    }
}
