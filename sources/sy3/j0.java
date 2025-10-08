package sy3;

import r90.n4;

@cv4.b
/* loaded from: classes4.dex */
public final class j0 extends bv4.w implements n4 {

    /* renamed from: d, reason: collision with root package name */
    public final String f359616d = "MicroMsg.SnsFakeVideoResultApi";

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(int r10, java.lang.String r11, java.lang.String r12, byte[] r13, int r14) {
        /*
            r9 = this;
            java.lang.String r0 = "notifyPublishRemuxWorkResult"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoResultApi"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "videoPath"
            kotlin.jvm.internal.o.g(r11, r2)
            java.lang.String r2 = "thumbPath"
            kotlin.jvm.internal.o.g(r12, r2)
            java.lang.String r2 = "extInfo"
            kotlin.jvm.internal.o.g(r13, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "notifyPublishRemuxWorkResult >> snsLocalId: "
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r3 = ", workType: "
            r2.append(r3)
            r2.append(r14)
            java.lang.String r4 = ", videoPath: "
            r2.append(r4)
            r2.append(r11)
            java.lang.String r5 = ", extInfoSize: "
            r2.append(r5)
            int r6 = r13.length
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r6 = r9.f359616d
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r7)
            r2 = 4007(0xfa7, float:5.615E-42)
            if (r14 != r2) goto L76
            boolean r2 = com.tencent.mm.vfs.w6.k(r11)
            if (r2 == 0) goto L76
            int r2 = r13.length
            r8 = 1
            if (r2 != 0) goto L57
            r2 = r8
            goto L58
        L57:
            r2 = 0
        L58:
            r2 = r2 ^ r8
            if (r2 == 0) goto L76
            java.lang.String r14 = "notifyPublishRemuxWorkResult >> go to commit"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r14, r7)
            sy3.j r14 = new sy3.j
            r14.<init>()
            sy3.j r10 = r14.d(r10, r13)
            if (r10 == 0) goto Lda
            sy3.j r10 = r10.b(r11, r12)
            if (r10 == 0) goto Lda
            r10.c()
            goto Lda
        L76:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "remux is error, snsLocalId: "
            r12.<init>(r2)
            r12.append(r10)
            r12.append(r3)
            r12.append(r14)
            r12.append(r4)
            r12.append(r11)
            r12.append(r5)
            int r11 = r13.length
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r11, r7)
            java.lang.String r11 = "updateFakeVideoFeedToDie"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "updateFakeVideoFeedToDie >> localId "
            r13.<init>(r14)
            r13.append(r10)
            java.lang.String r13 = r13.toString()
            java.lang.String r14 = "MicroMsg.SnsTimeLineFakeViewHandler"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r13, r7)
            com.tencent.mm.plugin.sns.storage.a2 r13 = com.tencent.mm.plugin.sns.model.l4.ic()
            com.tencent.mm.plugin.sns.storage.SnsInfo r10 = r13.G1(r10)
            if (r10 != 0) goto Lcb
            java.lang.String r10 = "updateFakeVideoFeedToDie: failed, info null"
            com.tencent.mm.sdk.platformtools.m2.e(r14, r10, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            goto Lda
        Lcb:
            com.tencent.mm.plugin.sns.model.x7 r13 = com.tencent.mm.plugin.sns.model.l4.Vc()
            java.lang.String r14 = "sns BackVideo is remux error"
            r2 = -1
            r3 = 7
            r13.l(r10, r2, r3, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
        Lda:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sy3.j0.aa(int, java.lang.String, java.lang.String, byte[], int):void");
    }
}
