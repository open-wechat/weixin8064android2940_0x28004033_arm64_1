package al5;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f4171d;

    /* renamed from: e */
    public Object f4172e;

    /* renamed from: f */
    public int f4173f;

    /* renamed from: g */
    public int f4174g;

    /* renamed from: h */
    public int f4175h;

    /* renamed from: i */
    public /* synthetic */ Object f4176i;

    /* renamed from: m */
    public final /* synthetic */ kotlinx.coroutines.flow.j[] f4177m;

    /* renamed from: n */
    public final /* synthetic */ di5.a f4178n;

    /* renamed from: o */
    public final /* synthetic */ di5.q f4179o;

    /* renamed from: p */
    public final /* synthetic */ kotlinx.coroutines.flow.k f4180p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(kotlinx.coroutines.flow.j[] jVarArr, di5.a aVar, di5.q qVar, kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f4177m = jVarArr;
        this.f4178n = aVar;
        this.f4179o = qVar;
        this.f4180p = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a0 a0Var = new a0(this.f4177m, this.f4178n, this.f4179o, this.f4180p, continuation);
        a0Var.f4176i = obj;
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x00c9, code lost:
    
        r15 = r7;
        r23 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ea A[LOOP:0: B:76:0x00ea->B:98:?, LOOP_START, PHI: r4 r8
  0x00ea: PHI (r4v7 int) = (r4v6 int), (r4v8 int) binds: [B:74:0x00e7, B:98:?] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r8v8 ph5.u0) = (r8v7 ph5.u0), (r8v19 ph5.u0) binds: [B:74:0x00e7, B:98:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0157  */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0150 -> B:93:0x0153). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: al5.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
