package com.tencent.mm.plugin.sns.ui;

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class z9 extends com.tencent.mm.plugin.sns.ui.widget.ad.v0 {
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.widget.l C;
    public final /* synthetic */ oa D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(oa oaVar, View view, Context context, String str, androidx.lifecycle.y yVar, View view2, com.tencent.mm.plugin.sns.ui.widget.l lVar) {
        super(view, context, str, yVar, view2);
        this.D = oaVar;
        this.C = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.ad.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(com.tencent.mm.plugin.sns.storage.SnsInfo r7) {
        /*
            r6 = this;
            java.lang.String r0 = "isComponentExist"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r2)
            if (r7 == 0) goto L17
            com.tencent.mm.plugin.sns.storage.ADXml r7 = r7.getAdXml()
            if (r7 == 0) goto L17
            com.tencent.mm.plugin.sns.storage.o0 r7 = r7.adMultiProductsInfo
            goto L18
        L17:
            r7 = 0
        L18:
            if (r7 == 0) goto L4c
            android.content.Context r3 = r6.f161199p
            boolean r3 = pw3.l0.S(r3)
            if (r3 != 0) goto L4c
            java.util.List r3 = r7.a()
            boolean r3 = r3.isEmpty()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 == 0) goto L4c
            java.util.List r3 = r7.a()
            int r3 = r3.size()
            if (r3 > r4) goto L4d
            java.lang.String r3 = "getProductDesc"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            java.lang.String r7 = r7.f156349a
            boolean r7 = wk5.n0.K(r7)
            r7 = r7 ^ r4
            if (r7 == 0) goto L4c
            goto L4d
        L4c:
            r4 = 0
        L4d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.z9.N(com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        kotlin.jvm.internal.o.g(model, "model");
        ViewGroup viewGroupK = K();
        if (viewGroupK == null) {
            com.tencent.mm.sdk.platformtools.m2.e(j(), "multiView is null!", null);
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        } else {
            viewGroupK.setClipChildren(false);
            if (J() == 1) {
                com.tencent.mm.plugin.sns.storage.o0 o0Var = model.getAdXml().adMultiProductsInfo;
                o0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getProductDesc", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo");
                SnsMethodCalculate.markEndTimeMs("getProductDesc", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo");
                String str = o0Var.f156349a;
                if (!TextUtils.isEmpty(str)) {
                    SpannableString spannableStringSa = com.tencent.mm.smiley.w1.ga().sa(str, true);
                    TextView textViewL = L();
                    if (textViewL != null) {
                        textViewL.setText(spannableStringSa);
                    }
                }
                TextView textViewL2 = L();
                if (textViewL2 != null) {
                    textViewL2.setVisibility(0);
                }
            } else {
                TextView textViewL3 = L();
                if (textViewL3 != null) {
                    textViewL3.setVisibility(8);
                }
            }
            c(new com.tencent.mm.plugin.sns.ui.widget.ad.e(this, model));
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        }
        String str2 = model.getAdXml().adCardTitle;
        String str3 = model.getAdXml().adCardDesc;
        TextView textViewC = C();
        oa oaVar = this.D;
        if (textViewC != null && B() != null && A() != null && K() != null) {
            TextView textViewC2 = C();
            TextView textViewB = B();
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oaVar.t(str2, str3, textViewC2, textViewB);
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            A().setOnClickListener(new y9(this, oa.i(oaVar)));
            oa.j(oaVar, A());
            oa.c(oaVar, model);
            View viewH = oa.h(oaVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$7", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$7", "bindComponentModel", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            K().setVisibility(0);
        }
        try {
            if (oa.e(oaVar) != null && oa.d(oaVar) != null) {
                ViewGroup viewGroup = (ViewGroup) oa.e(oaVar).findViewById(R.id.kmv);
                View viewFindViewById = oa.e(oaVar).findViewById(R.id.jdk);
                ViewGroup viewGroup2 = (ViewGroup) oa.e(oaVar).findViewById(R.id.f39188eu);
                View viewFindViewById2 = oa.e(oaVar).findViewById(R.id.b7k);
                viewGroup.setClipToPadding(false);
                viewGroup.setClipChildren(false);
                if (viewGroup.getParent() instanceof ViewGroup) {
                    ((ViewGroup) viewGroup.getParent()).setClipChildren(false);
                }
                viewGroup2.setClipChildren(false);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                }
                viewGroup.setPadding(0, 0, 0, 0);
                viewGroup.requestLayout();
                viewFindViewById.requestLayout();
                if (viewFindViewById2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams()).bottomMargin = is4.a.b(oa.d(oaVar), 16);
                    ((ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams()).topMargin = 0;
                    viewFindViewById2.requestLayout();
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "adMultiProductComponent bind error", e16);
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public /* bridge */ /* synthetic */ boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
        boolean zN = N((SnsInfo) obj);
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
        return zN;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        String strJ = j();
        StringBuilder sb6 = new StringBuilder("resetComponentState ");
        SnsInfo snsInfo = (SnsInfo) i();
        sb6.append(snsInfo != null ? snsInfo.getSnsId() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "resetComponentState() called", null);
        com.tencent.mm.plugin.sns.ui.widget.l lVar = this.C;
        oa oaVar = this.D;
        if (!lVar.n(oa.l(oaVar))) {
            oa.j(oaVar, (Button) oa.h(oaVar).findViewById(R.id.f39186es));
            View viewH = oa.h(oaVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$7", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl$7", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (K() != null) {
            K().setVisibility(8);
        }
        try {
            if (oa.e(oaVar) != null && oa.d(oaVar) != null) {
                ViewGroup viewGroup = (ViewGroup) oa.e(oaVar).findViewById(R.id.kmv);
                View viewFindViewById = oa.e(oaVar).findViewById(R.id.jdk);
                ViewGroup viewGroup2 = (ViewGroup) oa.e(oaVar).findViewById(R.id.f39188eu);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = is4.a.h(oa.d(oaVar), R.dimen.f36735j3);
                }
                if (viewGroup.getParent() instanceof ViewGroup) {
                    ((ViewGroup) viewGroup.getParent()).setClipChildren(true);
                }
                viewGroup.setClipToPadding(true);
                viewGroup.setClipChildren(true);
                viewGroup2.setClipChildren(true);
                viewGroup.setPadding(0, 0, 0, is4.a.b(oa.d(oaVar), 16));
                viewGroup.requestLayout();
                viewFindViewById.requestLayout();
                View viewFindViewById2 = oa.e(oaVar).findViewById(R.id.b7k);
                if (viewFindViewById2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    int iB = is4.a.b(oa.d(oaVar), 12);
                    ((ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams()).bottomMargin = 0;
                    ((ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams()).topMargin = iB;
                    viewFindViewById2.requestLayout();
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl." + j(), "adMultiProductComponent resetComponentState error", e16);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$7");
    }
}
