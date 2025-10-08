package rs4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.z2;
import gg5.w3;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class d1 implements w {
    public d1(b1 b1Var) {
        yn1.c cVar;
        com.tencent.mm.xwebutil.x0.c();
        synchronized (yn1.c.class) {
            if (yn1.c.f437909c == null) {
                yn1.c.f437909c = new yn1.c();
            }
            qn1.d.e();
            cVar = yn1.c.f437909c;
        }
        w3.f("WXFileDownloaderBridge", "setFileDownloaderProxy:" + cVar);
        xf5.c.f423208b = cVar;
    }

    @Override // rs4.w
    public boolean d() {
        boolean zL = z2.l();
        m2.j("MicroMsg.XWeb.MM.WCWebDownloadMgr", "isBusy = " + zL, null);
        return zL;
    }

    @Override // rs4.w
    public boolean e(Intent intent) {
        if (intent == null) {
            return false;
        }
        int intExtra = intent.getIntExtra("intent_extra_download_type", 4);
        m2.j("MicroMsg.XWeb.MM.WCWebDownloadMgr", "handleCommand, downloadType:%d [4:timer/5:notify/6:config/7:auto]", Integer.valueOf(intExtra));
        HashMap map = new HashMap();
        if (intExtra == 5) {
            map.put("UpdaterCheckType", "1");
        } else if (intExtra == 6) {
            map.put("UpdaterCheckType", "5");
        } else if (intExtra == 7) {
            map.put("UpdaterCheckType", "7");
        } else {
            map.put("UpdaterCheckType", "0");
        }
        z2.B(a3.f181960a, map);
        return true;
    }

    @Override // rs4.w
    public void g(boolean z16) {
    }

    @Override // rs4.w
    public void onDestroy() {
    }
}
