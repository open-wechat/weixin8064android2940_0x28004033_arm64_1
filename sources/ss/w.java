package ss;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;

/* loaded from: classes7.dex */
public final class w extends vh5.l implements di5.l {

    /* renamed from: d */
    public Object f358537d;

    /* renamed from: e */
    public Object f358538e;

    /* renamed from: f */
    public int f358539f;

    /* renamed from: g */
    public final /* synthetic */ x f358540g;

    /* renamed from: h */
    public final /* synthetic */ qs.j f358541h;

    /* renamed from: i */
    public final /* synthetic */ f0 f358542i;

    /* renamed from: m */
    public final /* synthetic */ f0 f358543m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, qs.j jVar, f0 f0Var, f0 f0Var2, Continuation continuation) {
        super(1, continuation);
        this.f358540g = xVar;
        this.f358541h = jVar;
        this.f358542i = f0Var;
        this.f358543m = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new w(this.f358540g, this.f358541h, this.f358542i, this.f358543m, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((w) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
