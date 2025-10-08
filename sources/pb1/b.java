package pb1;

import android.content.res.Configuration;
import android.util.DisplayMetrics;
import com.tencent.mm.plugin.appbrand.platform.window.activity.j;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nb1.g;
import nb1.l;
import nb1.m;
import rd5.t0;

/* loaded from: classes8.dex */
public final class b implements j {

    /* renamed from: b */
    public static final /* synthetic */ int f326349b = 0;

    /* renamed from: a */
    public final g f326350a;

    public b(g window) {
        o.g(window, "window");
        this.f326350a = window;
    }

    @Override // nb1.n
    public m a() {
        DisplayMetrics vDisplayMetrics = this.f326350a.getVDisplayMetrics();
        if (vDisplayMetrics.heightPixels >= vDisplayMetrics.widthPixels) {
            m2.j("MicroMsg.CenterInsideWindowOrientationHandler", "getCurrentOrientation: portrait", null);
            return m.PORTRAIT;
        }
        m2.j("MicroMsg.CenterInsideWindowOrientationHandler", "getCurrentOrientation: landscape", null);
        return m.LANDSCAPE_SENSOR;
    }

    @Override // nb1.n
    public void b(m mVar, l lVar) {
        if (mVar == null) {
            if (lVar != null) {
                lVar.a(null, false);
                return;
            }
            return;
        }
        m2.j("MicroMsg.CenterInsideWindowOrientationHandler", "requestDeviceOrientation: " + mVar.f309630d + ',' + mVar.name(), null);
        a aVar = new a(mVar, this, lVar);
        if (s4.a()) {
            aVar.run();
        } else {
            ((t0) t0.f344539d).B(aVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onPause() {
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onResume() {
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void release() {
    }
}
