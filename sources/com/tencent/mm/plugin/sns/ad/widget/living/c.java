package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.g21;

/* loaded from: classes3.dex */
public final class c implements zb5.j0 {
    public c(WeakReference containerRef) {
        kotlin.jvm.internal.o.g(containerRef, "containerRef");
    }

    @Override // zb5.j0
    public void a(int i16, int i17, String str, g21 resp, int i18, String str2) {
        SnsMethodCalculate.markStartTimeMs("onCgiBack", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderGetMsgCallback");
        kotlin.jvm.internal.o.g(resp, "resp");
        try {
            m2.j("MicroMsg.AdLivingStreamContainer", "do getLiveMsg callback, result errType is " + i16 + ", errCode is " + i17 + ", errMsg is " + str + ", reqVisitorRoleType is " + i18 + ", uniqueId is " + str2, null);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCgiBack", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderGetMsgCallback");
    }
}
