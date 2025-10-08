package is0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f272287d;

    /* renamed from: e */
    public int f272288e;

    /* renamed from: f */
    public /* synthetic */ Object f272289f;

    /* renamed from: g */
    public final /* synthetic */ g f272290g;

    /* renamed from: h */
    public int f272291h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f272290g = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272289f = obj;
        this.f272291h |= Integer.MIN_VALUE;
        return this.f272290g.b(null, this);
    }
}
