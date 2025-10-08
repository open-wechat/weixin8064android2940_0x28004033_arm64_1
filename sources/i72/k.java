package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267798d;

    /* renamed from: e, reason: collision with root package name */
    public int f267799e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f267800f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267801g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r0 r0Var, xd2.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f267800f = r0Var;
        this.f267801g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f267800f, this.f267801g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0105  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
