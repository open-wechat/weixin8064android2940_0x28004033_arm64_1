package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f256073d;

    /* renamed from: e */
    public final /* synthetic */ FlutterBrandEcsPlugin f256074e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f256075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(FlutterBrandEcsPlugin flutterBrandEcsPlugin, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f256074e = flutterBrandEcsPlugin;
        this.f256075f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w2(this.f256074e, this.f256075f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x005b A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:36:0x000e, B:46:0x0030, B:49:0x0038, B:51:0x0042, B:54:0x004d, B:55:0x005b, B:41:0x0023, B:43:0x0027), top: B:61:0x000a }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f256073d
            com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin r2 = r6.f256074e
            r3 = 1
            di5.l r4 = r6.f256075f
            r5 = 0
            if (r1 == 0) goto L20
            if (r1 != r3) goto L18
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L67
            kotlin.Result r7 = (kotlin.Result) r7     // Catch: java.lang.Exception -> L67
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Exception -> L67
            goto L30
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            zu.l r7 = r2.f62090h     // Catch: java.lang.Exception -> L67
            if (r7 == 0) goto L35
            r6.f256073d = r3     // Catch: java.lang.Exception -> L67
            java.lang.Object r7 = r7.a(r6)     // Catch: java.lang.Exception -> L67
            if (r7 != r0) goto L30
            return r0
        L30:
            kotlin.Result r7 = kotlin.Result.m310boximpl(r7)     // Catch: java.lang.Exception -> L67
            goto L36
        L35:
            r7 = r5
        L36:
            if (r7 == 0) goto L5b
            java.lang.Object r0 = r7.getValue()     // Catch: java.lang.Exception -> L67
            boolean r0 = kotlin.Result.m318isSuccessimpl(r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L5b
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Exception -> L67
            boolean r0 = kotlin.Result.m317isFailureimpl(r7)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L4d
            r7 = r5
        L4d:
            com.tencent.pigeon.brand_service.BSPOIInfo r7 = (com.tencent.pigeon.brand_service.BSPOIInfo) r7     // Catch: java.lang.Exception -> L67
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)     // Catch: java.lang.Exception -> L67
            kotlin.Result r7 = kotlin.Result.m310boximpl(r7)     // Catch: java.lang.Exception -> L67
            r4.invoke(r7)     // Catch: java.lang.Exception -> L67
            goto L8a
        L5b:
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Exception -> L67
            kotlin.Result r7 = kotlin.Result.m310boximpl(r7)     // Catch: java.lang.Exception -> L67
            r4.invoke(r7)     // Catch: java.lang.Exception -> L67
            goto L8a
        L67:
            r7 = move-exception
            java.lang.String r0 = r2.f62086d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getBSPOIInfo failed: "
            r1.<init>(r2)
            java.lang.String r7 = r7.getMessage()
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r5)
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r5)
            kotlin.Result r7 = kotlin.Result.m310boximpl(r7)
            r4.invoke(r7)
        L8a:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.w2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
