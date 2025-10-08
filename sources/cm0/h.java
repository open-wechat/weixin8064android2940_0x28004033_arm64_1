package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f25065d;

    /* renamed from: e, reason: collision with root package name */
    public Object f25066e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f25067f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f25068g;

    /* renamed from: h, reason: collision with root package name */
    public int f25069h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p pVar, Continuation continuation) {
        super(continuation);
        this.f25068g = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25067f = obj;
        this.f25069h |= Integer.MIN_VALUE;
        return this.f25068g.l(null, 0, 0, this);
    }
}
