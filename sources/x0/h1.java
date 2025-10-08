package x0;

import j1.d5;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h1 extends vh5.k implements di5.p {

    /* renamed from: e */
    public Object f418752e;

    /* renamed from: f */
    public Object f418753f;

    /* renamed from: g */
    public Object f418754g;

    /* renamed from: h */
    public boolean f418755h;

    /* renamed from: i */
    public int f418756i;

    /* renamed from: m */
    public /* synthetic */ Object f418757m;

    /* renamed from: n */
    public final /* synthetic */ d5 f418758n;

    /* renamed from: o */
    public final /* synthetic */ d5 f418759o;

    /* renamed from: p */
    public final /* synthetic */ y1 f418760p;

    /* renamed from: q */
    public final /* synthetic */ zk5.w f418761q;

    /* renamed from: r */
    public final /* synthetic */ boolean f418762r;

    /* renamed from: s */
    public final /* synthetic */ kotlinx.coroutines.x0 f418763s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(d5 d5Var, d5 d5Var2, y1 y1Var, zk5.w wVar, boolean z16, kotlinx.coroutines.x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f418758n = d5Var;
        this.f418759o = d5Var2;
        this.f418760p = y1Var;
        this.f418761q = wVar;
        this.f418762r = z16;
        this.f418763s = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h1 h1Var = new h1(this.f418758n, this.f418759o, this.f418760p, this.f418761q, this.f418762r, this.f418763s, continuation);
        h1Var.f418757m = obj;
        return h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00d1 A[Catch: all -> 0x002a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x002a, blocks: (B:67:0x0022, B:87:0x0098, B:105:0x00c7, B:108:0x00d1), top: B:115:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.h1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
