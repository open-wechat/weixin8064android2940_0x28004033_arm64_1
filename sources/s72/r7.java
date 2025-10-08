package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f353294d;

    /* renamed from: e, reason: collision with root package name */
    public Object f353295e;

    /* renamed from: f, reason: collision with root package name */
    public Object f353296f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f353297g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z7 f353298h;

    /* renamed from: i, reason: collision with root package name */
    public int f353299i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f353298h = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353297g = obj;
        this.f353299i |= Integer.MIN_VALUE;
        return z7.P3(this.f353298h, 0, null, this);
    }
}
