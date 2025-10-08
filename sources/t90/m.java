package t90;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.DynamicConfigUpdatedListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.DynamicConfigUpdatedListener");
        if (rg0.j1.a()) {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsHEVCSwitch", 0);
            int iB2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsWXPCSwitch", 0);
            boolean z16 = iB == 1;
            boolean z17 = iB2 == 1;
            SharedPreferences.Editor editorEdit = com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, "sp_sns_dynswitch_stg", 4, false).edit();
            editorEdit.putBoolean("sw_use_vcodec_img", z16);
            editorEdit.putBoolean("sw_use_wxpc_img", z17);
            editorEdit.commit();
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DynamicConfigUpdatedListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DynamicConfigUpdatedListener", "PostSyncTaskEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DynamicConfigUpdatedListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DynamicConfigUpdatedListener");
        return false;
    }
}
