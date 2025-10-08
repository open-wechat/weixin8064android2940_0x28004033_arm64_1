package hd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f260652d;

    /* renamed from: e, reason: collision with root package name */
    public Object f260653e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f260654f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f260655g;

    /* renamed from: h, reason: collision with root package name */
    public int f260656h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, Continuation continuation) {
        super(continuation);
        this.f260655g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260654f = obj;
        this.f260656h |= Integer.MIN_VALUE;
        return this.f260655g.a(null, this);
    }
}
