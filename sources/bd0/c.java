package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14220d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14221e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14222f;

    /* renamed from: g, reason: collision with root package name */
    public Object f14223g;

    /* renamed from: h, reason: collision with root package name */
    public Object f14224h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f14225i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f14226m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ q f14227n;

    /* renamed from: o, reason: collision with root package name */
    public int f14228o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q qVar, Continuation continuation) {
        super(continuation);
        this.f14227n = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14226m = obj;
        this.f14228o |= Integer.MIN_VALUE;
        return this.f14227n.c(null, null, null, false, null, this);
    }
}
