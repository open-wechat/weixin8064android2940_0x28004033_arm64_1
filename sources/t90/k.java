package t90;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class k extends com.tencent.mm.sdk.event.n {
    public k() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str = "callback";
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsTableInfoListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsTableInfoListener");
        if (rg0.j1.a()) {
            int i16 = com.tencent.mm.plugin.sns.model.l4.Y;
            SnsMethodCalculate.markStartTimeMs("dumpTable", "com.tencent.mm.plugin.sns.model.SnsCore");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "dumptable", null);
            StringBuffer stringBuffer = new StringBuffer();
            long jK3 = com.tencent.mm.plugin.sns.model.l4.ic().k3();
            com.tencent.mm.plugin.sns.storage.h2 h2VarMc = com.tencent.mm.plugin.sns.model.l4.mc();
            h2VarMc.getClass();
            SnsMethodCalculate.markStartTimeMs("getTableCount", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Cursor cursorA = h2VarMc.f156285d.a("select count(*) from SnsMedia", null, 2);
            int i17 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "media table count %d passed %d", Integer.valueOf(i17), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            SnsMethodCalculate.markEndTimeMs("getTableCount", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            com.tencent.mm.plugin.sns.storage.z1 z1VarHc = com.tencent.mm.plugin.sns.model.l4.hc();
            z1VarHc.getClass();
            SnsMethodCalculate.markStartTimeMs("getTableCount", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Cursor cursorA2 = z1VarHc.f156454e.a("select count(*) from snsExtInfo3", null, 2);
            int i18 = cursorA2.moveToFirst() ? cursorA2.getInt(0) : 0;
            cursorA2.close();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtStorage", "ext table count %d passed %d", Integer.valueOf(i18), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            SnsMethodCalculate.markEndTimeMs("getTableCount", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            stringBuffer.append(" snscount " + jK3);
            stringBuffer.append(" mediacount " + i17);
            stringBuffer.append(" extcount " + i18);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "dump table " + stringBuffer.toString(), null);
            SnsMethodCalculate.markEndTimeMs("dumpTable", "com.tencent.mm.plugin.sns.model.SnsCore");
            str = "callback";
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.feature.sns.listener.DumpSnsTableInfoListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DumpSnsTableInfoListener", "DumpSnsTableInfoEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsTableInfoListener");
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.feature.sns.listener.DumpSnsTableInfoListener");
        return false;
    }
}
