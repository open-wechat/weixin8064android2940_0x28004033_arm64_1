package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f389572d;

    /* renamed from: e */
    public Object f389573e;

    /* renamed from: f */
    public /* synthetic */ Object f389574f;

    /* renamed from: g */
    public final /* synthetic */ t f389575g;

    /* renamed from: h */
    public int f389576h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, Continuation continuation) {
        super(continuation);
        this.f389575g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389574f = obj;
        this.f389576h |= Integer.MIN_VALUE;
        return this.f389575g.a(null, this);
    }
}
