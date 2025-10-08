package m04;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class c3 {
    public static final void a(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        g gVar;
        SnsMethodCalculate.markStartTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials");
        kotlin.jvm.internal.o.g(snsOnlineVideoActivity, "<this>");
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String strX6 = snsOnlineVideoActivity.X6();
        if (TextUtils.isEmpty(strX6)) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            gVar = null;
        } else {
            Objects.requireNonNull(strX6);
            gVar = new g(MaterialModel.b(strX6, "mp4"), ta1.g.SNS_VIDEO);
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandOpenMaterials_SnsOnlineVideoActivity", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsOnlineVideoActivity", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo: " + gVar, null);
        kotlinx.coroutines.l.d(us4.m.b(snsOnlineVideoActivity), null, null, new b3(snsOnlineVideoActivity, gVar, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials");
    }
}
