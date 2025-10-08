package ti1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

@cv4.b
/* loaded from: classes6.dex */
public class h extends bv4.w implements sj1.r {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f364696d = new HashMap();

    public String aa(String str) {
        Uri uri;
        if (str == null || str.isEmpty()) {
            m2.e("MicroMsg.BizTimeLineServices", "getBizInfoKey url null", null);
            return "";
        }
        try {
            if (x8.K0(str) || (uri = Uri.parse(str)) == null) {
                return "";
            }
            String queryParameter = uri.getQueryParameter("__biz");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("mid");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            String queryParameter3 = uri.getQueryParameter("idx");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            return queryParameter + "_" + queryParameter2 + "_" + queryParameter3;
        } catch (Exception e16) {
            m2.e("MicroMsg.BizTimeLineServices", "getBizInfoKey err: " + e16.getMessage(), null);
            return "";
        }
    }
}
