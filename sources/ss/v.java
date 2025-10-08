package ss;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;

/* loaded from: classes7.dex */
public final class v extends vh5.l implements di5.l {

    /* renamed from: d */
    public Object f358530d;

    /* renamed from: e */
    public Object f358531e;

    /* renamed from: f */
    public int f358532f;

    /* renamed from: g */
    public final /* synthetic */ x f358533g;

    /* renamed from: h */
    public final /* synthetic */ qs.j f358534h;

    /* renamed from: i */
    public final /* synthetic */ f0 f358535i;

    /* renamed from: m */
    public final /* synthetic */ f0 f358536m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, qs.j jVar, f0 f0Var, f0 f0Var2, Continuation continuation) {
        super(1, continuation);
        this.f358533g = xVar;
        this.f358534h = jVar;
        this.f358535i = f0Var;
        this.f358536m = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new v(this.f358533g, this.f358534h, this.f358535i, this.f358536m, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((v) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0136  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
