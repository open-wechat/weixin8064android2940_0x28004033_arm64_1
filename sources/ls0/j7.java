package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299718d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299719e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f299720f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l7 f299721g;

    /* renamed from: h, reason: collision with root package name */
    public int f299722h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(l7 l7Var, Continuation continuation) {
        super(continuation);
        this.f299721g = l7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299720f = obj;
        this.f299722h |= Integer.MIN_VALUE;
        return this.f299721g.r(false, false, this);
    }
}
