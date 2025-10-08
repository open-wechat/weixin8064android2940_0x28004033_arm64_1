package t90;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public class c6 extends com.tencent.mm.sdk.event.n {
    public c6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsResetLuckyListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsResetLuckyListener");
        if (rg0.j1.a()) {
            uw3.h.a().getClass();
            SnsMethodCalculate.markStartTimeMs("unMarkLuckyAlert", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_NEWYEAR_2016_HONGBAO_SNS_CTRLMARKFULLSCREEN_STRING_SYNC;
            SnsMethodCalculate.markStartTimeMs("unmardRedotList", "com.tencent.mm.plugin.sns.lucky.model.RedDotUtil");
            jx3.r rVar = new jx3.r();
            try {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, new String(rVar.toByteArray(), Charset.forName(KindaConfigCacheStg.SAVE_CHARSET)));
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RedDotUtil", "mardRedotList save exception:" + e16.getLocalizedMessage(), null);
            }
            SnsMethodCalculate.markEndTimeMs("unmardRedotList", "com.tencent.mm.plugin.sns.lucky.model.RedDotUtil");
            SnsMethodCalculate.markEndTimeMs("unMarkLuckyAlert", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsResetLuckyListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsResetLuckyListener", "SnsResetLuckyEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsResetLuckyListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsResetLuckyListener");
        return false;
    }
}
