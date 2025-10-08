package m04;

import android.view.View;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public abstract class r0 {
    public static final void a(l1 l1Var, View view, ArrayList imageQBarDataList) {
        SnsMethodCalculate.markStartTimeMs("addImageScanQRCode", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
        kotlin.jvm.internal.o.g(l1Var, "<this>");
        kotlin.jvm.internal.o.g(imageQBarDataList, "imageQBarDataList");
        if (x8.L0(imageQBarDataList)) {
            SnsMethodCalculate.markEndTimeMs("addImageScanQRCode", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
            return;
        }
        l1Var.d().f198465o = new o0(l1Var, imageQBarDataList, view);
        SnsMethodCalculate.markEndTimeMs("addImageScanQRCode", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
    }

    public static final ImageQBarDataBean b(l1 l1Var, View view, ArrayList imageQBarDataList) {
        SnsMethodCalculate.markStartTimeMs("getQBarDataOnCurrentDisplay", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
        kotlin.jvm.internal.o.g(l1Var, "<this>");
        kotlin.jvm.internal.o.g(imageQBarDataList, "imageQBarDataList");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("getQBarDataOnCurrentDisplay", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
            return null;
        }
        ArrayList arrayList = (ArrayList) com.tencent.mm.plugin.scanner.b0.a(l1Var.c(), view, imageQBarDataList, 0).f319907d;
        ImageQBarDataBean imageQBarDataBean = arrayList.size() == 1 ? (ImageQBarDataBean) arrayList.get(0) : null;
        SnsMethodCalculate.markEndTimeMs("getQBarDataOnCurrentDisplay", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
        return imageQBarDataBean;
    }
}
