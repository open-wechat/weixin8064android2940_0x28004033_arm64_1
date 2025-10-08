package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ke extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431105d;

    /* renamed from: e */
    public final /* synthetic */ le f431106e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(le leVar, Continuation continuation) {
        super(2, continuation);
        this.f431106e = leVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ke(this.f431106e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ke) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00a8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ke.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
