package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267755d;

    /* renamed from: e, reason: collision with root package name */
    public int f267756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f267757f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z92.a f267758g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(m3 m3Var, z92.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f267757f = m3Var;
        this.f267758g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g3(this.f267757f, this.f267758g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.g3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
