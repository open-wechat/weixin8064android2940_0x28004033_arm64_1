package cm4;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f25342d;

    public v(w wVar) {
        this.f25342d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f25342d;
        try {
            m2.j("MicroMsg.Wepkg.WePkgPlugin", "load url from net", null);
            x xVar = wVar.f25343d;
            x xVar2 = wVar.f25343d;
            if (!xVar.f25348d) {
                xVar.f25361q = null;
            }
            boolean z16 = !x8.K0(xVar.f25361q);
            xVar2.getClass();
            m2.j("MicroMsg.Wepkg.WePkgPlugin", "reloadPage", null);
            if (xVar2.f25348d) {
                xVar2.f25348d = false;
                ((HashMap) s.f25336a).remove(xVar2.f25347c);
            }
            com.tencent.mm.plugin.wepkg.event.d dVar = xVar2.f25356l;
            if (dVar != null) {
                dVar.c();
            }
            xVar2.getClass();
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("we_pkg_sp", 4);
            int i16 = sharedPreferences != null ? sharedPreferences.getInt("white_screen_times", 0) : 0;
            if (i16 <= 1) {
                int i17 = i16 + 1;
                xVar2.getClass();
                SharedPreferences sharedPreferences2 = a3.f181960a.getSharedPreferences("we_pkg_sp", 4);
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putInt("white_screen_times", i17).commit();
                    return;
                }
                return;
            }
            WepkgVersion wepkgVersion = xVar2.f25350f;
            if (wepkgVersion != null) {
                if (z16) {
                    com.tencent.mm.plugin.wepkg.utils.a.c("whiteScreen", xVar2.f25345a, wepkgVersion.f178158d, wepkgVersion.f178160f, 1L, 0L, null);
                } else {
                    com.tencent.mm.plugin.wepkg.utils.a.c("whiteScreen", xVar2.f25345a, wepkgVersion.f178158d, wepkgVersion.f178160f, -1L, 0L, null);
                }
            }
            g0.INSTANCE.idkeyStat(859L, 13L, 1L, false);
            String str = xVar2.f25345a;
            Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
            String strA = ec0.i.a(str);
            ((HashMap) s.f25336a).remove(strA);
            com.tencent.mm.plugin.wepkg.model.i.c().e(strA, 1, 2);
            xVar2.getClass();
            SharedPreferences sharedPreferences3 = a3.f181960a.getSharedPreferences("we_pkg_sp", 4);
            if (sharedPreferences3 != null) {
                m2.j("MicroMsg.Wepkg.WePkgPlugin", "disableWePkg", null);
                sharedPreferences3.edit().putBoolean("disable_we_pkg", true).commit();
            }
            xVar2.a();
        } catch (Exception unused) {
        }
    }
}
