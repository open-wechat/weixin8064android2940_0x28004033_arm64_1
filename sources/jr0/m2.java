package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f282707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282708e;

    /* renamed from: f, reason: collision with root package name */
    public int f282709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282708e = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282707d = obj;
        this.f282709f |= Integer.MIN_VALUE;
        return this.f282708e.J(this);
    }
}
