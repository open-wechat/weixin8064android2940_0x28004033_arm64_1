package cm4;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f25328d;

    public l(m mVar) {
        this.f25328d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f25328d;
        if (mVar.f25330e == null) {
            mVar.f25330e = new com.tencent.mm.plugin.wepkg.utils.g();
        }
        com.tencent.mm.plugin.wepkg.utils.g gVar = mVar.f25330e;
        gVar.getClass();
        m2.j("MicroMsg.Wepkg.WepkgListener", "wepkg start listen", null);
        gVar.f178278c.alive();
        gVar.f178277b.alive();
        if (em4.q.f222164a == null) {
            em4.q.f222164a = new em4.p(null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            a3.f181960a.registerReceiver(em4.q.f222164a, intentFilter);
        } catch (Exception unused) {
        }
        m2.j("MicroMsg.Wepkg.WepkgAutoDownloader", "WepkgAutoDownloader startListen", null);
        gVar.f178276a.alive();
        Context context = a3.f181960a;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("we_pkg_sp", 4);
            if (sharedPreferences == null) {
                m2.e("MicroMsg.Wepkg.WepkgListener", "sp is null", null);
                return;
            }
            if (sharedPreferences.getBoolean("disable_we_pkg", false)) {
                m2.j("MicroMsg.Wepkg.WepkgListener", "enable wepkg", null);
                sharedPreferences.edit().putBoolean("disable_we_pkg", false).commit();
            }
            sharedPreferences.edit().putInt("white_screen_times", 0).commit();
        } catch (Exception e16) {
            m2.e("MicroMsg.Wepkg.WepkgListener", e16.getMessage(), null);
        }
    }
}
