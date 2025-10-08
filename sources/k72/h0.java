package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f286787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f286788e;

    /* renamed from: f, reason: collision with root package name */
    public int f286789f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286788e = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286787d = obj;
        this.f286789f |= Integer.MIN_VALUE;
        return this.f286788e.X3(0, null, false, this);
    }
}
