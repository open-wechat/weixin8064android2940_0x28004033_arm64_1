package h91;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.AppBrand404PageUI;

/* loaded from: classes6.dex */
public class f extends d {
    @Override // h91.d
    public void c(String str, Uri uri, int i16, Bundle bundle, c cVar) {
        int iOrdinal = cVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                AppBrand404PageUI.K6(R.string.ld);
                return;
            }
            if (iOrdinal == 2) {
                AppBrand404PageUI.K6(R.string.ld);
            } else if (iOrdinal != 3) {
                AppBrand404PageUI.K6(R.string.ld);
            } else {
                AppBrand404PageUI.K6(R.string.ld);
            }
        }
    }
}
