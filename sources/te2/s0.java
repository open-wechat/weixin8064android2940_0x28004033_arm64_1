package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f364056d;

    /* renamed from: e, reason: collision with root package name */
    public Object f364057e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f364058f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f364059g;

    /* renamed from: h, reason: collision with root package name */
    public int f364060h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(x0 x0Var, Continuation continuation) {
        super(continuation);
        this.f364059g = x0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f364058f = obj;
        this.f364060h |= Integer.MIN_VALUE;
        return this.f364059g.s(this);
    }
}
