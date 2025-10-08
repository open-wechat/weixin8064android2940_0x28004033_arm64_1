package x00;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f419071d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419072e;

    /* renamed from: f, reason: collision with root package name */
    public Object f419073f;

    /* renamed from: g, reason: collision with root package name */
    public Object f419074g;

    /* renamed from: h, reason: collision with root package name */
    public Object f419075h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f419076i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h f419077m;

    /* renamed from: n, reason: collision with root package name */
    public int f419078n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar, Continuation continuation) {
        super(continuation);
        this.f419077m = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419076i = obj;
        this.f419078n |= Integer.MIN_VALUE;
        return h.a(this.f419077m, null, null, this);
    }
}
