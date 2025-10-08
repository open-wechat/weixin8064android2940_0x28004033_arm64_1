package ih4;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f270111d;

    /* renamed from: e */
    public final /* synthetic */ String f270112e;

    /* renamed from: f */
    public final /* synthetic */ int f270113f;

    public k(String str, String str2, int i16) {
        this.f270111d = str;
        this.f270112e = str2;
        this.f270113f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f270111d;
        try {
            boolean zK = w6.k(str);
            int i16 = this.f270113f;
            String appId = this.f270112e;
            if (zK) {
                h8 h8Var = new h8(str);
                h8Var.a();
                int iB = com.tencent.mm.plugin.webview.webcompt.a.b(h8Var);
                kotlin.jvm.internal.o.g(appId, "appId");
                g0.INSTANCE.c(20780, appId, 0, Integer.valueOf(iB), 0, Integer.valueOf(i16), 1);
            } else {
                kotlin.jvm.internal.o.g(appId, "appId");
                g0.INSTANCE.c(20780, appId, 0, 0, 3, Integer.valueOf(i16), 1);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebCanvasStorageLogic", e16, "readPkgVersionAndReport exception", new Object[0]);
        }
    }
}
