package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class v9 extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ oa f160759o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(oa oaVar, String str, androidx.lifecycle.y yVar, View view) {
        super(str, yVar, view);
        this.f160759o = oaVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "bindComponentDataOnExposeFirst() called with: snsInfo = [" + snsInfo + "]", null);
        if (snsInfo != null) {
            String str = snsInfo.getAdXml().adCardTitle;
            String str2 = snsInfo.getAdXml().adCardDesc;
            oa oaVar = this.f160759o;
            TextView textView = (TextView) oa.g(oaVar).findViewById(R.id.f39244gb);
            TextView textView2 = (TextView) oa.g(oaVar).findViewById(R.id.f39205f8);
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) oa.g(oaVar).findViewById(R.id.f39211fe);
            roundedCornerFrameLayout.setRadius(is4.a.b(oa.d(oaVar), 4));
            ImageView imageView = (ImageView) oa.g(oaVar).findViewById(R.id.f39210fd);
            if (snsInfo.getAdXml().adCardActionBtnInfo == null || TextUtils.isEmpty(snsInfo.getAdXml().adCardActionBtnInfo.iconUrl)) {
                roundedCornerFrameLayout.setVisibility(8);
            } else {
                roundedCornerFrameLayout.setVisibility(0);
                bv3.z.c(snsInfo.getAdXml().adCardActionBtnInfo.iconUrl, imageView);
            }
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oaVar.t(str, str2, textView, textView2);
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                textView.setTextSize(0, bv3.d0.b(17));
            } else {
                textView.setTextSize(0, bv3.d0.b(15));
            }
            View viewG = oa.g(oaVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewH = oa.h(oaVar);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewH, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oa.j(oaVar, (Button) oa.g(oaVar).findViewById(R.id.f39186es));
            oa.c(oaVar, snsInfo);
            SnsCardAdTagListView snsCardAdTagListView = (SnsCardAdTagListView) oa.g(oaVar).findViewById(R.id.f39187et);
            snsCardAdTagListView.setVisibility(8);
            if (oa.d(oaVar) instanceof Activity) {
                Activity activity = (Activity) oa.d(oaVar);
                SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                SnsMethodCalculate.markStartTimeMs("showTagListView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                try {
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", e16.toString(), null);
                }
                if (pw3.l0.S(activity)) {
                    SnsMethodCalculate.markEndTimeMs("showTagListView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                } else {
                    snsCardAdTagListView.setActivityContext(activity);
                    if (!((ArrayList) snsInfo.getAdXml().adCardTagInfo.f156295a).equals(snsCardAdTagListView.getTag())) {
                        snsCardAdTagListView.removeAllViews();
                        if (((ArrayList) snsInfo.getAdXml().adCardTagInfo.f156295a).size() > 0) {
                            snsCardAdTagListView.setVisibility(0);
                            snsCardAdTagListView.setTagSpace(is4.a.b(activity, 8));
                            snsCardAdTagListView.a(snsInfo.getAdXml().adCardTagInfo.f156295a);
                        }
                        snsCardAdTagListView.setTag(snsInfo.getAdXml().adCardTagInfo.f156295a);
                    } else if (((ArrayList) snsInfo.getAdXml().adCardTagInfo.f156295a).size() > 0) {
                        snsCardAdTagListView.setVisibility(0);
                    }
                    SnsMethodCalculate.markEndTimeMs("showTagListView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                }
            }
            if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (snsInfo.getAdXml().adCardActionBtnInfo == null || TextUtils.isEmpty(snsInfo.getAdXml().adCardActionBtnInfo.iconUrl))) {
                if (snsCardAdTagListView.getVisibility() == 0) {
                    if (snsCardAdTagListView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) snsCardAdTagListView.getLayoutParams()).topMargin = is4.a.b(oa.d(oaVar), 8);
                        snsCardAdTagListView.requestLayout();
                    }
                } else if (oa.i(oaVar) != null && (oa.i(oaVar).getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ((ViewGroup.MarginLayoutParams) oa.i(oaVar).getLayoutParams()).topMargin = is4.a.b(oa.d(oaVar), 8);
                    oa.i(oaVar).requestLayout();
                }
            }
            View viewFindViewById = oa.e(oaVar).findViewById(R.id.b7k);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ADInfo adInfo = snsInfo.getAdInfo();
            ViewGroup viewGroup = (ViewGroup) oa.e(oaVar).findViewById(R.id.kmv);
            if (viewGroup != null) {
                viewGroup.setPadding(0, 0, 0, is4.a.b(oa.d(oaVar), 16));
                if ((adInfo != null && adInfo.isWeapp()) || nr3.u4.h(snsInfo.getAdXml(), adInfo)) {
                    viewGroup.setPadding(0, 0, 0, is4.a.b(oa.d(oaVar), 12));
                }
                viewGroup.requestLayout();
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        oa oaVar = this.f160759o;
        com.tencent.mm.plugin.sns.ui.widget.ad.v0 v0Var = oaVar.f160130z;
        boolean z16 = false;
        boolean zN = v0Var != null ? v0Var.N(snsInfo) : false;
        if (snsInfo != null && snsInfo.getAdXml().adCardActionBtnInfo != null && snsInfo.getAdXml().adCardActionBtnInfo.singleLineBtn == 1 && !oa.w(snsInfo, oa.d(oaVar)) && !zN) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        boolean zM;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        if (snsInfo == null || snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
            zM = false;
        } else {
            zM = com.tencent.mm.sdk.platformtools.x8.m(snsInfo.getSnsId(), snsInfo2.getSnsId());
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        return zM;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "resetComponentState() called", null);
        oa oaVar = this.f160759o;
        oa.j(oaVar, (Button) oa.h(oaVar).findViewById(R.id.f39186es));
        View viewG = oa.g(oaVar);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewG, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewH = oa.h(oaVar);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewH, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewH.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$5", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) oa.g(oaVar).findViewById(R.id.f39244gb);
        if (textView != null) {
            textView.setTextSize(0, bv3.d0.b(17));
        }
        ViewGroup viewGroup = (ViewGroup) oa.e(oaVar).findViewById(R.id.kmv);
        if (viewGroup != null) {
            viewGroup.setPadding(0, 0, 0, is4.a.b(oa.d(oaVar), 16));
        }
        Button button = (Button) oa.g(oaVar).findViewById(R.id.f39186es);
        SnsCardAdTagListView snsCardAdTagListView = (SnsCardAdTagListView) oa.g(oaVar).findViewById(R.id.f39187et);
        if (snsCardAdTagListView != null && (snsCardAdTagListView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) snsCardAdTagListView.getLayoutParams()).topMargin = is4.a.b(oa.d(oaVar), 12);
            snsCardAdTagListView.requestLayout();
        }
        if (button != null && (button.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) button.getLayoutParams()).topMargin = is4.a.b(oa.d(oaVar), 12);
            button.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$5");
    }
}
