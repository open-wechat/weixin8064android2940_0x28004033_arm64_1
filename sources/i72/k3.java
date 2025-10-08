package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f267817d;

    /* renamed from: e */
    public int f267818e;

    /* renamed from: f */
    public final /* synthetic */ boolean f267819f;

    /* renamed from: g */
    public final /* synthetic */ m3 f267820g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f267821h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(boolean z16, m3 m3Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267819f = z16;
        this.f267820g = m3Var;
        this.f267821h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k3(this.f267819f, this.f267820g, this.f267821h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.k3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
