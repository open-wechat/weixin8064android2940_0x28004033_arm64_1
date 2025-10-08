package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f25060d;

    /* renamed from: e */
    public Object f25061e;

    /* renamed from: f */
    public /* synthetic */ Object f25062f;

    /* renamed from: g */
    public final /* synthetic */ p f25063g;

    /* renamed from: h */
    public int f25064h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar, Continuation continuation) {
        super(continuation);
        this.f25063g = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25062f = obj;
        this.f25064h |= Integer.MIN_VALUE;
        return this.f25063g.k(null, this);
    }
}
