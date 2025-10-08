package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f353338d;

    /* renamed from: e, reason: collision with root package name */
    public Object f353339e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f353340f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x4 f353341g;

    /* renamed from: h, reason: collision with root package name */
    public int f353342h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(x4 x4Var, Continuation continuation) {
        super(continuation);
        this.f353341g = x4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353340f = obj;
        this.f353342h |= Integer.MIN_VALUE;
        return x4.N3(this.f353341g, null, 0L, this);
    }
}
