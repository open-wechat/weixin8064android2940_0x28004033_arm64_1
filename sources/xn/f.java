package xn;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class f {
    public static d a(Application application, String str) {
        try {
            d dVar = (d) a3.f181960a.getClassLoader().loadClass("com.tencent.mm" + str).newInstance();
            dVar.f425453a = application;
            return dVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.ProfileFactoryImpl", e16, "", new Object[0]);
            return null;
        }
    }
}
