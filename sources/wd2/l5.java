package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f390952d;

    /* renamed from: e */
    public int f390953e;

    /* renamed from: f */
    public /* synthetic */ Object f390954f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.e1 f390955g;

    /* renamed from: h */
    public final /* synthetic */ t5 f390956h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(kotlinx.coroutines.e1 e1Var, t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f390955g = e1Var;
        this.f390956h = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l5 l5Var = new l5(this.f390955g, this.f390956h, continuation);
        l5Var.f390954f = obj;
        return l5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0079  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.l5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
