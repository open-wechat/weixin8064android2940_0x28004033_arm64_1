package em4;

import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes6.dex */
public class o implements Runnable {
    public o(p pVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (q.class) {
            if (j1.a() && !rg0.m.s()) {
                int i16 = w4.i(a3.f181960a);
                if (i16 == q.f222165b) {
                    return;
                }
                q.f222165b = i16;
                m2.j("MicroMsg.Wepkg.WepkgAutoDownloader", "onNetStateChange, netState = " + i16, null);
                if (i16 == 0) {
                    boolean zA = com.tencent.mm.plugin.game.commlib.i.a();
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_WEPKG_CHECK_DOWNLOAD_TIME_LONG;
                    boolean z16 = x8.H1(Long.valueOf(x8.r1((Long) r2VarD.m(y2Var, 0L))).longValue()) > 1800;
                    if (!z16) {
                        m2.j("MicroMsg.Wepkg.WepkgAutoDownloader", "dont auto download in wifi, because from the last time is not enough for %s s", 1800L);
                    }
                    if (!zA && z16) {
                        j1.u().d().x(y2Var, Long.valueOf(x8.i1()));
                        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
                        wepkgNotifyEvent.f52338g.f214538a = 0;
                        wepkgNotifyEvent.e();
                    }
                } else {
                    d.a().b();
                }
                return;
            }
            m2.e("MicroMsg.Wepkg.WepkgAutoDownloader", "acc has not ready", null);
        }
    }
}
