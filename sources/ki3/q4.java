package ki3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f290211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r4 f290212e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ei3.s f290213f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(r4 r4Var, ei3.s sVar, Continuation continuation) {
        super(2, continuation);
        this.f290212e = r4Var;
        this.f290213f = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q4(this.f290212e, this.f290213f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.q4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
