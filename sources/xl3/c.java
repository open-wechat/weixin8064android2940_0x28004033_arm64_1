package xl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f424700d;

    /* renamed from: e, reason: collision with root package name */
    public Object f424701e;

    /* renamed from: f, reason: collision with root package name */
    public Object f424702f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f424703g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f424704h;

    /* renamed from: i, reason: collision with root package name */
    public int f424705i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f424704h = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424703g = obj;
        this.f424705i |= Integer.MIN_VALUE;
        return this.f424704h.b(null, this);
    }
}
