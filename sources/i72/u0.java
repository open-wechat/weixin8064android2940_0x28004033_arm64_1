package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267951d;

    /* renamed from: e, reason: collision with root package name */
    public int f267952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xd2.c f267954g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u1 f267955h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f267956i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(qb2.m mVar, xd2.c cVar, u1 u1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267953f = mVar;
        this.f267954g = cVar;
        this.f267955h = u1Var;
        this.f267956i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f267953f, this.f267954g, this.f267955h, this.f267956i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01aa  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.u0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
