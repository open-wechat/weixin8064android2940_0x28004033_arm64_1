package com.tencent.mm.plugin.sns.model;

import android.os.Looper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class f6 {

    /* renamed from: a */
    public static final Map f154405a = new HashMap();

    public static String a(q84 q84Var, String str) {
        SnsMethodCalculate.markStartTimeMs("buildCdnSightDownloadFileName", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        String str2 = pw3.x0.T(q84Var) + str;
        SnsMethodCalculate.markEndTimeMs("buildCdnSightDownloadFileName", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        return str2;
    }

    public static String b(String str, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("buildCdnSightDownloadSavePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        String strI = d7.i(str, q84Var);
        if (x8.K0(strI)) {
            StringBuilder sb6 = new StringBuilder();
            String str2 = q84Var.f408099d;
            SnsMethodCalculate.markStartTimeMs("buildCdnSightDownloadDirName", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
            String strD = d(l4.ga(), str2);
            SnsMethodCalculate.markEndTimeMs("buildCdnSightDownloadDirName", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
            sb6.append(strD);
            sb6.append(a(q84Var, ""));
            strI = sb6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("buildCdnSightDownloadSavePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        return strI;
    }

    public static String c(String str) {
        SnsMethodCalculate.markStartTimeMs("getImageFilePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        String strD = d(l4.ga(), str);
        com.tencent.mm.vfs.w6.v(strD);
        String str2 = strD + str + "image_bg_";
        SnsMethodCalculate.markEndTimeMs("getImageFilePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        return str2;
    }

    public static String d(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getMediaFilePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        if (str == null || str2 == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaFilePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
            return "";
        }
        boolean zEquals = Looper.getMainLooper().equals(Looper.myLooper());
        Map map = f154405a;
        if (zEquals) {
            if (((HashMap) map).containsKey(str.concat(str2))) {
                String str3 = (String) ((HashMap) map).get(str.concat(str2));
                if (!x8.K0(str3)) {
                    SnsMethodCalculate.markEndTimeMs("getMediaFilePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
                    return str3;
                }
            }
        }
        String strG = rj.k.g(str2.getBytes());
        StringBuffer stringBuffer = new StringBuffer(str);
        if (strG.length() >= 1) {
            stringBuffer.append(strG.charAt(0));
            stringBuffer.append("/");
        }
        if (strG.length() >= 2) {
            stringBuffer.append(strG.charAt(1));
            stringBuffer.append("/");
        }
        if (zEquals) {
            ((HashMap) map).put(str.concat(str2), stringBuffer.toString());
        }
        String string = stringBuffer.toString();
        SnsMethodCalculate.markEndTimeMs("getMediaFilePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        return string;
    }
}
