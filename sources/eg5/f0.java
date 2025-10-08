package eg5;

import com.tencent.mm.plugin.appbrand.ui.dc;
import com.tencent.mm.plugin.appbrand.ui.ec;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.xweb.a3;

/* loaded from: classes6.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f221250d;

    public f0(int i16) {
        this.f221250d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = a3.f204198c;
        if (cVar != null) {
            ec ecVar = (ec) cVar;
            if (ecVar.f84462a) {
                int i16 = this.f221250d;
                m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onDownloadProgress, percent = %d", Integer.valueOf(i16));
                if (ecVar.f84463b.f84261f != null) {
                    x3.h(new dc(ecVar, i16));
                }
            }
        }
    }
}
