package pw3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class m0 {
    public static final void a(int i16, int i17, int i18, boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("idKey", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        m2.j("SnsAdUtilKt", "idkey, id=" + i16 + ". key=" + i17 + ", count=" + i18 + ", reportKv=" + z16, null);
        if (i18 <= 0) {
            SnsMethodCalculate.markEndTimeMs("idKey", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
            return;
        }
        ql3.f.INSTANCE.t(i16, i17, i18);
        if (z16) {
            d0.b("ad_common_id_key", str == null ? "" : str, i16, i17, String.valueOf(i18));
        }
        SnsMethodCalculate.markEndTimeMs("idKey", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
    }

    public static final void b(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("idKeyAndKv", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        a(i16, i17, 1, true, "");
        SnsMethodCalculate.markEndTimeMs("idKeyAndKv", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
    }

    public static final boolean c(Context context) {
        SnsMethodCalculate.markStartTimeMs("isActivityFinishing", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean z16 = true;
        if (activity == null) {
            SnsMethodCalculate.markEndTimeMs("isActivityFinishing", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
            return true;
        }
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isActivityFinishing", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        return z16;
    }

    public static final boolean d(String str) {
        SnsMethodCalculate.markStartTimeMs("isValidAdCanvasXmlFormat", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        boolean z16 = true;
        if (l0.l0(iw1.c0.clicfg_ad_check_msg_canvas_xml, 1) == 1) {
            SnsMethodCalculate.markStartTimeMs("isValidCanvasXmlFormat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            if (x8.K0(str)) {
                SnsMethodCalculate.markEndTimeMs("isValidCanvasXmlFormat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 22);
                try {
                    Map mapC = da.c(str, "adCanvasInfo", null);
                    if (mapC != null && mapC.size() > 0) {
                        str.length();
                        SnsMethodCalculate.markEndTimeMs("isValidCanvasXmlFormat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    }
                } catch (Throwable th6) {
                    m2.e("AdLandingPagesParseHelper", "isValidAdCanvasXmlFormat, exp=" + th6, null);
                }
                m2.e("AdLandingPagesParseHelper", "isValidAdCanvasXmlFormat, len=" + str.length() + ", xml=" + str, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 23);
                SnsMethodCalculate.markEndTimeMs("isValidCanvasXmlFormat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            }
            z16 = false;
        } else {
            if (str == null || str.length() == 0) {
                z16 = false;
            }
        }
        m2.j("SnsAdUtilKt", "isValidAdCanvasXmlFormat, ret=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isValidAdCanvasXmlFormat", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        return z16;
    }

    public static final int e(String str, int i16) {
        int color;
        String string;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("parseColorStr", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        if (str != null) {
            try {
                string = wk5.n0.q0(str).toString();
            } catch (Throwable th6) {
                p.c("ad_dynamic_error", th6);
                m2.s("SnsAdUtilKt", "parse color from string failed, return default value!", null);
            }
            if (string != null) {
                if (wk5.i0.w(string, "#", false)) {
                    color = Color.parseColor(str);
                } else if (wk5.i0.w(string, "rgba", true)) {
                    CharSequence charSequenceQ0 = wk5.n0.q0(string.subSequence(4, string.length()));
                    if (charSequenceQ0.length() > 2) {
                        List listB0 = wk5.n0.b0(charSequenceQ0.subSequence(1, charSequenceQ0.length() - 1), new String[]{","}, false, 0, 6, null);
                        if (listB0.size() == 4) {
                            i17 = (((int) (Float.parseFloat(wk5.n0.q0((String) listB0.get(3)).toString()) * 255)) << 24) | (Integer.parseInt(wk5.n0.q0((String) listB0.get(0)).toString()) << 16) | (Integer.parseInt(wk5.n0.q0((String) listB0.get(1)).toString()) << 8);
                            i18 = Integer.parseInt(wk5.n0.q0((String) listB0.get(2)).toString());
                            color = i18 | i17;
                        }
                    }
                    color = i16;
                } else {
                    if (wk5.i0.w(string, "rgb", true)) {
                        CharSequence charSequenceQ02 = wk5.n0.q0(string.subSequence(3, string.length()));
                        if (charSequenceQ02.length() > 2) {
                            List listB02 = wk5.n0.b0(charSequenceQ02.subSequence(1, charSequenceQ02.length() - 1), new String[]{","}, false, 0, 6, null);
                            if (listB02.size() == 3) {
                                i17 = (Integer.parseInt(wk5.n0.q0((String) listB02.get(0)).toString()) << 16) | (-16777216) | (Integer.parseInt(wk5.n0.q0((String) listB02.get(1)).toString()) << 8);
                                i18 = Integer.parseInt(wk5.n0.q0((String) listB02.get(2)).toString());
                                color = i18 | i17;
                            }
                        }
                    }
                    color = i16;
                }
                SnsMethodCalculate.markEndTimeMs("parseColorStr", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
                return color;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parseColorStr", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        return i16;
    }
}
