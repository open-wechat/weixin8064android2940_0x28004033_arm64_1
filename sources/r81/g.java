package r81;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.Surface;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Locale;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes8.dex */
public class g extends lf.a {

    /* renamed from: g, reason: collision with root package name */
    public final q3 f343122g = new q3(String.format(Locale.ENGLISH, "MapThread_%d", Integer.valueOf(this.f298014d)));

    /* renamed from: h, reason: collision with root package name */
    public final q3 f343123h = new q3(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public volatile Surface f343124i;

    /* renamed from: m, reason: collision with root package name */
    public volatile y2 f343125m;

    @Override // lf.b
    public String b(ze.f fVar) {
        if (!(fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b)) {
            return null;
        }
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar = (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar;
        l lVarL = bVar.l();
        int i16 = bVar.f73598a;
        String strQ = q();
        j0 j0Var = bVar.f73600c;
        String strK = j0Var.k();
        JSONObject jSONObject = bVar.f73599b;
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "*** handler(%s) handleJsApi(%s), data:%s", strQ, strK, jSONObject.toString());
        c cVar = new c(this, j0Var, lVarL, jSONObject, i16);
        q3 q3Var = this.f343122g;
        if (q3Var.getLooper() == Looper.myLooper()) {
            cVar.run();
            return null;
        }
        q3Var.post(cVar);
        return null;
    }

    @Override // lf.a, lf.b
    public void c(MotionEvent motionEvent) {
        if (this.f343125m != null) {
            this.f343125m.onTouchEvent(motionEvent);
        }
    }

    @Override // lf.b
    public void f() {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "handlePluginDestroy %d", Integer.valueOf(this.f298014d));
        if (this.f343124i != null) {
            this.f343124i.release();
            this.f343124i = null;
        }
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // lf.a, lf.b
    public void j(Surface surface) {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "handlePluginReady %d", Integer.valueOf(this.f298014d));
        this.f343124i = surface;
        this.f343122g.post(new a(this));
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        j(new Surface(surfaceTexture));
    }
}
