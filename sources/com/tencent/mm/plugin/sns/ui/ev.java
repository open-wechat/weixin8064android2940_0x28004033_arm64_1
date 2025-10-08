package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public class ev implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f158493d;

    public ev(SnsUserUI snsUserUI) {
        this.f158493d = snsUserUI;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUserUI$19");
        th5.m mVar = th5.m.f364638d;
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUserUI$19");
        return mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
    @Override // kotlin.coroutines.Continuation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void resumeWith(java.lang.Object r19) throws java.lang.Throwable {
        /*
            r18 = this;
            r0 = r19
            java.lang.String r1 = "resumeWith"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsUserUI$19"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            boolean r3 = r0 instanceof e80.g1
            if (r3 == 0) goto L72
            e80.g1 r0 = (e80.g1) r0
            int r3 = r0.f219659b
            r4 = -1
            if (r3 != r4) goto L72
            int r3 = r0.f219660c
            if (r3 != 0) goto L72
            e80.f1 r3 = r0.a()
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            java.lang.String r5 = "key_extra_data"
            android.os.Bundle r6 = r0.f219662e
            r4.putExtra(r5, r6)
            boolean r5 = r3.a()
            java.lang.String r6 = "key_req_result"
            r7 = 1
            if (r5 == 0) goto L3f
            com.tencent.mm.plugin.mmsight.SightCaptureResult r5 = new com.tencent.mm.plugin.mmsight.SightCaptureResult
            java.lang.String r3 = r3.f219648b
            r5.<init>(r7, r3)
            r4.putExtra(r6, r5)
            goto L66
        L3f:
            wq4.e74 r15 = new wq4.e74
            r15.<init>()
            r15.f397992e = r7
            r5 = 0
            r15.f397991d = r5
            java.lang.String r10 = r3.f219648b
            java.lang.String r12 = com.tencent.mm.vfs.w6.r(r10)
            com.tencent.mm.plugin.mmsight.SightCaptureResult r5 = new com.tencent.mm.plugin.mmsight.SightCaptureResult
            r9 = 1
            java.lang.String r11 = r3.f219649c
            java.lang.String r13 = gg5.y.c(r10)
            long r7 = r3.f219650d
            r16 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r16
            int r14 = (int) r7
            r8 = r5
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r4.putExtra(r6, r5)
        L66:
            r3 = r18
            com.tencent.mm.plugin.sns.ui.SnsUserUI r5 = r3.f158493d
            r6 = 17
            int r0 = r0.f219659b
            r5.onActivityResult(r6, r0, r4)
            goto L74
        L72:
            r3 = r18
        L74:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.ev.resumeWith(java.lang.Object):void");
    }
}
