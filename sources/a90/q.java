package a90;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

@cv4.b(dependencies = {xc3.j.class})
/* loaded from: classes8.dex */
public class q extends bv4.w {
    public static void aa() {
        yo3.l lVar = yo3.l.INSTANCE;
        if (lVar.b5(3, 86400000L) || (!xc3.r.INSTANCE.kd() && lVar.b5(10, 21600000L))) {
            m2.j("MicroMsg.PSIR", "[+] req task posted.", null);
            if (com.tencent.mm.sdk.platformtools.a0.f181955j && com.tencent.mm.sdk.platformtools.a0.f181954i && a3.f181960a.getSharedPreferences(a3.e(), 0).getBoolean("gprs_alert", true)) {
                m2.j("MicroMsg.PSIR", "CTA alert is not checked Return here.", null);
                return;
            }
            ((t0) t0.f344539d).h(new p(), "SIRWorker");
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
    }
}
