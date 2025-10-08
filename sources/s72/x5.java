package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f353474d;

    /* renamed from: e, reason: collision with root package name */
    public Object f353475e;

    /* renamed from: f, reason: collision with root package name */
    public Object f353476f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f353477g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e6 f353478h;

    /* renamed from: i, reason: collision with root package name */
    public int f353479i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(e6 e6Var, Continuation continuation) {
        super(continuation);
        this.f353478h = e6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353477g = obj;
        this.f353479i |= Integer.MIN_VALUE;
        return e6.P3(this.f353478h, null, this);
    }
}
