package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class h0 {
    public Object a(nx3.d0 d0Var, Class cls) {
        List listA;
        SnsMethodCalculate.markStartTimeMs("findCardInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageInfoFinder");
        if (d0Var == null) {
            SnsMethodCalculate.markEndTimeMs("findCardInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageInfoFinder");
            return null;
        }
        if (cls.isInstance(d0Var)) {
            SnsMethodCalculate.markEndTimeMs("findCardInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageInfoFinder");
            return d0Var;
        }
        try {
            if (z0.s(d0Var.f315134q) && (listA = d0Var.a()) != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    Object objA = a((nx3.d0) it.next(), cls);
                    if (objA != null) {
                        SnsMethodCalculate.markEndTimeMs("findCardInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageInfoFinder");
                        return objA;
                    }
                }
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageInfoFinder", "findCardInfo, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("findCardInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageInfoFinder");
        return null;
    }
}
