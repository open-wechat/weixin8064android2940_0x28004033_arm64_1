package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class t9 extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ oa f160640o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(oa oaVar, String str, androidx.lifecycle.y yVar, View view) {
        super(str, yVar, view);
        this.f160640o = oaVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        if (snsInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "bindComponentDataOnExposeFirst() called with: snsInfo = [" + snsInfo + "]", null);
            oa oaVar = this.f160640o;
            View viewG = oa.g(oaVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$3", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$3", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewH = oa.h(oaVar);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewH, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$3", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$3", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oa.j(oaVar, (Button) oa.h(oaVar).findViewById(R.id.f39186es));
            if (oa.k(oaVar) != null) {
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                oaVar.f160126v.o(oa.k(oaVar).clickActionInfo, oa.l(oaVar));
                System.currentTimeMillis();
                String str = snsInfo.getAdXml().adCardTitle;
                String str2 = snsInfo.getAdXml().adCardDesc;
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                oaVar.t(str, str2, oaVar.f160116i, oaVar.f160117m);
                SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                oa.j(oaVar, (Button) oa.h(oaVar).findViewById(R.id.f39186es));
                oa.c(oaVar, snsInfo);
                boolean zIsEmpty = TextUtils.isEmpty(oa.k(oaVar).iconUrl);
                RoundedCornerFrameLayout roundedCornerFrameLayout = oaVar.f160114g;
                if (zIsEmpty || pw3.l0.S(oa.d(oaVar))) {
                    SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    roundedCornerFrameLayout.setVisibility(8);
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    roundedCornerFrameLayout.setVisibility(0);
                    String str3 = oa.k(oaVar).iconUrl;
                    SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    bv3.z.c(str3, oaVar.f160115h);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        boolean z16 = oa.k(this.f160640o) != null;
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        boolean zM;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        if (snsInfo == null || snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
            zM = false;
        } else {
            zM = com.tencent.mm.sdk.platformtools.x8.m(snsInfo.getSnsId(), snsInfo2.getSnsId());
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        return zM;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void r(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "onResume called with: snsInfo = [" + snsInfo + "]", null);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        this.f160640o.y(snsInfo);
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "resetComponentState() called", null);
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f160640o.f160114g;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        roundedCornerFrameLayout.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$3");
    }
}
