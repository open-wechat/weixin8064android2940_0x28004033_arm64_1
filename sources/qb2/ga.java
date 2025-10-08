package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ga extends vh5.d {

    /* renamed from: d */
    public Object f334392d;

    /* renamed from: e */
    public int f334393e;

    /* renamed from: f */
    public /* synthetic */ Object f334394f;

    /* renamed from: g */
    public final /* synthetic */ ha f334395g;

    /* renamed from: h */
    public int f334396h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(ha haVar, Continuation continuation) {
        super(continuation);
        this.f334395g = haVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334394f = obj;
        this.f334396h |= Integer.MIN_VALUE;
        return ha.a(this.f334395g, null, this);
    }
}
