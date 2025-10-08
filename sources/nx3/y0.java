package nx3;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class y0 {

    /* renamed from: a, reason: collision with root package name */
    public String f315241a;

    /* renamed from: b, reason: collision with root package name */
    public float f315242b;

    /* renamed from: c, reason: collision with root package name */
    public float f315243c;

    /* renamed from: d, reason: collision with root package name */
    public String f315244d;

    /* renamed from: e, reason: collision with root package name */
    public float f315245e;

    public static void a(View view, y0 y0Var, float f16) {
        GradientDrawable gradientDrawable;
        int color;
        int color2;
        SnsMethodCalculate.markStartTimeMs("handleBgColorAndCornerWithAlpha", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.BorderCornerBgInfo");
        try {
            String str = y0Var.f315241a;
            String str2 = y0Var.f315244d;
            float f17 = y0Var.f315242b;
            float f18 = y0Var.f315243c;
            if (x8.K0(str) || f17 <= 0.0f) {
                gradientDrawable = null;
            } else {
                try {
                    color2 = Color.parseColor(str);
                } catch (Exception e16) {
                    m2.e("BorderCornerBgInfo", c4.c(e16), null);
                    color2 = 0;
                }
                gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setStroke((int) f17, color2);
            }
            if (!x8.K0(str2)) {
                try {
                    color = Color.parseColor(str2);
                } catch (Exception e17) {
                    m2.e("BorderCornerBgInfo", c4.c(e17), null);
                    color = 0;
                }
                if (gradientDrawable == null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(0);
                    gradientDrawable = gradientDrawable2;
                }
                gradientDrawable.setColor(color);
            }
            if (gradientDrawable != null) {
                gradientDrawable.setAlpha((int) (f16 * 255.0f));
            }
            if (gradientDrawable != null && f18 > 0.0f) {
                gradientDrawable.setCornerRadius(f18);
            }
            if (gradientDrawable != null) {
                view.setClipToOutline(true);
                view.setBackgroundDrawable(gradientDrawable);
            }
        } catch (Throwable unused) {
            m2.e("BorderCornerBgInfo", "", null);
        }
        SnsMethodCalculate.markEndTimeMs("handleBgColorAndCornerWithAlpha", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.BorderCornerBgInfo");
    }

    public static y0 b(Map map, String str, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.BorderCornerBgInfo");
        y0 y0Var = new y0();
        String str2 = (String) map.get(str + ".borderColor");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        y0Var.f315241a = str2;
        y0Var.f315242b = mx3.z0.o(x8.A1((String) map.get(str + ".borderSize")), i16, i17, i18);
        y0Var.f315243c = mx3.z0.o(x8.A1((String) map.get(str + ".cornerRadius")), i16, i17, i18);
        String str3 = (String) map.get(str + ".bgColor");
        if (str3 == null) {
            str3 = "";
        }
        y0Var.f315244d = str3;
        if (map.containsKey(str + ".bgColorAlpha")) {
            String str4 = (String) map.get(str + ".bgColorAlpha");
            y0Var.f315245e = x8.B1(str4 != null ? str4 : "");
        }
        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.BorderCornerBgInfo");
        return y0Var;
    }
}
