package cg5;

import android.text.TextUtils;
import gg5.b1;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;
import zf5.j;

/* loaded from: classes6.dex */
public abstract class f {
    public static void a(String str) {
        w3.f("XWebRemoteDebugHandler", "startRemoteDebug, process:" + XWalkEnvironment.getProcessName() + ", token:" + str);
        if (TextUtils.isEmpty(str)) {
            w3.g("XWebRemoteDebugHandler", "startRemoteDebug, invalid token");
        } else if (b1.c()) {
            w3.f("XWebRemoteDebugHandler", "startRemoteDebug, main process ignored");
        } else {
            j.d(80033, new Object[]{str});
        }
    }
}
