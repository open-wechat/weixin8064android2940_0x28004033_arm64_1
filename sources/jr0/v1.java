package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282963d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282964e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282965f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282966g;

    /* renamed from: h, reason: collision with root package name */
    public int f282967h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282966g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282965f = obj;
        this.f282967h |= Integer.MIN_VALUE;
        return this.f282966g.B(null, null, this);
    }
}
