package dv3;

import android.view.View;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.h0;
import mt3.a1;

/* loaded from: classes4.dex */
public final class u extends t {
    public u(h0 h0Var, View view, boolean z16, a1 a1Var, au3.n nVar, int i16) {
        super("AdSingleProductComponent", (y) h0Var.f292782d, view, i16, z16, a1Var, nVar);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        boolean z16 = (snsInfo != null && snsInfo.isValidSingleProductInfo()) && snsInfo.isValidGeneralPAGInfo();
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        boolean zM = x8.m(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic$bindAdSingleProductComponent$1");
        return zM;
    }
}
