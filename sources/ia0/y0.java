package ia0;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f268689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f268690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f268691f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f268690e = z0Var;
        this.f268691f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f268690e, this.f268691f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0282  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ia0.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
