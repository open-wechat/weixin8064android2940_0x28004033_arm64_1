package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f204902d;

    /* renamed from: e, reason: collision with root package name */
    public Object f204903e;

    /* renamed from: f, reason: collision with root package name */
    public Object f204904f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f204905g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q6 f204906h;

    /* renamed from: i, reason: collision with root package name */
    public int f204907i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(q6 q6Var, Continuation continuation) {
        super(continuation);
        this.f204906h = q6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f204905g = obj;
        this.f204907i |= Integer.MIN_VALUE;
        return q6.g4(this.f204906h, null, this);
    }
}
