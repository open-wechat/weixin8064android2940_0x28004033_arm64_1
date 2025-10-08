package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f293027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f293028e;

    /* renamed from: f, reason: collision with root package name */
    public int f293029f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var, Continuation continuation) {
        super(continuation);
        this.f293028e = s0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293027d = obj;
        this.f293029f |= Integer.MIN_VALUE;
        return this.f293028e.emit(null, this);
    }
}
