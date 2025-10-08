package q23;

import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f332551d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        b43.g0.f11874a.getClass();
        int i16 = 60;
        try {
            Object systemService = a3.f181960a.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null) {
                Display.Mode[] supportedModes = windowManager.getDefaultDisplay().getSupportedModes();
                kotlin.jvm.internal.o.f(supportedModes, "getSupportedModes(...)");
                for (Display.Mode mode : supportedModes) {
                    int iB = fi5.d.b(mode.getRefreshRate());
                    if (iB > i16 && iB <= 144) {
                        i16 = iB;
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MBServerUtil", e16, "getRefreshRate error", new Object[0]);
        }
        m2.j("MBServerUtil", "findMaxRefreshRate " + i16, null);
        return Integer.valueOf(i16);
    }
}
