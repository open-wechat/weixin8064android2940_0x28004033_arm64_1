package f74;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class v6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f227064d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f227065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f227066f;

    /* renamed from: g, reason: collision with root package name */
    public int f227067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(u7 u7Var, Continuation continuation) {
        super(continuation);
        this.f227066f = u7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f227065e = obj;
        this.f227067g |= Integer.MIN_VALUE;
        return this.f227066f.r(this);
    }
}
