package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f204763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204764e;

    /* renamed from: f, reason: collision with root package name */
    public int f204765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(i1 i1Var, Continuation continuation) {
        super(continuation);
        this.f204764e = i1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f204763d = obj;
        this.f204765f |= Integer.MIN_VALUE;
        return i1.f4(this.f204764e, null, this);
    }
}
