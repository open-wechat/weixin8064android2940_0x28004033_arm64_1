package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267686d;

    /* renamed from: e, reason: collision with root package name */
    public Object f267687e;

    /* renamed from: f, reason: collision with root package name */
    public int f267688f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m3 f267689g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f267690h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f267691i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(m3 m3Var, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267689g = m3Var;
        this.f267690h = i16;
        this.f267691i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b3(this.f267689g, this.f267690h, this.f267691i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x014e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.b3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
