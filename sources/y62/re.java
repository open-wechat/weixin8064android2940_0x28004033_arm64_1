package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class re extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f431625d;

    /* renamed from: e */
    public int f431626e;

    /* renamed from: f */
    public final /* synthetic */ se f431627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(se seVar, Continuation continuation) {
        super(2, continuation);
        this.f431627f = seVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new re(this.f431627f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((re) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0106  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.re.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
