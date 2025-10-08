package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f204937d;

    /* renamed from: e, reason: collision with root package name */
    public Object f204938e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f204939f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f204940g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q6 f204941h;

    /* renamed from: i, reason: collision with root package name */
    public int f204942i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(q6 q6Var, Continuation continuation) {
        super(continuation);
        this.f204941h = q6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f204940g = obj;
        this.f204942i |= Integer.MIN_VALUE;
        return q6.h4(this.f204941h, null, false, this);
    }
}
