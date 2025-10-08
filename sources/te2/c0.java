package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f363879d;

    /* renamed from: e, reason: collision with root package name */
    public Object f363880e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f363881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l0 f363882g;

    /* renamed from: h, reason: collision with root package name */
    public int f363883h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(l0 l0Var, Continuation continuation) {
        super(continuation);
        this.f363882g = l0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363881f = obj;
        this.f363883h |= Integer.MIN_VALUE;
        return l0.b(this.f363882g, null, this);
    }
}
