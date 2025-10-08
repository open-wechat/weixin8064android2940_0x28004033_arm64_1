package s41;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import hd.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ng.r;
import ng.t;
import ng.y;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public final class h extends lf.a implements r {

    /* renamed from: g */
    public volatile boolean f351752g;

    /* renamed from: h */
    public p5 f351753h;

    /* renamed from: i */
    public int f351754i;

    /* renamed from: n */
    public t f351756n;

    /* renamed from: o */
    public Surface f351757o;

    /* renamed from: p */
    public MagicBrushView f351758p;

    /* renamed from: s */
    public volatile boolean f351761s;

    /* renamed from: m */
    public final List f351755m = new ArrayList();

    /* renamed from: q */
    public int f351759q = -1;

    /* renamed from: r */
    public int f351760r = -1;

    public static final void r(h hVar, l lVar, JSONObject jSONObject, j0 j0Var, int i16) {
        hVar.getClass();
        if (lVar instanceof p5) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
            hVar.f351759q = Math.max((int) z.h(jSONObjectOptJSONObject, "width", 0.0f), 1);
            hVar.f351760r = Math.max((int) z.h(jSONObjectOptJSONObject, "height", 0.0f), 1);
            p5 p5Var = (p5) lVar;
            p5Var.f(new b(hVar));
            hVar.f351753h = p5Var;
            t8 t8VarC1 = p5Var.c1();
            x xVar = t8VarC1 instanceof x ? (x) t8VarC1 : null;
            q qVar = xVar != null ? (q) xVar.H0(q.class) : null;
            if (qVar == null) {
                m2.s("JsApiInsertHTMLCanvasElement", "hy: webgl extension not exists!", null);
                return;
            }
            MagicBrush magicBrushY = qVar.y();
            if (magicBrushY == null) {
                return;
            }
            boolean zOptBoolean = jSONObject.optBoolean("scrollSupportedTouchEvent", false);
            hVar.f351754i = jSONObject.optInt("canvasId", 0);
            m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "insert xweb webgl canvas viewId:" + hVar.f351754i + " scrollSupportedTouchEvent:" + zOptBoolean, null);
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            MagicBrushView magicBrushView = new MagicBrushView(context, hVar);
            magicBrushView.setMagicBrush(magicBrushY);
            magicBrushView.getPreparedListeners().a(new d(hVar, magicBrushY, lVar, i16, j0Var));
            r41.b bVar = r41.d.f341919c;
            String appId = p5Var.getAppId();
            o.f(appId, "getAppId(...)");
            bVar.a(appId).a(hVar.f351754i, magicBrushView);
            if (zOptBoolean) {
                magicBrushView.setEnableTouchEvent(false);
            }
            hVar.f351758p = magicBrushView;
            p5Var.A(new e(lVar, hVar, magicBrushY));
            if (p5Var.R) {
                String appId2 = p5Var.getAppId();
                o.f(appId2, "getAppId(...)");
                r41.d dVarA = bVar.a(appId2);
                dVarA.c(hVar.f351754i);
                if (dVarA.d() == 1) {
                    magicBrushY.f();
                }
            }
            p5Var.x(new f(lVar, hVar, magicBrushY));
            hVar.v();
            if (hVar.f351761s) {
                magicBrushY.f30022f.j(new g(lVar, i16, j0Var), false);
            }
        }
    }

    public static final void s(h hVar, l lVar, JSONObject jSONObject, j0 j0Var, int i16) throws JSONException {
        p5 p5Var = hVar.f351753h;
        if (p5Var != null) {
            r41.b bVar = r41.d.f341919c;
            String appId = p5Var.getAppId();
            o.f(appId, "getAppId(...)");
            bVar.a(appId).f341922b.remove(Integer.valueOf(hVar.f351754i));
            lVar.a(i16, j0Var.o("ok"));
            return;
        }
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "componentView is nul, return", null);
        j0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, j0Var.u(str, jSONObject2));
    }

    public static final void t(h hVar, l lVar, JSONObject jSONObject, j0 j0Var, int i16) {
        t tVar;
        hVar.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
        if (jSONObjectOptJSONObject != null) {
            int iH = (int) z.h(jSONObjectOptJSONObject, "width", 0.0f);
            int iH2 = (int) z.h(jSONObjectOptJSONObject, "height", 0.0f);
            if (iH != hVar.f351759q || iH2 != hVar.f351760r) {
                m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "update surface[" + hVar.f351757o + "] size to [" + iH + ", " + iH2 + ']', null);
                hVar.f351759q = iH;
                hVar.f351760r = iH2;
                Surface surface = hVar.f351757o;
                if (surface != null && (tVar = hVar.f351756n) != null) {
                    tVar.c(surface, iH, iH2);
                }
            }
        }
        lVar.a(i16, j0Var.o("ok"));
    }

    @Override // lf.b
    public synchronized String b(ze.f invokeContext) {
        o.g(invokeContext, "invokeContext");
        invokeContext.j();
        if ((invokeContext instanceof com.tencent.mm.plugin.appbrand.extendplugin.b ? (com.tencent.mm.plugin.appbrand.extendplugin.b) invokeContext : null) == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "invokeContext type not supported", null);
            return null;
        }
        if (((com.tencent.mm.plugin.appbrand.extendplugin.b) invokeContext).f73600c instanceof t41.b) {
            this.f351761s = ((com.tencent.mm.plugin.appbrand.extendplugin.b) invokeContext).f73599b.optBoolean("transparentBackground", false);
            m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "is2DCanvas: " + this.f351761s, null);
        }
        if (this.f351752g || this.f351761s) {
            u(invokeContext);
        } else {
            ((ArrayList) this.f351755m).add(invokeContext);
        }
        return null;
    }

    @Override // lf.a, lf.b
    public void c(MotionEvent motionEvent) {
        MagicBrushView magicBrushView;
        if (motionEvent == null || (magicBrushView = this.f351758p) == null) {
            return;
        }
        magicBrushView.onTouchEvent(motionEvent);
    }

    @Override // ng.r
    public void d(boolean z16, int i16, di5.l callback, MBRuntime runtime) {
        o.g(callback, "callback");
        o.g(runtime, "runtime");
    }

    @Override // lf.b
    public synchronized void f() {
        t tVar;
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "plugin destroyed viewId: " + this.f351754i, null);
        Surface surface = this.f351757o;
        if (surface != null && (tVar = this.f351756n) != null) {
            tVar.a(surface, false);
        }
        this.f351757o = null;
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // ng.r
    public Object getSurface() {
        return ng.q.a(this);
    }

    @Override // ng.r
    public View getThisView() {
        return null;
    }

    @Override // ng.r
    public y getViewType() {
        return y.VirtualView;
    }

    @Override // lf.a, lf.b
    public synchronized void j(Surface surface) {
        o.g(surface, "surface");
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "handlePluginReady mViewId:" + this.f351754i + " inited:" + this.f351752g + " id:" + this.f298014d, null);
        Surface surface2 = this.f351757o;
        if (surface2 != null) {
            m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "destroy previous surface " + surface2, null);
            t tVar = this.f351756n;
            if (tVar != null) {
                tVar.a(surface2, false);
            }
        }
        this.f351757o = surface;
        if (this.f351752g || this.f351761s) {
            v();
        } else {
            ArrayList arrayList = (ArrayList) this.f351755m;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    u((ze.f) it.next());
                }
                arrayList.clear();
            }
            this.f351752g = true;
        }
    }

    @Override // ng.r
    public void onDestroy() {
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        o.g(surfaceTexture, "surfaceTexture");
        j(new Surface(surfaceTexture));
    }

    @Override // ng.r
    public void setSurfaceListener(t tVar) {
        this.f351756n = tVar;
    }

    public final void u(ze.f fVar) {
        l lVarL;
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar = fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b ? (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar : null;
        if (bVar == null || (lVarL = bVar.l()) == null) {
            return;
        }
        a aVar = new a(this, fVar, lVarL);
        xd5.a asyncHandler = lVarL.getAsyncHandler();
        if (o.b(asyncHandler != null ? asyncHandler.getLooper() : null, Looper.myLooper())) {
            aVar.run();
            return;
        }
        xd5.a asyncHandler2 = lVarL.getAsyncHandler();
        if (asyncHandler2 != null) {
            asyncHandler2.post(aVar);
        }
    }

    public final void v() {
        t tVar;
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "update surface[" + this.f351757o + "]: width:" + this.f351759q + ", height:" + this.f351760r + ' ', null);
        Surface surface = this.f351757o;
        if (surface == null || (tVar = this.f351756n) == null) {
            return;
        }
        tVar.b(surface, this.f351759q, this.f351760r, false, this.f351761s);
    }
}
