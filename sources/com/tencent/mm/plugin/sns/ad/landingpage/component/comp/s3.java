package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class s3 {
    public s3(kotlin.jvm.internal.i iVar) {
    }

    public final v3 a(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("findRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp$Companion");
        if (a2Var instanceof v3) {
            v3 v3Var = (v3) a2Var;
            SnsMethodCalculate.markEndTimeMs("findRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp$Companion");
            return v3Var;
        }
        if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
            Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
            while (it.hasNext()) {
                v3 v3VarA = a((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next());
                if (v3VarA != null) {
                    SnsMethodCalculate.markEndTimeMs("findRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp$Companion");
                    return v3VarA;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("findRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp$Companion");
        return null;
    }
}
