package ay3;

/* loaded from: classes4.dex */
public final class g implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f10341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f10342e;

    public g(kotlinx.coroutines.flow.k kVar, m mVar) {
        this.f10341d = kVar;
        this.f10342e = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            java.lang.String r0 = "emit"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$filter$1$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r10 instanceof ay3.f
            if (r2 == 0) goto L1a
            r2 = r10
            ay3.f r2 = (ay3.f) r2
            int r3 = r2.f10339e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f10339e = r3
            goto L1f
        L1a:
            ay3.f r2 = new ay3.f
            r2.<init>(r8, r10)
        L1f:
            java.lang.Object r10 = r2.f10338d
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f10339e
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto L71
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            com.tencent.mm.protocal.protobuf.SnsObject r10 = (com.tencent.mm.protocal.protobuf.SnsObject) r10
            ay3.m r4 = r8.f10342e
            java.lang.String r4 = ay3.m.A3(r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "updateUserCoverFromDetail userName:"
            r6.<init>(r7)
            java.lang.String r7 = r10.Username
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r7)
            java.lang.String r10 = r10.Username
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            r10 = r10 ^ r5
            if (r10 == 0) goto L71
            r2.f10339e = r5
            kotlinx.coroutines.flow.k r10 = r8.f10341d
            java.lang.Object r9 = r10.emit(r9, r2)
            if (r9 != r3) goto L71
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L71:
            oh5.f0 r9 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ay3.g.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
