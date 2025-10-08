package r6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f342685d;

    /* renamed from: e, reason: collision with root package name */
    public Object f342686e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f342687f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f342688g;

    /* renamed from: h, reason: collision with root package name */
    public int f342689h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f342688g = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f342687f = obj;
        this.f342689h |= Integer.MIN_VALUE;
        return this.f342688g.b(null, this);
    }
}
