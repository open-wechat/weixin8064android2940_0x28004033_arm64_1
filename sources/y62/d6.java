package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f430439d;

    /* renamed from: e */
    public int f430440e;

    /* renamed from: f */
    public final /* synthetic */ j7 f430441f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(j7 j7Var, Continuation continuation) {
        super(2, continuation);
        this.f430441f = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d6(this.f430441f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x014c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.d6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
