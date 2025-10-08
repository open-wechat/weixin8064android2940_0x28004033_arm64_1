package eg5;

import com.tencent.mm.plugin.appbrand.ui.ec;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.a3;

/* loaded from: classes6.dex */
public class c0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        c cVar = a3.f204198c;
        if (cVar != null) {
            ((ec) cVar).getClass();
            m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onUpdateStart", null);
        }
    }
}
