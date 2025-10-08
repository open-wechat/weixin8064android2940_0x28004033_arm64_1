package eb1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class f implements j {
    @Override // eb1.j
    public n a() {
        return n.f220066d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // eb1.j
    public boolean b(AppBrandRuntime runtime, String scene, Runnable runnable) {
        o.g(runtime, "runtime");
        o.g(scene, "scene");
        u2 currentPage = runtime.d0().getCurrentPage();
        l lVarX = currentPage != null ? currentPage.x(n.f220066d) : null;
        boolean z16 = false;
        if (lVarX == null) {
            m2.j("MicroMsg.AppBrandPageNavigateBackSilentInterceptor", "navigateBackInterceptionInfo is null", null);
            return false;
        }
        if (lVarX.a(scene)) {
            m2.j("MicroMsg.AppBrandPageNavigateBackSilentInterceptor", "scene:[" + scene + "] intercept!!", null);
            ge.n nVar = (ge.n) runtime;
            int iHashCode = scene.hashCode();
            j61.a aVar = j61.b.f277475i;
            z16 = true;
            switch (iHashCode) {
                case -1128437284:
                    if (scene.equals("scene_actionbar_back")) {
                        aVar.a(nVar, 3);
                        break;
                    }
                    break;
                case 13653565:
                    if (scene.equals("scene_back_key_pressed")) {
                        aVar.a(nVar, 2);
                        break;
                    }
                    break;
                case 298295391:
                    if (scene.equals("scene_swipe_back")) {
                        aVar.a(nVar, 1);
                        break;
                    }
                    break;
                case 560038708:
                    if (scene.equals("scene_jsapi_navigate_back")) {
                        aVar.a(nVar, 4);
                        break;
                    }
                    break;
            }
        }
        return z16;
    }

    @Override // eb1.j
    public i priority() {
        return g.f220059b;
    }
}
