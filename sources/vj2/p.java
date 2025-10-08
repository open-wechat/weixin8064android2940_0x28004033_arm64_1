package vj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public int f383436d;

    /* renamed from: e */
    public Object f383437e;

    /* renamed from: f */
    public /* synthetic */ Object f383438f;

    /* renamed from: g */
    public final /* synthetic */ u f383439g;

    /* renamed from: h */
    public int f383440h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, Continuation continuation) {
        super(continuation);
        this.f383439g = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f383438f = obj;
        this.f383440h |= Integer.MIN_VALUE;
        return this.f383439g.k(0, null, this);
    }
}
