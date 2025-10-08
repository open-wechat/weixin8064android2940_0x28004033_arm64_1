package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205041g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(i1 i1Var, pq0.r rVar, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f205039e = i1Var;
        this.f205040f = rVar;
        this.f205041g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f205039e, this.f205040f, this.f205041g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0117  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
