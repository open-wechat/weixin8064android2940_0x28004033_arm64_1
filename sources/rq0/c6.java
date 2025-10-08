package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f347838d;

    /* renamed from: e, reason: collision with root package name */
    public Object f347839e;

    /* renamed from: f, reason: collision with root package name */
    public int f347840f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w6 f347841g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f347842h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f347843i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(w6 w6Var, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f347841g = w6Var;
        this.f347842h = z16;
        this.f347843i = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c6(this.f347841g, this.f347842h, this.f347843i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0172 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0173 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.c6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
