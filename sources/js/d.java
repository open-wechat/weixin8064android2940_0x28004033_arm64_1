package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283290d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f283291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f283292f;

    /* renamed from: g, reason: collision with root package name */
    public int f283293g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283292f = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283291e = obj;
        this.f283293g |= Integer.MIN_VALUE;
        return this.f283292f.z(null, this);
    }
}
