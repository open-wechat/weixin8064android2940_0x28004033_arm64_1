package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370439d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370440e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f370441f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f370442g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f370443h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e1 f370444i;

    /* renamed from: m, reason: collision with root package name */
    public int f370445m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f370444i = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370443h = obj;
        this.f370445m |= Integer.MIN_VALUE;
        return this.f370444i.b(null, false, false, this);
    }
}
