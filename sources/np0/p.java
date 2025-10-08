package np0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f313177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(j2 j2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f313176d = j2Var;
        this.f313177e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f313176d, this.f313177e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
