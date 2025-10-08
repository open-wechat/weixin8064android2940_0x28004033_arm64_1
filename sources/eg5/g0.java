package eg5;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandXWebDownloadProxyUI;
import com.tencent.mm.plugin.appbrand.ui.ec;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.a3;

/* loaded from: classes6.dex */
public class g0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        c cVar = a3.f204198c;
        if (cVar != null) {
            ec ecVar = (ec) cVar;
            ecVar.getClass();
            m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onUpdateCompleted", null);
            AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = ecVar.f84463b;
            appBrandXWebDownloadProxyUI.f84260e = null;
            a3.f204198c = null;
            appBrandXWebDownloadProxyUI.setResult(-1, new Intent());
            appBrandXWebDownloadProxyUI.finish();
        }
    }
}
