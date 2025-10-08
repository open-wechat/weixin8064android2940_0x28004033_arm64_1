package af1;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.autogen.mmdata.rpt.WAEnableVideoCustomRenderStruct;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.h0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import ff.i0;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ng.y;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import wk5.n0;

/* loaded from: classes8.dex */
public final class s implements hf.g, hf.c, hf.d, hf.e, ng.r, x, v, SurfaceTexture.OnFrameAvailableListener {
    public static final a E = new a(null);
    public static final boolean F;
    public static final Size G;
    public final s A;
    public final s B;
    public final s C;
    public final y D;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f2871d;

    /* renamed from: e, reason: collision with root package name */
    public final ff.o f2872e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2873f;

    /* renamed from: g, reason: collision with root package name */
    public volatile WeakReference f2874g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f2875h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f2876i;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f2877m;

    /* renamed from: n, reason: collision with root package name */
    public volatile Surface f2878n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Size f2879o;

    /* renamed from: p, reason: collision with root package name */
    public volatile boolean f2880p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f2881q;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f2882r;

    /* renamed from: s, reason: collision with root package name */
    public volatile SurfaceTexture f2883s;

    /* renamed from: t, reason: collision with root package name */
    public volatile wm0.o f2884t;

    /* renamed from: u, reason: collision with root package name */
    public volatile MagicBrush f2885u;

    /* renamed from: v, reason: collision with root package name */
    public volatile MagicBrushView f2886v;

    /* renamed from: w, reason: collision with root package name */
    public volatile ng.t f2887w;

    /* renamed from: x, reason: collision with root package name */
    public volatile int f2888x;

    /* renamed from: y, reason: collision with root package name */
    public final AtomicInteger f2889y;

    /* renamed from: z, reason: collision with root package name */
    public final e f2890z;

    static {
        String str = z.f182616a;
        F = vs4.c.a();
        G = new Size(-1, -1);
    }

    public s(i0 livePusherBroker, ff.o livePusher) {
        kotlin.jvm.internal.o.g(livePusherBroker, "livePusherBroker");
        kotlin.jvm.internal.o.g(livePusher, "livePusher");
        this.f2871d = livePusherBroker;
        this.f2872e = livePusher;
        String str = "MicroMsg.AppBrandVideoCustomRenderProcessor#" + hashCode();
        this.f2873f = str;
        this.f2876i = true;
        this.f2877m = true;
        this.f2879o = G;
        this.f2889y = new AtomicInteger(0);
        this.f2890z = new e(str);
        new AtomicBoolean(false);
        this.A = this;
        this.B = this;
        this.C = this;
        this.D = y.VirtualView;
    }

    @Override // hf.e
    public void a(int i16) {
        boolean z16 = F;
        wm0.o oVar = this.f2884t;
        if (oVar != null) {
            oVar.t(true, false, i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        boolean z16 = F;
        s();
        SurfaceTexture surfaceTexture = this.f2883s;
        if (surfaceTexture != null) {
            u(surfaceTexture);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r3 = this;
            wm0.o r0 = r3.f2884t
            if (r0 == 0) goto L9
            wm0.b r0 = (wm0.b) r0
            r0.H()
        L9:
            wm0.o r0 = r3.f2884t
            if (r0 == 0) goto L10
            r0.release()
        L10:
            r0 = 0
            r3.f2884t = r0
            java.lang.ref.WeakReference r1 = r3.f2874g
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r1.get()
            com.tencent.mm.plugin.appbrand.page.h7 r1 = (com.tencent.mm.plugin.appbrand.page.h7) r1
            if (r1 == 0) goto L2d
            com.tencent.mm.plugin.appbrand.k6 r1 = r1.T1()
            if (r1 == 0) goto L2d
            boolean r1 = r1.q0()
            r2 = 1
            if (r2 != r1) goto L2d
            goto L2e
        L2d:
            r2 = 0
        L2e:
            if (r2 == 0) goto L31
            return
        L31:
            java.lang.ref.WeakReference r1 = r3.f2874g
            if (r1 == 0) goto L62
            java.lang.Object r1 = r1.get()
            com.tencent.mm.plugin.appbrand.page.h7 r1 = (com.tencent.mm.plugin.appbrand.page.h7) r1
            if (r1 != 0) goto L3e
            goto L62
        L3e:
            r41.b r0 = r41.d.f341919c
            java.lang.String r1 = r1.getAppId()
            java.lang.String r2 = "getAppId(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r41.d r0 = r0.a(r1)
            ff.i0 r1 = r3.f2871d
            int r1 = r1.f298014d
            r0.b(r1)
            int r0 = r0.d()
            if (r0 != 0) goto L69
            com.tencent.magicbrush.MagicBrush r0 = r3.f2885u
            if (r0 == 0) goto L69
            r0.e()
            goto L69
        L62:
            java.lang.String r1 = "MicroMsg.AppBrandVideoCustomRenderProcessor"
            java.lang.String r2 = "notifyBackgroundIfCan, insertComponent is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r0)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: af1.s.c():void");
    }

    @Override // ng.r
    public void d(boolean z16, int i16, di5.l callback, MBRuntime runtime) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        if (F) {
            runtime.toString();
        }
    }

    @Override // hf.g
    public hf.e e() {
        return this.C;
    }

    @Override // hf.g
    public void f(Size size) {
        Surface surface;
        kotlin.jvm.internal.o.g(size, "size");
        if (F) {
            size.toString();
        }
        this.f2879o = size;
        ng.t tVar = this.f2887w;
        if (tVar != null && (surface = this.f2878n) != null) {
            m2.j(this.f2873f, "notifyPreviewSurfaceSizeUpdateIfCan, do notify", null);
            tVar.c(surface, size.getWidth(), size.getHeight());
        }
        q();
        p(size);
    }

    @Override // hf.g
    public void g(Surface previewSurface) {
        kotlin.jvm.internal.o.g(previewSurface, "previewSurface");
        if (F) {
            previewSurface.toString();
        }
        this.f2878n = previewSurface;
        t();
        q();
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
        return this.D;
    }

    @Override // hf.g
    public boolean h(ze.f invokeContext) throws JSONException {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        if (F) {
            Objects.toString(invokeContext.a());
        }
        String strJ = invokeContext.j();
        if (!(strJ != null && true == n0.y(strJ, "operate", false))) {
            return false;
        }
        f51.d dVar = f51.f.f225949d;
        JSONObject jSONObjectA = invokeContext.a();
        if (jSONObjectA == null) {
            m2.e(this.f2873f, "onPreOperateJsApiCall, params is null", null);
        } else {
            if (kotlin.jvm.internal.o.b("switchCamera", jSONObjectA.optString("type")) && this.f2875h) {
                m2.j(this.f2873f, "onPreOperateJsApiCall switchCamera", null);
                wm0.o oVar = this.f2884t;
                if (oVar == null) {
                    return true;
                }
                ((wm0.b) oVar).M();
                return true;
            }
            if (kotlin.jvm.internal.o.b("sendCustomVideoFrame", jSONObjectA.optString("type"))) {
                if (!this.f2872e.isPushing()) {
                    m2.j(this.f2873f, "onPreOperateJsApiCall, prevent sendCustomVideoFrame before start pushing", null);
                    invokeContext.h(f51.f.f225946a);
                    return true;
                }
                try {
                    int i16 = jSONObjectA.getInt("bufferId");
                    try {
                        int i17 = jSONObjectA.getInt("rotation");
                        try {
                            int i18 = jSONObjectA.getInt("width");
                            try {
                                int i19 = jSONObjectA.getInt("height");
                                h0 h0VarR = r();
                                ByteBuffer byteBufferW0 = h0VarR != null ? ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0VarR).w0(i16) : null;
                                if (byteBufferW0 == null) {
                                    m2.e(this.f2873f, "onPreOperateJsApiCall, videoFrameBuffer is null", null);
                                    invokeContext.k("fail:videoFrameBuffer is null", dVar);
                                    return true;
                                }
                                byte[] bArr = new byte[(int) (i18 * 1.5f * i19)];
                                byteBufferW0.rewind();
                                byteBufferW0.get(bArr);
                                this.f2871d.G(new k(this, bArr, i18, i19, i17, invokeContext));
                                return true;
                            } catch (Exception unused) {
                                m2.e(this.f2873f, "onPreOperateJsApiCall, height is null", null);
                                invokeContext.k("fail:height is null", dVar);
                                return true;
                            }
                        } catch (Exception unused2) {
                            m2.e(this.f2873f, "onPreOperateJsApiCall, width is null", null);
                            invokeContext.k("fail:width is null", dVar);
                            return true;
                        }
                    } catch (Exception unused3) {
                        m2.e(this.f2873f, "onPreOperateJsApiCall, rotation is null", null);
                        invokeContext.k("fail:rotation is null", dVar);
                        return true;
                    }
                } catch (Exception unused4) {
                    m2.e(this.f2873f, "onPreOperateJsApiCall, bufferId is null", null);
                    invokeContext.k("fail:bufferId is null", dVar);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hf.g
    public void i(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        if (F) {
            Objects.toString(invokeContext.a());
        }
        if (w(invokeContext)) {
            q();
        }
    }

    @Override // hf.c
    public void j(int i16) {
        boolean z16 = F;
        this.f2888x = i16;
    }

    @Override // hf.g
    public hf.d k() {
        return this.B;
    }

    @Override // hf.g
    public void l() {
        Surface surface;
        boolean z16 = F;
        v(false, null);
        ng.t tVar = this.f2887w;
        if (tVar != null && (surface = this.f2878n) != null) {
            m2.j(this.f2873f, "notifyPreviewSurfaceReleaseIfCan, do notify", null);
            tVar.a(surface, false);
        }
        this.f2878n = null;
    }

    @Override // hf.g
    public void m(ze.f invokeContext) throws JSONException {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        if (F) {
            Objects.toString(invokeContext.a());
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = invokeContext.l();
        if (lVarL instanceof h7) {
            this.f2874g = new WeakReference(lVarL);
            w(invokeContext);
            q();
        }
    }

    @Override // hf.d
    public void n(PointF pos) {
        wm0.o oVar;
        kotlin.jvm.internal.o.g(pos, "pos");
        if (F) {
            pos.toString();
        }
        Size size = kotlin.jvm.internal.o.b(G, this.f2879o) ? null : this.f2879o;
        if (size == null || (oVar = this.f2884t) == null) {
            return;
        }
        oVar.y(oVar.n(pos.x, pos.y, 1.25f, size.getWidth(), size.getHeight()), oVar.n(pos.x, pos.y, 1.0f, size.getWidth(), size.getHeight()));
    }

    @Override // hf.g
    public hf.c o() {
        return this.A;
    }

    @Override // ng.r
    public void onDestroy() {
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        h7 h7Var;
        f0 f0Var;
        if (F) {
            Objects.toString(surfaceTexture);
        }
        if (!this.f2875h) {
            m2.j(this.f2873f, "onFrameAvailable, videoCustomRender is not enable", null);
            return;
        }
        WeakReference weakReference = this.f2874g;
        if (weakReference == null || (h7Var = (h7) weakReference.get()) == null) {
            return;
        }
        int i16 = this.f2871d.f298014d;
        int i17 = this.f2888x;
        e eVar = this.f2890z;
        eVar.getClass();
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarA = u.a(h7Var);
        if (tVarA == null || (f0Var = (f0) tVarA.r0(f0.class)) == null) {
            return;
        }
        b bVar = new b();
        bVar.t(c1.j(new oh5.l("livePusherId", Integer.valueOf(i16)), new oh5.l("deviceOrientationRotation", Integer.valueOf(i17))));
        f fVar = eVar.f2840b;
        fVar.getClass();
        fVar.f2841a = bVar;
        final d dVar = new d(eVar, h7Var);
        f0Var.post(new Runnable(dVar) { // from class: af1.t

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f2891d;

            {
                kotlin.jvm.internal.o.g(dVar, "function");
                this.f2891d = dVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f2891d.invoke();
            }
        });
    }

    public final void p(Size size) {
        h7 h7Var;
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarA;
        f0 f0Var;
        WeakReference weakReference = this.f2874g;
        if (weakReference == null || (h7Var = (h7) weakReference.get()) == null || (tVarA = u.a(h7Var)) == null || (f0Var = (f0) tVarA.r0(f0.class)) == null) {
            return;
        }
        f0Var.post(new h(this, size, h7Var));
    }

    public final void q() {
        boolean z16;
        j jVar = new j(this.f2875h, this.f2879o, this);
        boolean z17 = this.f2875h;
        if (z17 == this.f2880p) {
            z16 = true;
        } else if (z17 && this.f2872e.isPushing()) {
            m2.e(this.f2873f, "configCustomVideoCaptureIfNeed, already push, can not enable", null);
            z16 = false;
        } else {
            m2.j(this.f2873f, "configCustomVideoCaptureIfNeed, do enable: " + z17, null);
            this.f2871d.G(new g(this, z17));
            this.f2880p = z17;
            z16 = true;
        }
        if (z16) {
            v(z17, jVar);
        } else {
            jVar.invoke(Boolean.FALSE);
        }
    }

    public final h0 r() {
        h7 h7Var;
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarA;
        WeakReference weakReference = this.f2874g;
        if (weakReference == null || (h7Var = (h7) weakReference.get()) == null || (tVarA = u.a(h7Var)) == null) {
            return null;
        }
        return (h0) tVarA.r0(h0.class);
    }

    public final void s() {
        h7 h7Var;
        MagicBrush magicBrush;
        WeakReference weakReference = this.f2874g;
        if (weakReference == null || (h7Var = (h7) weakReference.get()) == null) {
            m2.e("MicroMsg.AppBrandVideoCustomRenderProcessor", "notifyForegroundIfCan, insertComponent is null", null);
            return;
        }
        r41.b bVar = r41.d.f341919c;
        String appId = h7Var.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        r41.d dVarA = bVar.a(appId);
        dVarA.c(this.f2871d.f298014d);
        if (dVarA.d() != 1 || (magicBrush = this.f2885u) == null) {
            return;
        }
        magicBrush.f();
    }

    @Override // ng.r
    public void setSurfaceListener(ng.t tVar) {
        if (F) {
            Objects.toString(tVar);
        }
        this.f2887w = tVar;
        t();
    }

    public final void t() {
        ng.t tVar;
        Surface surface;
        if (this.f2886v == null || (tVar = this.f2887w) == null || (surface = this.f2878n) == null) {
            return;
        }
        m2.j(this.f2873f, "notifyPreviewSurfaceReadyIfCan, do notify", null);
        ng.s.a(tVar, surface, this.f2879o.getWidth(), this.f2879o.getHeight(), false, false, 16, null);
    }

    public final void u(SurfaceTexture surfaceTexture) {
        h7 h7Var;
        if (F) {
            Objects.toString(surfaceTexture);
        }
        k6 k6VarT1 = null;
        if (this.f2884t != null) {
            m2.j(this.f2873f, "startCameraPreview, already started", null);
            return;
        }
        boolean z16 = this.f2877m;
        wm0.p pVar = (wm0.p) bv4.n0.c(wm0.p.class);
        if (pVar == null) {
            m2.j(this.f2873f, "startCameraPreview, camera is null", null);
            return;
        }
        wm0.o oVarAa = ((pl0.a) pVar).aa(z16, false, false, true, false);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        oVarAa.e(context, !z16);
        oVarAa.q(surfaceTexture, false, CodecError.DEQUEUEINPUTBUFFER_ILLEGAL);
        oVarAa.B(20);
        this.f2884t = oVarAa;
        WeakReference weakReference = this.f2874g;
        if (weakReference != null && (h7Var = (h7) weakReference.get()) != null) {
            k6VarT1 = h7Var.T1();
        }
        if (k6VarT1 != null) {
            WAEnableVideoCustomRenderStruct wAEnableVideoCustomRenderStruct = new WAEnableVideoCustomRenderStruct();
            wAEnableVideoCustomRenderStruct.f59011d = wAEnableVideoCustomRenderStruct.b("Appid", k6VarT1.f70470m, true);
            wAEnableVideoCustomRenderStruct.f59012e = wAEnableVideoCustomRenderStruct.b("Username", k6VarT1.Q(), true);
            wAEnableVideoCustomRenderStruct.f59013f = k6VarT1.A1();
            wAEnableVideoCustomRenderStruct.f59014g = k6VarT1.f70472o.f72851g;
            wAEnableVideoCustomRenderStruct.k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(boolean r9, di5.l r10) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: af1.s.v(boolean, di5.l):void");
    }

    public final boolean w(ze.f fVar) throws JSONException {
        boolean z16 = this.f2875h;
        JSONObject jSONObjectA = fVar.a();
        boolean zOptBoolean = jSONObjectA != null ? jSONObjectA.optBoolean("enableVideoCustomRender", z16) : z16;
        boolean z17 = this.f2876i;
        JSONObject jSONObjectA2 = fVar.a();
        boolean zOptBoolean2 = jSONObjectA2 != null ? jSONObjectA2.optBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_CAMERA, z17) : z17;
        String str = this.f2877m ? "front" : "back";
        JSONObject jSONObjectA3 = fVar.a();
        String strOptString = jSONObjectA3 != null ? jSONObjectA3.optString(V2TXJSAdapterConstants.PUSHER_KEY_DEVICE_POSITION, str) : null;
        if (strOptString == null) {
            strOptString = str;
        }
        boolean zB = kotlin.jvm.internal.o.b("front", strOptString);
        boolean z18 = (zOptBoolean == z16 && zOptBoolean2 == z17 && kotlin.jvm.internal.o.b(strOptString, str)) ? false : true;
        this.f2875h = zOptBoolean;
        this.f2876i = zOptBoolean2;
        this.f2877m = zB;
        m2.j(this.f2873f, "updateConfig, enableVideoCustomRender: " + zOptBoolean + ", enableCameraPreview: " + zOptBoolean2 + ", useFrontCamera: " + zB + ", isConfigUpdated: " + z18, null);
        if (z18) {
            if (zOptBoolean && zOptBoolean2) {
                m2.j(this.f2873f, "override enableCameraPreview to false", null);
                JSONObject jSONObjectA4 = fVar.a();
                if (jSONObjectA4 != null) {
                    jSONObjectA4.put(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_CAMERA, false);
                }
            } else if (!zOptBoolean && zOptBoolean2) {
                m2.j(this.f2873f, "recover enableCameraPreview to true", null);
                JSONObject jSONObjectA5 = fVar.a();
                if (jSONObjectA5 != null) {
                    jSONObjectA5.put(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_CAMERA, true);
                }
            }
        }
        return z18;
    }
}
