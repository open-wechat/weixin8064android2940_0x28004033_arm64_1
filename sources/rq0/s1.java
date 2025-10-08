package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348324d;

    /* renamed from: e */
    public final /* synthetic */ c5 f348325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348325e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f348325e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00a1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.s1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
