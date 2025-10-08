package o51;

import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.V2TXLivePremier;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public abstract class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f316589a;

    /* renamed from: b, reason: collision with root package name */
    public static List f316590b;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f316590b = null;
    }

    public static void a() {
        if (f316589a) {
            return;
        }
        V2TXLiveDef.V2TXLiveLogConfig v2TXLiveLogConfig = new V2TXLiveDef.V2TXLiveLogConfig();
        v2TXLiveLogConfig.enableObserver = true;
        v2TXLiveLogConfig.logLevel = 1;
        v2TXLiveLogConfig.enableConsole = false;
        v2TXLiveLogConfig.enableLogFile = false;
        V2TXLivePremier.setLogConfig(v2TXLiveLogConfig);
        V2TXLivePremier.setObserver(new l1());
        List list = f316590b;
        if (list == null || list.isEmpty()) {
            f316590b = null;
        } else {
            Iterator it = f316590b.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            f316590b.clear();
            f316590b = null;
        }
        f316589a = true;
    }
}
