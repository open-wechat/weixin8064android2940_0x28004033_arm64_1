package cg5;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import gg5.w3;
import java.util.ArrayList;
import java.util.List;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class e {

    /* renamed from: a */
    public static boolean f23716a;

    /* renamed from: b */
    public static final List f23717b = new ArrayList();

    public static synchronized void a(Context context) {
        if (f23716a) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                XWalkEnvironment.b(context).registerReceiver(new d(null), new IntentFilter("com.tencent.xweb.remotedebug"), 4);
            } else {
                XWalkEnvironment.b(context).registerReceiver(new d(null), new IntentFilter("com.tencent.xweb.remotedebug"));
            }
            f23716a = true;
        } catch (Throwable th6) {
            w3.d("XWebRemoteDebugBroadcastManager", "init, registerReceiver error", th6);
        }
    }

    public static synchronized void b(Context context, a aVar) {
        a(context);
        if (aVar == null) {
            return;
        }
        List list = f23717b;
        if (((ArrayList) list).contains(aVar)) {
            return;
        }
        w3.f("XWebRemoteDebugBroadcastManager", "registerListener, listener: " + aVar);
        ((ArrayList) list).add(aVar);
    }
}
