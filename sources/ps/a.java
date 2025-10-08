package ps;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f330413d;

    /* renamed from: e, reason: collision with root package name */
    public Object f330414e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f330415f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f330416g;

    /* renamed from: h, reason: collision with root package name */
    public int f330417h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f330416g = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f330415f = obj;
        this.f330417h |= Integer.MIN_VALUE;
        return this.f330416g.I3(null, this);
    }
}
