package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f343305d;

    /* renamed from: e, reason: collision with root package name */
    public int f343306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ae2.i f343307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o2 f343308g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ae2.i iVar, o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343307f = iVar;
        this.f343308g = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f343307f, this.f343308g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0212  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.s1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
