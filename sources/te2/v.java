package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f364086d;

    /* renamed from: e, reason: collision with root package name */
    public Object f364087e;

    /* renamed from: f, reason: collision with root package name */
    public int f364088f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f364089g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f364090h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f364090h = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f364090h, continuation);
        vVar.f364089g = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
