package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d2 extends vh5.d {

    /* renamed from: d */
    public Object f427334d;

    /* renamed from: e */
    public Object f427335e;

    /* renamed from: f */
    public int f427336f;

    /* renamed from: g */
    public int f427337g;

    /* renamed from: h */
    public int f427338h;

    /* renamed from: i */
    public int f427339i;

    /* renamed from: m */
    public /* synthetic */ Object f427340m;

    /* renamed from: n */
    public final /* synthetic */ e2 f427341n;

    /* renamed from: o */
    public int f427342o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(e2 e2Var, Continuation continuation) {
        super(continuation);
        this.f427341n = e2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427340m = obj;
        this.f427342o |= Integer.MIN_VALUE;
        return this.f427341n.a(null, this);
    }
}
