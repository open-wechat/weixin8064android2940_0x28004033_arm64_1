package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f282647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282648e;

    /* renamed from: f, reason: collision with root package name */
    public int f282649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282648e = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282647d = obj;
        this.f282649f |= Integer.MIN_VALUE;
        return this.f282648e.I(this);
    }
}
