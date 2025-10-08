package lg0;

import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import yl.d;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f298074a = q7.b("PublicResource") + "/kara/so";

    public static boolean a() {
        String str = d.f437527a;
        m2.j("Cara.CaraEnv", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        if (d.f437530d) {
            m2.j("Cara.CaraEnv", "so is already init", null);
            return true;
        }
        if (z.f182626k) {
            if (d.c() == null ? false : w6.k(d.d())) {
                if (d.f437528b) {
                    m2.j("Cara.CaraEnv", "so is downloading", null);
                } else {
                    String strD = d.d();
                    if (TextUtils.isEmpty(strD)) {
                        m2.j("Cara.CaraEnv", "so path empty", null);
                    } else if (!w6.k(strD)) {
                        m2.j("Cara.CaraEnv", "file not exists", null);
                    } else if (w6.l(strD) == 0) {
                        m2.j("Cara.CaraEnv", "file length 0", null);
                        w6.h(strD);
                    } else {
                        try {
                            CsoLoader.g(strD);
                            d.f437530d = true;
                            return true;
                        } catch (Throwable unused) {
                            m2.j("Cara.CaraEnv", "so load error! %s", strD);
                            w6.h(strD);
                            cm.a.a(10L);
                        }
                    }
                }
            }
        } else {
            m2.j("Cara.CaraEnv", "32bit not support", null);
        }
        return false;
    }
}
