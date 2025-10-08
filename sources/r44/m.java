package r44;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class m extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f342011d;

    public m(Continuation continuation) {
        super(1, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new m(continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return new m((Continuation) obj).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:8|(1:10)(1:11)|(11:13|(2:14|(4:16|(1:21)(1:20)|(3:54|23|57)(1:56)|55)(0))|25|26|(6:29|(1:31)(1:32)|(3:58|34|62)(1:61)|60|50|27)|59|35|41|(1:43)(1:44)|45|(1:47)(2:48|49))(1:24)|52|25|26|(2:50|27)|59|35|41|(0)(0)|45|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:27:0x0080, B:29:0x0086, B:31:0x009c, B:34:0x00a2, B:35:0x00a5), top: B:50:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
