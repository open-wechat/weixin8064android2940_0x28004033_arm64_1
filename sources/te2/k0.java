package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f363962d;

    /* renamed from: e, reason: collision with root package name */
    public Object f363963e;

    /* renamed from: f, reason: collision with root package name */
    public Object f363964f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f363965g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l0 f363966h;

    /* renamed from: i, reason: collision with root package name */
    public int f363967i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, Continuation continuation) {
        super(continuation);
        this.f363966h = l0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363965g = obj;
        this.f363967i |= Integer.MIN_VALUE;
        return this.f363966h.e(null, null, this);
    }
}
