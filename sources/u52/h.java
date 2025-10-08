package u52;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f370102d;

    /* renamed from: e */
    public Object f370103e;

    /* renamed from: f */
    public Object f370104f;

    /* renamed from: g */
    public /* synthetic */ Object f370105g;

    /* renamed from: h */
    public final /* synthetic */ o f370106h;

    /* renamed from: i */
    public int f370107i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, Continuation continuation) {
        super(continuation);
        this.f370106h = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370105g = obj;
        this.f370107i |= Integer.MIN_VALUE;
        return o.a(this.f370106h, this);
    }
}
