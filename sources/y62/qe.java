package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f431534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ se f431535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(m82.h hVar, Continuation continuation, se seVar) {
        super(2, continuation);
        this.f431534d = hVar;
        this.f431535e = seVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qe(this.f431534d, continuation, this.f431535e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qe qeVar = (qe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qeVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ca  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.qe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
