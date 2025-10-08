package am1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f4401d;

    /* renamed from: e */
    public final /* synthetic */ p1 f4402e;

    /* renamed from: f */
    public final /* synthetic */ boolean f4403f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f4402e = p1Var;
        this.f4403f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f4402e, this.f4403f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00f6 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: am1.o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
