package h91;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.appbrand.ui.AppBrand404PageUI;

/* loaded from: classes6.dex */
public final class m extends d {
    @Override // h91.d
    public void c(String str, Uri uri, int i16, Bundle bundle, c cVar) {
        String queryParameter = uri == null ? "" : uri.getQueryParameter("appid");
        int iOrdinal = cVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                int i17 = 0;
                if (uri != null && uri.getBooleanQueryParameter("debug", false)) {
                    i17 = 1;
                }
                AppBrand404PageUI.K6(R.string.qi);
                s0.m(queryParameter, 2, i17 + 1);
                return;
            }
            if (iOrdinal == 2) {
                AppBrand404PageUI.K6(R.string.py);
                s0.m("", 4, 2);
            } else if (iOrdinal != 3) {
                AppBrand404PageUI.K6(R.string.ld);
            } else {
                AppBrand404PageUI.K6(R.string.px);
                s0.m("", 3, 2);
            }
        }
    }
}
