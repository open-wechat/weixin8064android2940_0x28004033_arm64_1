package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class bh extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430303d;

    /* renamed from: e, reason: collision with root package name */
    public int f430304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th f430305f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(th thVar, Continuation continuation) {
        super(2, continuation);
        this.f430305f = thVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bh(this.f430305f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bh) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01cd  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.bh.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
