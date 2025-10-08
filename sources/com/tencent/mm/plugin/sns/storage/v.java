package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes3.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public String f156409a;

    public static v a(Map map, String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$FloatWebViewInfo");
        int i16 = 0;
        while (true) {
            SnsMethodCalculate.markStartTimeMs("getValueKey", "com.tencent.mm.plugin.sns.storage.ADXml$FloatWebViewInfo");
            if (i16 == 0) {
                SnsMethodCalculate.markEndTimeMs("getValueKey", "com.tencent.mm.plugin.sns.storage.ADXml$FloatWebViewInfo");
                str2 = str;
            } else {
                str2 = str + i16;
                SnsMethodCalculate.markEndTimeMs("getValueKey", "com.tencent.mm.plugin.sns.storage.ADXml$FloatWebViewInfo");
            }
            String str3 = (String) map.get(str2 + ".type");
            if (TextUtils.isEmpty(str3)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$FloatWebViewInfo");
                return null;
            }
            if (x8.D1(str3, 0) == 136) {
                v vVar = new v();
                vVar.f156409a = (String) map.get(str2 + ".webViewUrl");
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$FloatWebViewInfo");
                return vVar;
            }
            i16++;
        }
    }
}
