package ct4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f205968d;

    /* renamed from: e, reason: collision with root package name */
    public Object f205969e;

    /* renamed from: f, reason: collision with root package name */
    public Object f205970f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f205971g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f205972h;

    /* renamed from: i, reason: collision with root package name */
    public int f205973i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Continuation continuation) {
        super(continuation);
        this.f205972h = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f205971g = obj;
        this.f205973i |= Integer.MIN_VALUE;
        return this.f205972h.a(null, null, null, 0L, this);
    }
}
