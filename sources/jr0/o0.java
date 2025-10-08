package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282771d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282772e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282774g;

    /* renamed from: h, reason: collision with root package name */
    public int f282775h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282774g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282773f = obj;
        this.f282775h |= Integer.MIN_VALUE;
        return this.f282774g.t(this);
    }
}
