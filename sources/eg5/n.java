package eg5;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import gg5.w3;
import java.util.ArrayList;
import java.util.List;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class n {

    /* renamed from: a */
    public static boolean f221260a;

    /* renamed from: b */
    public static final List f221261b = new ArrayList();

    public static synchronized void a(Context context) {
        if (f221260a) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                XWalkEnvironment.b(context).registerReceiver(new m(null), new IntentFilter("com.tencent.xweb.update"), 4);
            } else {
                XWalkEnvironment.b(context).registerReceiver(new m(null), new IntentFilter("com.tencent.xweb.update"));
            }
            f221260a = true;
        } catch (Throwable th6) {
            w3.d("XWebBroadcastListenerManager", "init, registerReceiver error", th6);
        }
    }

    public static synchronized void b(Context context, a aVar) {
        a(context);
        if (aVar == null) {
            return;
        }
        List list = f221261b;
        if (((ArrayList) list).contains(aVar)) {
            return;
        }
        w3.f("XWebBroadcastListenerManager", "registerListener, listener: " + aVar);
        ((ArrayList) list).add(aVar);
    }
}
