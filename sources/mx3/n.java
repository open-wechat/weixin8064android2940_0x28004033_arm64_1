package mx3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class n {
    public Object a(a2 a2Var, Class cls) {
        SnsMethodCalculate.markStartTimeMs("findCardComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageCompFinder");
        if (a2Var == null) {
            SnsMethodCalculate.markEndTimeMs("findCardComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageCompFinder");
            return null;
        }
        if (cls.isInstance(a2Var)) {
            SnsMethodCalculate.markEndTimeMs("findCardComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageCompFinder");
            return a2Var;
        }
        try {
            if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
                Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
                while (it.hasNext()) {
                    Object objA = a((a2) it.next(), cls);
                    if (objA != null) {
                        SnsMethodCalculate.markEndTimeMs("findCardComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageCompFinder");
                        return objA;
                    }
                }
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageCompFinder", "findCardComp, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("findCardComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageCompFinder");
        return null;
    }
}
