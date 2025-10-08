package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299538d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f299539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g5 f299540f;

    /* renamed from: g, reason: collision with root package name */
    public int f299541g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299540f = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299539e = obj;
        this.f299541g |= Integer.MIN_VALUE;
        return this.f299540f.i(this);
    }
}
