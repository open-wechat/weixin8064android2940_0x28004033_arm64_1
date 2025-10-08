package fk2;

import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedReportObject f230363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(FinderFeedReportObject finderFeedReportObject, Continuation continuation) {
        super(2, continuation);
        this.f230363d = finderFeedReportObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f230363d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i2 i2Var = (i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {, blocks: (B:16:0x003e, B:18:0x0044, B:15:0x0034), top: B:27:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r6)
            fk2.k2 r6 = fk2.k2.f230402a
            java.lang.String r6 = fk2.k2.a(r6)
            boolean r0 = com.tencent.mm.vfs.w6.k(r6)
            if (r0 == 0) goto L14
            com.tencent.mm.vfs.w6.h(r6)
        L14:
            com.tencent.mm.protocal.protobuf.FinderFeedReportObject r0 = r5.f230363d
            java.util.LinkedList r0 = r0.getLoadingInfoList()
            java.lang.String r1 = "getLoadingInfoList(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.protocal.protobuf.FinderFeedReportObject r1 = r5.f230363d
            monitor-enter(r0)
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L32
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Throwable -> L32
            oh5.f0 r3 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L30
            java.lang.Object r3 = kotlin.Result.m311constructorimpl(r3)     // Catch: java.lang.Throwable -> L30
            goto L3e
        L30:
            r3 = move-exception
            goto L34
        L32:
            r3 = move-exception
            r1 = r2
        L34:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L60
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r3 = kotlin.Result.m311constructorimpl(r3)     // Catch: java.lang.Throwable -> L60
        L3e:
            java.lang.Throwable r3 = kotlin.Result.m314exceptionOrNullimpl(r3)     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L4d
            java.lang.String r4 = "Finder.FinderPostReportLogic"
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L60
            com.tencent.mm.sdk.platformtools.m2.e(r4, r3, r2)     // Catch: java.lang.Throwable -> L60
        L4d:
            monitor-exit(r0)
            if (r1 == 0) goto L5d
            int r0 = r1.length
            r3 = 0
            com.tencent.mm.vfs.w6.T(r6, r1, r3, r0)
            java.lang.String r6 = "Finder.FinderPostReportLogic"
            java.lang.String r0 = "saveLoadingInfoToFile"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r2)
        L5d:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        L60:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.i2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
