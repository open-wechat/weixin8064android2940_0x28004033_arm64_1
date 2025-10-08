package g02;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d0 extends vh5.d {

    /* renamed from: d */
    public Object f234568d;

    /* renamed from: e */
    public Object f234569e;

    /* renamed from: f */
    public Object f234570f;

    /* renamed from: g */
    public Object f234571g;

    /* renamed from: h */
    public Object f234572h;

    /* renamed from: i */
    public Object f234573i;

    /* renamed from: m */
    public Object f234574m;

    /* renamed from: n */
    public Object f234575n;

    /* renamed from: o */
    public Object f234576o;

    /* renamed from: p */
    public Object f234577p;

    /* renamed from: q */
    public Object f234578q;

    /* renamed from: r */
    public Object f234579r;

    /* renamed from: s */
    public Object f234580s;

    /* renamed from: t */
    public Object f234581t;

    /* renamed from: u */
    public Object f234582u;

    /* renamed from: v */
    public int f234583v;

    /* renamed from: w */
    public /* synthetic */ Object f234584w;

    /* renamed from: x */
    public final /* synthetic */ f0 f234585x;

    /* renamed from: y */
    public int f234586y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f234585x = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234584w = obj;
        this.f234586y |= Integer.MIN_VALUE;
        return this.f234585x.K3(null, this);
    }
}
