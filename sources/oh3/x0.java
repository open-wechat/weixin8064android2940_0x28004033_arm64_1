package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x0 extends vh5.d {

    /* renamed from: d */
    public Object f319867d;

    /* renamed from: e */
    public Object f319868e;

    /* renamed from: f */
    public Object f319869f;

    /* renamed from: g */
    public Object f319870g;

    /* renamed from: h */
    public Object f319871h;

    /* renamed from: i */
    public Object f319872i;

    /* renamed from: m */
    public Object f319873m;

    /* renamed from: n */
    public Object f319874n;

    /* renamed from: o */
    public Object f319875o;

    /* renamed from: p */
    public Object f319876p;

    /* renamed from: q */
    public Object f319877q;

    /* renamed from: r */
    public long f319878r;

    /* renamed from: s */
    public /* synthetic */ Object f319879s;

    /* renamed from: t */
    public final /* synthetic */ y0 f319880t;

    /* renamed from: u */
    public int f319881u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f319880t = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319879s = obj;
        this.f319881u |= Integer.MIN_VALUE;
        return this.f319880t.Q3(null, this);
    }
}
