package w64;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f389436d;

    /* renamed from: e, reason: collision with root package name */
    public Object f389437e;

    /* renamed from: f, reason: collision with root package name */
    public Object f389438f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f389439g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f389440h;

    /* renamed from: i, reason: collision with root package name */
    public int f389441i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Continuation continuation) {
        super(continuation);
        this.f389440h = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389439g = obj;
        this.f389441i |= Integer.MIN_VALUE;
        return this.f389440h.g(false, null, false, this);
    }
}
