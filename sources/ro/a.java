package ro;

import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Proxy;

/* loaded from: classes6.dex */
public abstract class a {
    public static WindowManager a(WindowManager windowManager) {
        WindowManager windowManager2 = (WindowManager) Proxy.newProxyInstance(windowManager.getClass().getClassLoader(), windowManager.getClass().getInterfaces(), new b(windowManager));
        m2.j("MicroMsg.SafeWindowManager", "proxy", null);
        return windowManager2;
    }
}
