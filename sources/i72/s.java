package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267921d;

    /* renamed from: e, reason: collision with root package name */
    public int f267922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267923f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f267924g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(xd2.p pVar, r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f267923f = pVar;
        this.f267924g = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f267923f, this.f267924g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fe A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
