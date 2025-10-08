package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ah extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f430234d;

    /* renamed from: e */
    public final /* synthetic */ th f430235e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(m82.h hVar, Continuation continuation, th thVar) {
        super(2, continuation);
        this.f430234d = hVar;
        this.f430235e = thVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ah(this.f430234d, continuation, this.f430235e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ah ahVar = (ah) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ahVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0087  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ah.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
