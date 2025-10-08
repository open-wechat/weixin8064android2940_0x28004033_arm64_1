package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public static final c f306652a = new c();

    public final cr3.a a(String str) {
        b bVar;
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
        cr3.a aVarA = null;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
            return null;
        }
        i iVar = i.f306687d;
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getModelFlows", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        Map map = iVar.f306882a;
        SnsMethodCalculate.markEndTimeMs("getModelFlows", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        i2 i2Var = (i2) ((LinkedHashMap) map).get(str);
        if (i2Var != null && (bVar = (b) ((g3) i2Var).getValue()) != null) {
            aVarA = bVar.a();
        }
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
        return aVarA;
    }

    public final void b(String str, cr3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("set", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
        } else {
            if (aVar == null) {
                SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
                return;
            }
            if (!wk5.n0.K(str)) {
                i.f306687d.a(str, new b(str, cr3.k.f205599h.c(aVar), aVar));
            }
            SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$DownloadInfoMap");
        }
    }
}
