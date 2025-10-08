package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278116d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278117e;

    /* renamed from: f, reason: collision with root package name */
    public Object f278118f;

    /* renamed from: g, reason: collision with root package name */
    public Object f278119g;

    /* renamed from: h, reason: collision with root package name */
    public Object f278120h;

    /* renamed from: i, reason: collision with root package name */
    public Object f278121i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f278122m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c2 f278123n;

    /* renamed from: o, reason: collision with root package name */
    public int f278124o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f278123n = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278122m = obj;
        this.f278124o |= Integer.MIN_VALUE;
        return c2.a(this.f278123n, null, null, null, null, null, this);
    }
}
