package ss;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;

/* loaded from: classes7.dex */
public final class m extends vh5.l implements di5.l {

    /* renamed from: d */
    public Object f358471d;

    /* renamed from: e */
    public Object f358472e;

    /* renamed from: f */
    public Object f358473f;

    /* renamed from: g */
    public Object f358474g;

    /* renamed from: h */
    public int f358475h;

    /* renamed from: i */
    public final /* synthetic */ n f358476i;

    /* renamed from: m */
    public final /* synthetic */ qs.j f358477m;

    /* renamed from: n */
    public final /* synthetic */ f0 f358478n;

    /* renamed from: o */
    public final /* synthetic */ String f358479o;

    /* renamed from: p */
    public final /* synthetic */ String f358480p;

    /* renamed from: q */
    public final /* synthetic */ f0 f358481q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, qs.j jVar, f0 f0Var, String str, String str2, f0 f0Var2, Continuation continuation) {
        super(1, continuation);
        this.f358476i = nVar;
        this.f358477m = jVar;
        this.f358478n = f0Var;
        this.f358479o = str;
        this.f358480p = str2;
        this.f358481q = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new m(this.f358476i, this.f358477m, this.f358478n, this.f358479o, this.f358480p, this.f358481q, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((m) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x028a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
