package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278329d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278330e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f278331f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f278332g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c2 f278333h;

    /* renamed from: i, reason: collision with root package name */
    public int f278334i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f278333h = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278332g = obj;
        this.f278334i |= Integer.MIN_VALUE;
        return this.f278333h.c(null, false, this);
    }
}
