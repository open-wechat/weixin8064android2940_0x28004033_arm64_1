package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e1 extends vh5.d {

    /* renamed from: d */
    public Object f319655d;

    /* renamed from: e */
    public Object f319656e;

    /* renamed from: f */
    public Object f319657f;

    /* renamed from: g */
    public Object f319658g;

    /* renamed from: h */
    public Object f319659h;

    /* renamed from: i */
    public Object f319660i;

    /* renamed from: m */
    public Object f319661m;

    /* renamed from: n */
    public Object f319662n;

    /* renamed from: o */
    public Object f319663o;

    /* renamed from: p */
    public int f319664p;

    /* renamed from: q */
    public /* synthetic */ Object f319665q;

    /* renamed from: r */
    public final /* synthetic */ h1 f319666r;

    /* renamed from: s */
    public int f319667s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, Continuation continuation) {
        super(continuation);
        this.f319666r = h1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319665q = obj;
        this.f319667s |= Integer.MIN_VALUE;
        return this.f319666r.M3(null, this);
    }
}
