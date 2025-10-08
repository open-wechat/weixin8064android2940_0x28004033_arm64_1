package bv3;

import android.net.Uri;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f18359a = new x0();

    public final String a(String str, String str2) {
        String str3 = str;
        SnsMethodCalculate.markStartTimeMs("deleteUriQuery", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
        if (str3 == null || str2 == null) {
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markEndTimeMs("deleteUriQuery", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
            return str3;
        }
        Uri uri = Uri.parse(str);
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null || encodedQuery.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("deleteUriQuery", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
            return str3;
        }
        if (wk5.n0.A(encodedQuery, str2, false, 2, null)) {
            encodedQuery = wk5.i0.r(wk5.i0.t(encodedQuery, "&".concat(str2), "", false, 4, null), str2, "", false);
        }
        if (wk5.i0.x(encodedQuery, "&", false, 2, null)) {
            encodedQuery = wk5.i0.u(encodedQuery, "&", "", false);
        }
        String string = uri.buildUpon().clearQuery().encodedQuery(encodedQuery).build().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("UrlHelper", "uri=" + str3 + "  query=" + encodedQuery + "  finalUri=" + string, null);
        SnsMethodCalculate.markEndTimeMs("deleteUriQuery", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
        return string;
    }
}
