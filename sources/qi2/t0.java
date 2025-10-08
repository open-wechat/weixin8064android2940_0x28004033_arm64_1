package qi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f337432d;

    /* renamed from: e, reason: collision with root package name */
    public Object f337433e;

    /* renamed from: f, reason: collision with root package name */
    public Object f337434f;

    /* renamed from: g, reason: collision with root package name */
    public int f337435g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f337436h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u0 f337437i;

    /* renamed from: m, reason: collision with root package name */
    public int f337438m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var, Continuation continuation) {
        super(continuation);
        this.f337437i = u0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f337436h = obj;
        this.f337438m |= Integer.MIN_VALUE;
        return this.f337437i.E3(null, 0, 0L, null, null, null, this);
    }
}
