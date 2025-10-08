package js;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class y extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public Object f283389d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283390e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283391f;

    /* renamed from: g, reason: collision with root package name */
    public Object f283392g;

    /* renamed from: h, reason: collision with root package name */
    public Object f283393h;

    /* renamed from: i, reason: collision with root package name */
    public long f283394i;

    /* renamed from: m, reason: collision with root package name */
    public int f283395m;

    /* renamed from: n, reason: collision with root package name */
    public int f283396n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a0 f283397o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i73.q f283398p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var, i73.q qVar, Continuation continuation) {
        super(1, continuation);
        this.f283397o = a0Var;
        this.f283398p = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new y(this.f283397o, this.f283398p, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((y) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0345 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0213  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 1485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
