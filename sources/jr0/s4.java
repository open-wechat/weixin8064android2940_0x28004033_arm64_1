package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282897d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282898e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282899f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282900g;

    /* renamed from: h, reason: collision with root package name */
    public int f282901h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282900g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282899f = obj;
        this.f282901h |= Integer.MIN_VALUE;
        return z7.j(this.f282900g, null, null, this);
    }
}
