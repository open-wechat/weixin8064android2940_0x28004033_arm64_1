package f31;

import android.content.res.Resources;
import android.os.SystemClock;
import com.tencent.cso.CsoLoader;
import com.tencent.luggage.sdk.jsapi.component.service.s1;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import d31.l;
import eo.d0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class a implements hg.c {
    @Override // hg.c
    public String a(String str) {
        int i16 = MagicBrush.f30025p;
        return str.equals("mmbox2d") ? s1.a("libmmbox2d_v8_13_2") : str.equals("mmphysx") ? s1.a("libmmphysx_v8_13_2") : d0.g(str);
    }

    @Override // hg.c
    public void loadLibrary(String str) throws Resources.NotFoundException {
        String str2 = z.f182616a;
        boolean z16 = true;
        if (vs4.c.a() && "magicbrush".equals(str) && ((Boolean) l.i("localso").e()).booleanValue()) {
            if (e.f225759a) {
                m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "load custom local so libName: %s, skip", "magicbrush");
                return;
            }
            e.f225759a = true;
            try {
                m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "load custom local so libName: %s", "magicbrush");
                CsoLoader.g(e.a("libmagicbrush.so", "/sdcard/magicbrush/libmagicbrush.so").o());
            } catch (Exception e16) {
                m2.n("MicroMsg.WAGame.MBLoadDelegateRegistryWC", e16, "load local so failed", new Object[0]);
                z16 = false;
            }
            co.a.makeText(a3.f181960a, z16 ? "local so succeed: magicbrush" : "local so failed: magicbrush", 0).show();
            return;
        }
        try {
            m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "loadLibrary libName:%s", str);
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i16 = MagicBrush.f30025p;
            if (str.equals("mmbox2d")) {
                String strA = s1.a("libmmbox2d_v8_13_2");
                if (strA == null) {
                    m2.e("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "libmmbox2d.so path is null", null);
                    return;
                } else {
                    m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "load libmmbox2d.so by path: %s", strA);
                    CsoLoader.h(strA);
                }
            } else if (str.equals("mmphysx")) {
                if (s1.a("libmmphysx_v8_13_2") == null) {
                    m2.e("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "libmmphysx.so path is null, try download it here", null);
                    s1.f29035a.b("libmmphysx_v8_13_2", 10000L, "ilinkres_ae0cf48a");
                }
                String strA2 = s1.a("libmmphysx_v8_13_2");
                if (strA2 != null) {
                    m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "load libmmphysx.so by path: %s", strA2);
                    CsoLoader.h(strA2);
                } else {
                    m2.e("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "fail to download libmmphysx.so", null);
                    r31.f.a(a3.f181960a);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/game/handler/MBLoadDelegateRegistryWC", "loadSoImpl", "(Ljava/lang/String;Ljava/lang/ClassLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/game/handler/MBLoadDelegateRegistryWC", "loadSoImpl", "(Ljava/lang/String;Ljava/lang/ClassLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            }
            m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "hy: loading library %s using %d ms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        } catch (UnsatisfiedLinkError e17) {
            m2.n("MicroMsg.WAGame.MBLoadDelegateRegistryWC", e17, "hy: link %s error!!", str);
            r31.f.a(a3.f181960a);
        }
    }
}
