package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f293098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f293099e;

    /* renamed from: f, reason: collision with root package name */
    public int f293100f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f293099e = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293098d = obj;
        this.f293100f |= Integer.MIN_VALUE;
        return this.f293099e.a(0, this);
    }
}
