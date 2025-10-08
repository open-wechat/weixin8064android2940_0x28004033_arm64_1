package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f353204d;

    /* renamed from: e, reason: collision with root package name */
    public Object f353205e;

    /* renamed from: f, reason: collision with root package name */
    public Object f353206f;

    /* renamed from: g, reason: collision with root package name */
    public Object f353207g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f353208h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r1 f353209i;

    /* renamed from: m, reason: collision with root package name */
    public int f353210m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(r1 r1Var, Continuation continuation) {
        super(continuation);
        this.f353209i = r1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353208h = obj;
        this.f353210m |= Integer.MIN_VALUE;
        return r1.M3(this.f353209i, null, null, null, this);
    }
}
