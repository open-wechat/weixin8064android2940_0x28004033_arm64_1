package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f286805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f286806e;

    /* renamed from: f, reason: collision with root package name */
    public int f286807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286806e = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286805d = obj;
        this.f286807f |= Integer.MIN_VALUE;
        return this.f286806e.b4(null, null, null, this);
    }
}
