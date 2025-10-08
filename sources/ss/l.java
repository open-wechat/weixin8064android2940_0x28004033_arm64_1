package ss;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.l {

    /* renamed from: d */
    public Object f358462d;

    /* renamed from: e */
    public Object f358463e;

    /* renamed from: f */
    public int f358464f;

    /* renamed from: g */
    public final /* synthetic */ qs.j f358465g;

    /* renamed from: h */
    public final /* synthetic */ n f358466h;

    /* renamed from: i */
    public final /* synthetic */ f0 f358467i;

    /* renamed from: m */
    public final /* synthetic */ String f358468m;

    /* renamed from: n */
    public final /* synthetic */ String f358469n;

    /* renamed from: o */
    public final /* synthetic */ f0 f358470o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(qs.j jVar, n nVar, f0 f0Var, String str, String str2, f0 f0Var2, Continuation continuation) {
        super(1, continuation);
        this.f358465g = jVar;
        this.f358466h = nVar;
        this.f358467i = f0Var;
        this.f358468m = str;
        this.f358469n = str2;
        this.f358470o = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new l(this.f358465g, this.f358466h, this.f358467i, this.f358468m, this.f358469n, this.f358470o, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((l) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x010a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0239  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
