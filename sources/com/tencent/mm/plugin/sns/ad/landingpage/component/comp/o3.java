package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class o3 {
    public o3(kotlin.jvm.internal.i iVar) {
    }

    public final r3 a(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("findRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$Companion");
        if (a2Var instanceof r3) {
            r3 r3Var = (r3) a2Var;
            SnsMethodCalculate.markEndTimeMs("findRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$Companion");
            return r3Var;
        }
        if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
            Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
            while (it.hasNext()) {
                r3 r3VarA = a((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next());
                if (r3VarA != null) {
                    SnsMethodCalculate.markEndTimeMs("findRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$Companion");
                    return r3VarA;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("findRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$Companion");
        return null;
    }
}
