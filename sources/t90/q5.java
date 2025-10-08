package t90;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import gl.na;

/* loaded from: classes4.dex */
public class q5 extends com.tencent.mm.sdk.event.n {
    public q5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsClearDbListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsClearDbListener");
        if (rg0.j1.a()) {
            int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
            SnsMethodCalculate.markStartTimeMs("printAllDbFeedsId", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            Cursor cursorR1 = com.tencent.mm.plugin.sns.model.l4.ic().r1("", "", 0, 0);
            if (cursorR1 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "all timeline snsId begin", null);
                while (cursorR1.moveToNext()) {
                    SnsInfo snsInfo = new SnsInfo();
                    snsInfo.convertFrom(cursorR1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", snsInfo.getSnsId(), null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "all timeline snsId end", null);
                cursorR1.close();
            }
            SnsMethodCalculate.markEndTimeMs("printAllDbFeedsId", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("clearInfo", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            a2VarIc.f156212d.i(na.TABLE_NAME, "delete from SnsInfo");
            SnsMethodCalculate.markEndTimeMs("clearInfo", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            com.tencent.mm.plugin.sns.model.l4.hc().G0("@__weixintimtline");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsClearDbListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsClearDbListener", "SnsClearDBEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsClearDbListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsClearDbListener");
        return false;
    }
}
