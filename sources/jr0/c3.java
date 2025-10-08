package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282487d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282488e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282489f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282490g;

    /* renamed from: h, reason: collision with root package name */
    public int f282491h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282490g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282489f = obj;
        this.f282491h |= Integer.MIN_VALUE;
        return this.f282490g.U(null, this);
    }
}
