package qw3;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import java.util.Set;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f340674a;

    /* renamed from: b, reason: collision with root package name */
    public final String f340675b;

    /* renamed from: c, reason: collision with root package name */
    public final String f340676c;

    /* renamed from: d, reason: collision with root package name */
    public final String f340677d;

    public b(String str, String str2, String str3, String str4) {
        this.f340674a = str;
        this.f340675b = str2;
        this.f340676c = str3;
        this.f340677d = str4;
    }

    public final Intent a() {
        Uri uriBuild;
        String queryParameter;
        SnsMethodCalculate.markStartTimeMs("parseIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketIntentNode");
        String str = this.f340674a;
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parseIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketIntentNode");
            return null;
        }
        Intent intent = new Intent();
        String queryParameter2 = this.f340676c;
        if (TextUtils.isEmpty(queryParameter2)) {
            uriBuild = Uri.parse(str);
            queryParameter2 = uriBuild.getQueryParameter(d4.COL_ID);
            if (TextUtils.isEmpty(queryParameter2)) {
                SnsMethodCalculate.markEndTimeMs("parseIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketIntentNode");
                return null;
            }
        } else {
            SnsMethodCalculate.markStartTimeMs("estimateUri", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketIntentNode");
            uriBuild = Uri.parse(str);
            if (!TextUtils.isEmpty(queryParameter2)) {
                Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
                if (queryParameterNames == null || queryParameterNames.isEmpty() || !queryParameterNames.contains(d4.COL_ID)) {
                    uriBuild = uriBuild.buildUpon().appendQueryParameter(d4.COL_ID, queryParameter2).build();
                } else if (!queryParameter2.equals(uriBuild.getQueryParameter(d4.COL_ID))) {
                    Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
                    for (String str2 : queryParameterNames) {
                        if (d4.COL_ID.equals(str2)) {
                            builderClearQuery.appendQueryParameter(d4.COL_ID, queryParameter2);
                        } else if (str2 != null && (queryParameter = uriBuild.getQueryParameter(str2)) != null) {
                            builderClearQuery.appendQueryParameter(str2, queryParameter);
                        }
                    }
                    uriBuild = builderClearQuery.build();
                }
            }
            SnsMethodCalculate.markEndTimeMs("estimateUri", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketIntentNode");
        }
        intent.putExtra("target_app_id", queryParameter2);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uriBuild);
        String str3 = this.f340675b;
        if (!TextUtils.isEmpty(str3)) {
            intent.setPackage(str3);
        }
        String str4 = this.f340677d;
        if (!TextUtils.isEmpty(str4)) {
            intent.putExtra("market_app_name", str4);
        }
        SnsMethodCalculate.markEndTimeMs("parseIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketIntentNode");
        return intent;
    }
}
