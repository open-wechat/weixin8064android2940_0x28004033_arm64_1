package ss;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;

/* loaded from: classes7.dex */
public final class q extends vh5.l implements di5.l {
    public final /* synthetic */ i73.q A;

    /* renamed from: d */
    public Object f358495d;

    /* renamed from: e */
    public Object f358496e;

    /* renamed from: f */
    public Object f358497f;

    /* renamed from: g */
    public Object f358498g;

    /* renamed from: h */
    public Object f358499h;

    /* renamed from: i */
    public Object f358500i;

    /* renamed from: m */
    public Object f358501m;

    /* renamed from: n */
    public Object f358502n;

    /* renamed from: o */
    public Object f358503o;

    /* renamed from: p */
    public Object f358504p;

    /* renamed from: q */
    public int f358505q;

    /* renamed from: r */
    public int f358506r;

    /* renamed from: s */
    public int f358507s;

    /* renamed from: t */
    public final /* synthetic */ xn4.w f358508t;

    /* renamed from: u */
    public final /* synthetic */ qs.j f358509u;

    /* renamed from: v */
    public final /* synthetic */ r f358510v;

    /* renamed from: w */
    public final /* synthetic */ int f358511w;

    /* renamed from: x */
    public final /* synthetic */ f0 f358512x;

    /* renamed from: y */
    public final /* synthetic */ f0 f358513y;

    /* renamed from: z */
    public final /* synthetic */ f0 f358514z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(xn4.w wVar, qs.j jVar, r rVar, int i16, f0 f0Var, f0 f0Var2, f0 f0Var3, i73.q qVar, Continuation continuation) {
        super(1, continuation);
        this.f358508t = wVar;
        this.f358509u = jVar;
        this.f358510v = rVar;
        this.f358511w = i16;
        this.f358512x = f0Var;
        this.f358513y = f0Var2;
        this.f358514z = f0Var3;
        this.A = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new q(this.f358508t, this.f358509u, this.f358510v, this.f358511w, this.f358512x, this.f358513y, this.f358514z, this.A, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((q) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0218, code lost:
    
        r16 = r2;
        r3 = r16;
        r12 = r12;
        r2 = r8;
        r7 = r19;
        r6 = r18;
        r4 = r28;
        r25 = r5;
        r5 = r1;
        r1 = r20;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0338 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01e6 -> B:95:0x0322). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0287 -> B:89:0x0290). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x030b -> B:82:0x0218). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
