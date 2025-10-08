package com.tencent.mm.plugin.sns.storage;

import android.os.Message;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes4.dex */
public final class y0 implements n3 {

    /* renamed from: d */
    public static final y0 f156443d = new y0();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver$handler$2$handler$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object obj = it.obj;
        SnsInfo snsInfo = obj instanceof SnsInfo ? (SnsInfo) obj : null;
        if (snsInfo != null) {
            snsInfo.field_content = snsInfo.getTimeLine().toByteArray();
            a2 a2VarIc = l4.ic();
            String snsId = snsInfo.getSnsId();
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            if (r2.g(snsId)) {
                a2VarIc.G4(r2.n(snsId), snsInfo);
                SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            } else {
                l4.Ba().g1(r2.n(snsId), snsInfo.getAdSnsInfo());
                SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver$handler$2$handler$1");
        return true;
    }
}
