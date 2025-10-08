package js;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class t extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public Object f283365d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283366e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283367f;

    /* renamed from: g, reason: collision with root package name */
    public int f283368g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f283369h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c0 f283370i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, c0 c0Var, Continuation continuation) {
        super(1, continuation);
        this.f283369h = a0Var;
        this.f283370i = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new t(this.f283369h, this.f283370i, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((t) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x077e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
