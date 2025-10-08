package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z3 extends vh5.k implements di5.p {

    /* renamed from: e */
    public Object f419059e;

    /* renamed from: f */
    public Object f419060f;

    /* renamed from: g */
    public Object f419061g;

    /* renamed from: h */
    public long f419062h;

    /* renamed from: i */
    public int f419063i;

    /* renamed from: m */
    public /* synthetic */ Object f419064m;

    /* renamed from: n */
    public final /* synthetic */ h2 f419065n;

    /* renamed from: o */
    public final /* synthetic */ di5.q f419066o;

    /* renamed from: p */
    public final /* synthetic */ kotlinx.coroutines.x0 f419067p;

    /* renamed from: q */
    public final /* synthetic */ di5.l f419068q;

    /* renamed from: r */
    public final /* synthetic */ di5.l f419069r;

    /* renamed from: s */
    public final /* synthetic */ di5.l f419070s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(h2 h2Var, di5.q qVar, kotlinx.coroutines.x0 x0Var, di5.l lVar, di5.l lVar2, di5.l lVar3, Continuation continuation) {
        super(2, continuation);
        this.f419065n = h2Var;
        this.f419066o = qVar;
        this.f419067p = x0Var;
        this.f419068q = lVar;
        this.f419069r = lVar2;
        this.f419070s = lVar3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z3 z3Var = new z3(this.f419065n, this.f419066o, this.f419067p, this.f419068q, this.f419069r, this.f419070s, continuation);
        z3Var.f419064m = obj;
        return z3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z3) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00fc A[Catch: o -> 0x0111, TryCatch #2 {o -> 0x0111, blocks: (B:118:0x00f6, B:120:0x00fc, B:121:0x0104), top: B:168:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0104 A[Catch: o -> 0x0111, TRY_LEAVE, TryCatch #2 {o -> 0x0111, blocks: (B:118:0x00f6, B:120:0x00fc, B:121:0x0104), top: B:168:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0139 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0219 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.z3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
