package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f267854d;

    /* renamed from: e */
    public int f267855e;

    /* renamed from: f */
    public final /* synthetic */ int f267856f;

    /* renamed from: g */
    public final /* synthetic */ u1 f267857g;

    /* renamed from: h */
    public final /* synthetic */ qb2.m f267858h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f267859i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(int i16, u1 u1Var, qb2.m mVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267856f = i16;
        this.f267857g = u1Var;
        this.f267858h = mVar;
        this.f267859i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f267856f, this.f267857g, this.f267858h, this.f267859i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0160  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.n1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
