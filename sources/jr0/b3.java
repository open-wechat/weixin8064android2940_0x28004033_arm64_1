package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282460d;

    /* renamed from: e, reason: collision with root package name */
    public int f282461e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282462f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282463g;

    /* renamed from: h, reason: collision with root package name */
    public int f282464h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282463g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282462f = obj;
        this.f282464h |= Integer.MIN_VALUE;
        return z7.h(this.f282463g, this);
    }
}
