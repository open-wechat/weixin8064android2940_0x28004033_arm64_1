package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282776d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282777e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282778f;

    /* renamed from: g, reason: collision with root package name */
    public Object f282779g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f282780h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z7 f282781i;

    /* renamed from: m, reason: collision with root package name */
    public int f282782m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282781i = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282780h = obj;
        this.f282782m |= Integer.MIN_VALUE;
        return z7.c(this.f282781i, this);
    }
}
