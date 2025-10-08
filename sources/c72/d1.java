package c72;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d1 extends vh5.d {

    /* renamed from: d */
    public Object f20030d;

    /* renamed from: e */
    public Object f20031e;

    /* renamed from: f */
    public Object f20032f;

    /* renamed from: g */
    public Object f20033g;

    /* renamed from: h */
    public Object f20034h;

    /* renamed from: i */
    public Object f20035i;

    /* renamed from: m */
    public Object f20036m;

    /* renamed from: n */
    public int f20037n;

    /* renamed from: o */
    public /* synthetic */ Object f20038o;

    /* renamed from: p */
    public final /* synthetic */ e1 f20039p;

    /* renamed from: q */
    public int f20040q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f20039p = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f20038o = obj;
        this.f20040q |= Integer.MIN_VALUE;
        return e1.a(this.f20039p, null, this);
    }
}
