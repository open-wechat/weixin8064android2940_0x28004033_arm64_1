package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class y2 implements com.tencent.mm.plugin.scanner.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f161714a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f161715b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FlipView f161716c;

    public y2(FlipView flipView, SnsInfo snsInfo, String str) {
        this.f161716c = flipView;
        this.f161714a = snsInfo;
        this.f161715b = str;
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        SnsMethodCalculate.markStartTimeMs("showMultiCodeView", "com.tencent.mm.plugin.sns.ui.FlipView$3");
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        FlipView flipView = this.f161716c;
        c0Var.d(flipView.H.longValue(), flipView.A.size(), arrayList.size(), 1, "");
        boolean z16 = true;
        if (arrayList.size() > 1) {
            c0Var.b(flipView.H.longValue(), 11, arrayList3, null, flipView.I.longValue(), 1, 6);
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.FlipView");
        f3 f3Var = flipView.G;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.FlipView");
        String str = this.f161715b;
        SnsInfo snsInfo = this.f161714a;
        if (f3Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.FlipView");
            f3 f3Var2 = flipView.G;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.FlipView");
            he heVar = (he) f3Var2;
            heVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onMultiCodeViewShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2");
            SnsBaseGalleryUI snsBaseGalleryUI = heVar.f158688a;
            MultiCodeMaskView multiCodeMaskView = snsBaseGalleryUI.f157066u;
            if (multiCodeMaskView != null) {
                SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
                if (snsInfoFlip != null) {
                    multiCodeMaskView.c(6, arrayList3, arrayList, arrayList2, snsInfoFlip.getMeasuredHeight());
                } else {
                    multiCodeMaskView.c(6, arrayList3, arrayList, arrayList2, multiCodeMaskView.getRootView().getMeasuredHeight());
                }
                snsBaseGalleryUI.f157066u.setMMultiCodeMaskViewListener(new ge(heVar, snsInfo, str));
                SnsMethodCalculate.markEndTimeMs("onMultiCodeViewShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2");
            } else {
                SnsMethodCalculate.markEndTimeMs("onMultiCodeViewShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2");
                z16 = false;
            }
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("showMultiCodeView", "com.tencent.mm.plugin.sns.ui.FlipView$3");
                return;
            }
        }
        if (arrayList2.isEmpty()) {
            flipView.g((ImageQBarDataBean) flipView.A.get(0), snsInfo, str);
        } else {
            flipView.g((ImageQBarDataBean) arrayList2.get(0), snsInfo, str);
        }
        SnsMethodCalculate.markEndTimeMs("showMultiCodeView", "com.tencent.mm.plugin.sns.ui.FlipView$3");
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void b(ImageQBarDataBean imageQBarDataBean, ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("handleOutsideCode", "com.tencent.mm.plugin.sns.ui.FlipView$3");
        SnsInfo snsInfo = this.f161714a;
        String str = this.f161715b;
        FlipView flipView = this.f161716c;
        flipView.g(imageQBarDataBean, snsInfo, str);
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        c0Var.d(flipView.H.longValue(), arrayList.size(), 0, 1, "");
        c0Var.b(flipView.H.longValue(), 1, arrayList, imageQBarDataBean, flipView.I.longValue(), 1, 6);
        SnsMethodCalculate.markEndTimeMs("handleOutsideCode", "com.tencent.mm.plugin.sns.ui.FlipView$3");
    }
}
