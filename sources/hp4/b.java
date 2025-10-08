package hp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f264306d;

    /* renamed from: e, reason: collision with root package name */
    public Object f264307e;

    /* renamed from: f, reason: collision with root package name */
    public Object f264308f;

    /* renamed from: g, reason: collision with root package name */
    public Object f264309g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f264310h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f264311i;

    /* renamed from: m, reason: collision with root package name */
    public int f264312m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f264311i = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f264310h = obj;
        this.f264312m |= Integer.MIN_VALUE;
        return this.f264311i.i(null, null, this);
    }
}
