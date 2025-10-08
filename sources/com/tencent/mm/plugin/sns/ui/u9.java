package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class u9 extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ oa f160689o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(oa oaVar, String str, androidx.lifecycle.y yVar, View view) {
        super(str, yVar, view);
        this.f160689o = oaVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        String str = "bindComponentModel";
        String str2 = "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4";
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "bindComponentDataOnExposeFirst() called with: snsInfo = [" + snsInfo + "]", null);
        if (snsInfo != null) {
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oa oaVar = this.f160689o;
            oaVar.getClass();
            SnsMethodCalculate.markStartTimeMs("bindSellingPointData", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            com.tencent.mm.plugin.sns.storage.u0 u0Var = snsInfo.getAdXml().adSellingPointInfo;
            View view = oaVar.f160120p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "bindSellingPointData", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "bindSellingPointData", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = oaVar.f160121q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "bindSellingPointData", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "bindSellingPointData", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = oaVar.f160121q;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "bindSellingPointData", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "bindSellingPointData", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view4 = oaVar.f160121q;
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) view4.findViewById(R.id.f39211fe);
            roundedCornerFrameLayout.setRadius(is4.a.b(oaVar.f160112e, 4));
            ImageView imageView = (ImageView) view4.findViewById(R.id.f39210fd);
            TextView textView = (TextView) view4.findViewById(R.id.f39244gb);
            TextView textView2 = (TextView) view4.findViewById(R.id.f39205f8);
            Button button = (Button) view4.findViewById(R.id.f39186es);
            button.setVisibility(4);
            button.setEnabled(false);
            Button button2 = oaVar.f160118n;
            if (button2 != null && button2.getText() != null) {
                button.setText(oaVar.f160118n.getText());
            }
            oaVar.t(u0Var.f156405a, u0Var.f156406b, textView, textView2);
            if (TextUtils.isEmpty(u0Var.f156407c)) {
                roundedCornerFrameLayout.setVisibility(8);
            } else {
                roundedCornerFrameLayout.setVisibility(0);
                bv3.z.c(u0Var.f156407c, imageView);
            }
            WeakReference weakReference = new WeakReference(oaVar);
            String snsId = snsInfo.getSnsId();
            if (oaVar.f160127w == null) {
                ma maVar = new ma(weakReference, snsId);
                oaVar.f160127w = maVar;
                SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim");
                SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim");
                maVar.f159915a.start();
            } else {
                ma maVar2 = new ma(weakReference, snsId);
                oaVar.f160127w = maVar2;
                SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim");
                SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim");
                maVar2.f159915a.start();
            }
            SnsMethodCalculate.markEndTimeMs("bindSellingPointData", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            str = "bindComponentModel";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        oa oaVar = this.f160689o;
        com.tencent.mm.plugin.sns.ui.widget.ad.v0 v0Var = oaVar.f160130z;
        boolean z16 = false;
        boolean zN = v0Var != null ? v0Var.N(snsInfo) : false;
        if (oa.w(snsInfo, oa.d(oaVar)) && !zN) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        boolean zM;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        if (snsInfo == null || snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
            zM = false;
        } else {
            zM = com.tencent.mm.sdk.platformtools.x8.m(snsInfo.getSnsId(), snsInfo2.getSnsId());
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        return zM;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "resetComponentState() called", null);
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        oa oaVar = this.f160689o;
        oaVar.getClass();
        SnsMethodCalculate.markStartTimeMs("resetSellingPointView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        ma maVar = oaVar.f160127w;
        if (maVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim");
            SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim");
            maVar.f159915a.cancel();
            oaVar.f160127w = null;
        }
        SnsMethodCalculate.markStartTimeMs("resetChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        oaVar.f160129y = 0;
        SnsInfo snsInfo = oaVar.f160123s;
        long j16 = snsInfo != null ? snsInfo.field_snsId : 0L;
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        int i16 = oaVar.f160111d == 0 ? 1 : 2;
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        na.b(i16, j16, oaVar.f160129y);
        SnsMethodCalculate.markEndTimeMs("resetChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        oaVar.r(1.0f);
        oaVar.s(0.0f);
        View view = oaVar.f160121q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "resetSellingPointView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "resetSellingPointView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("resetSellingPointView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$4");
    }
}
