package rq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348615d;

    public w(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new w((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0173 A[Catch: Exception -> 0x01f6, TryCatch #2 {Exception -> 0x01f6, blocks: (B:45:0x0158, B:47:0x0173, B:48:0x0178, B:50:0x018f, B:51:0x01c3, B:40:0x012b, B:43:0x0141, B:44:0x0151), top: B:76:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018f A[Catch: Exception -> 0x01f6, TryCatch #2 {Exception -> 0x01f6, blocks: (B:45:0x0158, B:47:0x0173, B:48:0x0178, B:50:0x018f, B:51:0x01c3, B:40:0x012b, B:43:0x0141, B:44:0x0151), top: B:76:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022f A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq2.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
