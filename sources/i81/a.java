package i81;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.jsapi.camera.SameLayerCameraView;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.s;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.json.JSONObject;
import p41.b0;

/* loaded from: classes8.dex */
public class a extends lf.a {

    /* renamed from: o, reason: collision with root package name */
    public static g f268246o;

    /* renamed from: g, reason: collision with root package name */
    public Surface f268247g;

    /* renamed from: h, reason: collision with root package name */
    public b0 f268248h;

    /* renamed from: i, reason: collision with root package name */
    public l f268249i;

    /* renamed from: m, reason: collision with root package name */
    public final List f268250m = new Vector();

    /* renamed from: n, reason: collision with root package name */
    public int f268251n;

    public static void r(a aVar, t tVar) {
        View view = aVar.f268248h.getView();
        s customViewContainer = tVar.getCustomViewContainer();
        ViewGroup viewGroupN = customViewContainer != null ? ((ba) customViewContainer).n(0, false, false) : null;
        if (viewGroupN == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.AppBrandCameraPluginHandler", "addCameraNativeView failed null topLevelContainer, appId:%s", tVar.getAppId());
            return;
        }
        view.setId(view.hashCode());
        if (viewGroupN.findViewById(view.getId()) == null) {
            viewGroupN.addView(view, new ViewGroup.LayoutParams(1, 1));
        }
    }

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
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandCameraPluginHandler", "*** handler(%s) handleJsApi(%s), data:%s", strQ, strK, jSONObject.toString());
        lVarL.p(new c(this, j0Var, new b(this, lVarL, j0Var, fVar, jSONObject, i16)));
        return null;
    }

    @Override // lf.a, lf.b
    public void c(MotionEvent motionEvent) {
        b0 b0Var = this.f268248h;
        if (b0Var != null) {
            SameLayerCameraView sameLayerCameraView = (SameLayerCameraView) b0Var;
            if (sameLayerCameraView.getRecordView() == null) {
                return;
            }
            sameLayerCameraView.getRecordView().a(motionEvent);
        }
    }

    @Override // lf.b
    public void f() {
        Surface surface = this.f268247g;
        if (surface != null) {
            surface.release();
            this.f268247g = null;
        }
        b0 b0Var = this.f268248h;
        if (b0Var == null) {
            m2.s("MicroMsg.AppBrand.SameLayer.AppBrandCameraPluginHandler", "the camera view is null", null);
            return;
        }
        l lVar = this.f268249i;
        if (lVar instanceof t) {
            t tVar = (t) lVar;
            tVar.l(b0Var);
            tVar.r(this.f268248h);
            tVar.n(this.f268248h);
        }
        if (s4.a()) {
            ((AppBrandCameraView) this.f268248h).i();
        } else {
            x3.h(new Runnable() { // from class: i81.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    ((AppBrandCameraView) this.f268252d.f268248h).i();
                }
            });
        }
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // lf.a, lf.b
    public void j(Surface surface) {
        this.f268247g = surface;
        List list = this.f268250m;
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandCameraPluginHandler", "preTask size: %d", Integer.valueOf(((Vector) list).size()));
        Iterator it = ((Vector) list).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        j(new Surface(surfaceTexture));
    }
}
