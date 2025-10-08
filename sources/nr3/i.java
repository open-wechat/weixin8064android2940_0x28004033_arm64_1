package nr3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.nk;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static float f313678b;

    /* renamed from: c, reason: collision with root package name */
    public static float f313679c;

    /* renamed from: a, reason: collision with root package name */
    public static final i f313677a = new i();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f313680d = new HashMap();

    public static final void b(Context context) {
        SnsMethodCalculate.markStartTimeMs("recordScreenWidthHeight", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        if (context == null || f313678b > 0.0f || f313679c > 0.0f) {
            SnsMethodCalculate.markEndTimeMs("recordScreenWidthHeight", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
            return;
        }
        f313678b = nk.b(context).x;
        f313679c = nk.b(context).y;
        com.tencent.mm.sdk.platformtools.m2.j("AdClickCoordinateHelper", "record screen height = " + f313679c + ", screen width = " + f313678b, null);
        SnsMethodCalculate.markEndTimeMs("recordScreenWidthHeight", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
    }

    public final float a(View view) {
        SnsMethodCalculate.markStartTimeMs("getCoordinateY", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        SnsMethodCalculate.markStartTimeMs("getCoordinate", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        view.getLocationOnScreen(new int[2]);
        Float fValueOf = Float.valueOf(r3[1]);
        SnsMethodCalculate.markEndTimeMs("getCoordinate", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        float fFloatValue = fValueOf.floatValue();
        SnsMethodCalculate.markEndTimeMs("getCoordinateY", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
        return fFloatValue;
    }
}
