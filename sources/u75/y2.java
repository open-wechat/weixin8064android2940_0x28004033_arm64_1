package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class y2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f371266d;

    /* renamed from: e */
    public final /* synthetic */ c4 f371267e;

    /* renamed from: f */
    public final /* synthetic */ y75.a f371268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(c4 c4Var, y75.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f371267e = c4Var;
        this.f371268f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y2(this.f371267e, this.f371268f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.y2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
