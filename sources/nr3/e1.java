package nr3;

/* loaded from: classes4.dex */
public final class e1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f313601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f313602e;

    public e1(kotlinx.coroutines.flow.k kVar, String str) {
        this.f313601d = kVar;
        this.f313602e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            java.lang.String r0 = "emit"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateDoubleTapFlow$$inlined$filter$1$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r8 instanceof nr3.d1
            if (r2 == 0) goto L1a
            r2 = r8
            nr3.d1 r2 = (nr3.d1) r2
            int r3 = r2.f313594e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f313594e = r3
            goto L1f
        L1a:
            nr3.d1 r2 = new nr3.d1
            r2.<init>(r6, r8)
        L1f:
            java.lang.Object r8 = r2.f313593d
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f313594e
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            com.tencent.mm.plugin.sns.storage.SnsInfo r8 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r8
            if (r8 == 0) goto L46
            java.lang.String r8 = r8.getSnsId()
            goto L47
        L46:
            r8 = 0
        L47:
            java.lang.String r4 = r6.f313602e
            boolean r8 = kotlin.jvm.internal.o.b(r8, r4)
            if (r8 == 0) goto L5d
            r2.f313594e = r5
            kotlinx.coroutines.flow.k r8 = r6.f313601d
            java.lang.Object r7 = r8.emit(r7, r2)
            if (r7 != r3) goto L5d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L5d:
            oh5.f0 r7 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.e1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
