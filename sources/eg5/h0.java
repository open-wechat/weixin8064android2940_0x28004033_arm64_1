package eg5;

import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gg5.c1;
import gg5.d1;
import gg5.t0;
import gg5.w3;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class h0 implements l0 {
    public static void a() {
        w3.f("XWebRuntimeUpdater", "notifyUpdateCancelled");
        d("finished", -2, 0);
        fe5.c.b(new e0());
    }

    public static void b() {
        w3.f("XWebRuntimeUpdater", "notifyUpdateCompleted");
        d("finished", 0, 0);
        fe5.c.b(new g0());
    }

    public static void c(int i16) {
        w3.f("XWebRuntimeUpdater", "notifyUpdateFailed, errorCode:" + i16);
        d("finished", -1, i16);
        fe5.c.b(new d0(i16));
    }

    public static void d(String str, int i16, int i17) {
        Intent intent = new Intent();
        intent.setAction("com.tencent.xweb.update");
        intent.putExtra("stage", str);
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, i16);
        intent.putExtra(StateEvent.Name.ERROR_CODE, i17);
        intent.putExtra("package_name", XWalkEnvironment.l());
        intent.setPackage(XWalkEnvironment.l());
        Context context = XWalkEnvironment.f321769c;
        if (context != null) {
            context.sendBroadcast(intent);
            return;
        }
        w3.c("XWebRuntimeUpdater", "Send broadcast failed. stage: " + str + " stage code: " + i16 + " error code: " + i17);
    }

    public void e(Context context, HashMap map) {
        synchronized (this) {
            t0.o();
            String str = map != null ? (String) map.get("UpdaterCheckType") : null;
            w3.f("XWebRuntimeUpdater", "startCheck, check type:" + str);
            if ("5".equals(str)) {
                w3.f("XWebRuntimeUpdater", "startCheck, check config update only");
                new a0().e(map);
            } else if ("4".equals(str)) {
                k kVar = XWalkEnvironment.f321767a;
                w3.f("XWebRuntimeUpdater", "startCheck, check embed install only");
                new x().e(true);
            } else {
                k kVar2 = XWalkEnvironment.f321767a;
                new x().e(false);
                new a0().e(map);
                fe5.c.a(new c1(context));
                d1.f246905a = true;
            }
        }
    }
}
