package j52;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f277193d;

    /* renamed from: e, reason: collision with root package name */
    public Object f277194e;

    /* renamed from: f, reason: collision with root package name */
    public Object f277195f;

    /* renamed from: g, reason: collision with root package name */
    public Object f277196g;

    /* renamed from: h, reason: collision with root package name */
    public Object f277197h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f277198i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ v1 f277199m;

    /* renamed from: n, reason: collision with root package name */
    public int f277200n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v1 v1Var, Continuation continuation) {
        super(continuation);
        this.f277199m = v1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f277198i = obj;
        this.f277200n |= Integer.MIN_VALUE;
        return v1.C3(this.f277199m, this);
    }
}
