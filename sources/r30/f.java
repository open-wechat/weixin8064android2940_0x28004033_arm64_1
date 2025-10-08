package r30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f341750d;

    /* renamed from: e, reason: collision with root package name */
    public Object f341751e;

    /* renamed from: f, reason: collision with root package name */
    public Object f341752f;

    /* renamed from: g, reason: collision with root package name */
    public Object f341753g;

    /* renamed from: h, reason: collision with root package name */
    public Object f341754h;

    /* renamed from: i, reason: collision with root package name */
    public Object f341755i;

    /* renamed from: m, reason: collision with root package name */
    public Object f341756m;

    /* renamed from: n, reason: collision with root package name */
    public Object f341757n;

    /* renamed from: o, reason: collision with root package name */
    public Object f341758o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f341759p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g f341760q;

    /* renamed from: r, reason: collision with root package name */
    public int f341761r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f341760q = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f341759p = obj;
        this.f341761r |= Integer.MIN_VALUE;
        return this.f341760q.i(null, null, this);
    }
}
