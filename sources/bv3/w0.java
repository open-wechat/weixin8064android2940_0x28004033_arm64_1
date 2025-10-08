package bv3;

import android.content.Context;
import android.view.WindowManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final w0 f18353a = new w0();

    public final void a(Context context) {
        SnsMethodCalculate.markStartTimeMs("reportInternal", "com.tencent.mm.plugin.sns.ad.utils.UIInfoReporter");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("reportInternal", "com.tencent.mm.plugin.sns.ad.utils.UIInfoReporter");
            return;
        }
        float f16 = context.getResources().getDisplayMetrics().density;
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        pw3.d0.b("ad_common_ui_info_report", "0", 0, 0, "screenWidth=" + windowManager.getDefaultDisplay().getWidth() + "|screenHeight=" + windowManager.getDefaultDisplay().getHeight() + "|density=" + f16 + "|textScaleSize=" + is4.a.q(context) + "|isDark=" + oj.C());
        SnsMethodCalculate.markEndTimeMs("reportInternal", "com.tencent.mm.plugin.sns.ad.utils.UIInfoReporter");
    }
}
