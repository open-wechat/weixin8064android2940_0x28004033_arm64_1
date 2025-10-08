package com.tencent.mm.plugin.sns.ui;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x9 extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o, reason: collision with root package name */
    public ValueAnimator f161634o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ oa f161635p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(oa oaVar, String str, androidx.lifecycle.y yVar, View view) {
        super(str, yVar, view);
        this.f161635p = oaVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "bindComponentDataOnExposeFirst() called with: snsInfo = [" + snsInfo + "]", null);
        if (snsInfo != null) {
            ValueAnimator valueAnimator = this.f161634o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f161634o = valueAnimatorOfFloat;
            oa oaVar = this.f161635p;
            valueAnimatorOfFloat.setStartDelay(oa.k(oaVar).alphaAnimBtnInfo.f156287b);
            this.f161634o.setDuration(oa.k(oaVar).alphaAnimBtnInfo.f156286a);
            this.f161634o.addUpdateListener(new w9(this));
            this.f161634o.start();
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        com.tencent.mm.plugin.sns.storage.i iVar;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        boolean z16 = false;
        if (snsInfo != null && snsInfo.getAdXml().adCardActionBtnInfo != null && (iVar = snsInfo.getAdXml().adCardActionBtnInfo.alphaAnimBtnInfo) != null && iVar.f156286a > 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        boolean zM = com.tencent.mm.sdk.platformtools.x8.m(((SnsInfo) obj).getSnsId(), ((SnsInfo) obj2).getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        return zM;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        oa oaVar = this.f161635p;
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "resetComponentState() called", null);
        try {
            this.f161634o.cancel();
            oa.i(oaVar).setTextColor(oa.d(oaVar).getResources().getColor(R.color.f35562ff));
            oa.i(oaVar).setBackground(oa.d(oaVar).getResources().getDrawable(R.drawable.b1f));
            SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oaVar.x();
            SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6");
    }
}
