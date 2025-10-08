package p81;

import af.m0;
import android.graphics.Bitmap;
import android.os.Bundle;
import cb1.w0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import ff.i0;
import java.io.IOException;
import java.util.HashMap;
import zc1.e0;

/* loaded from: classes8.dex */
public class h implements gf.c {

    /* renamed from: l */
    public static volatile boolean f325761l;

    /* renamed from: a */
    public volatile boolean f325762a = true;

    /* renamed from: b */
    public boolean f325763b = false;

    /* renamed from: c */
    public boolean f325764c = false;

    /* renamed from: d */
    public boolean f325765d = false;

    /* renamed from: e */
    public volatile boolean f325766e = false;

    /* renamed from: f */
    public AppBrandRuntime f325767f = null;

    /* renamed from: g */
    public w0 f325768g = null;

    /* renamed from: h */
    public v0 f325769h = null;

    /* renamed from: i */
    public m0 f325770i = null;

    /* renamed from: j */
    public int f325771j = -1;

    /* renamed from: k */
    public boolean f325772k = false;

    public final void a() {
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "blinkCapsuleBarOrDismiss", null);
        if (f325761l && !x3.e()) {
            x3.h(new b(this));
            return;
        }
        if (!this.f325766e || !this.f325762a) {
            if (this.f325768g != null) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "dismissBlink", null);
                this.f325768g.dismiss();
                this.f325768g = null;
                return;
            }
            return;
        }
        if (this.f325768g != null) {
            m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "blinkCapsuleBar, already blink", null);
        } else if (this.f325767f != null) {
            m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "blinkCapsuleBar", null);
            this.f325768g = cb1.c.a(this.f325767f).i(this.f325763b ? cb1.d.CAMERA : cb1.d.VOICE);
        }
    }

    public void b(ze.f fVar, String str, String str2, boolean z16, gf.a aVar) {
        boolean z17 = fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b;
        f51.d dVar = f51.f.f225949d;
        if (!z17) {
            m2.s("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "convertResourcePathToLocalPath, invokeContext is not AppBrandInvokeContext", null);
            if (fVar != null) {
                fVar.h(dVar);
            }
            if (aVar != null) {
                aVar.a(str);
                return;
            }
            return;
        }
        if (x8.K0(str)) {
            m2.s("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "convertResourcePathToLocalPath, resourcePath is null", null);
            fVar.k("fail:resource path is empty", f51.f.f225952g);
            if (aVar != null) {
                aVar.a(str);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar.l();
        if (lVarL != null) {
            l81.f.e(lVarL, str, z16, str2, new e(this, aVar, fVar, str));
            return;
        }
        m2.s("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "convertResourcePathToLocalPath, component is null", null);
        fVar.h(dVar);
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public final l81.i c(ze.f fVar) {
        AppBrandRuntime appBrandRuntimeA = h81.h.a(fVar);
        if (appBrandRuntimeA != null) {
            return (l81.i) appBrandRuntimeA.Y(l81.i.class);
        }
        return null;
    }

    public void d(ze.f fVar, Bitmap bitmap) {
        if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
            if (bitmap == null || bitmap.isRecycled()) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operateSnapshot, bitmap is null", null);
                fVar.h(f51.g.f225967f);
                return;
            }
            com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar.l();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            e0 e0Var = new e0();
            if (lVarL.getFileSystem() == null) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operateSnapshot, file system is null", null);
                g(bitmap);
                fVar.h(f51.f.f225949d);
                return;
            }
            r6 r6VarAllocTempFile = lVarL.getFileSystem().allocTempFile("liveplayer_" + System.currentTimeMillis() + ResourcesUtils.JPG);
            f51.d dVar = f51.g.f225968g;
            if (r6VarAllocTempFile == null) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operateSnapshot, tempFile is null", null);
                g(bitmap);
                fVar.h(dVar);
                return;
            }
            try {
                x.z0(bitmap, 90, Bitmap.CompressFormat.JPEG, r6VarAllocTempFile.o(), true);
                if (lVarL.getFileSystem().createTempFileFrom(r6VarAllocTempFile, "jpg", true, e0Var) != i1.OK) {
                    m2.e("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operateSnapshot, save snapshot failed", null);
                    g(bitmap);
                    fVar.h(dVar);
                    return;
                }
                r6 absoluteFile = lVarL.getFileSystem().getAbsoluteFile((String) e0Var.f443487a);
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operateSnapshot, realPath: %s, path:%s", (absoluteFile == null || !absoluteFile.m()) ? "" : w6.i(absoluteFile.o(), false), e0Var.f443487a);
                g(bitmap);
                HashMap map = new HashMap();
                map.put("tempImagePath", e0Var.f443487a);
                map.put("width", Integer.valueOf(width));
                map.put("height", Integer.valueOf(height));
                fVar.b(f51.f.f225946a, map);
            } catch (IOException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operateSnapshot, save bitmap exception", e16);
                g(bitmap);
                fVar.h(dVar);
            }
        }
    }

    public void e(i0 i0Var, ze.f fVar) {
        AppBrandRuntime appBrandRuntimeA;
        this.f325766e = false;
        a();
        b41.e.f11854e.T(b41.d.f11851h, false, i0Var.w());
        if (fVar != null) {
            x0.e(fVar.getAppId(), this.f325769h);
        }
        this.f325769h = null;
        l81.i iVarC = c(fVar);
        if (iVarC != null && (appBrandRuntimeA = h81.h.a(fVar)) != null) {
            m2.j(iVarC.f296579d, "onPushEnd, runtime:%s, LivePusher:%s", appBrandRuntimeA.f70470m, i0Var.h());
            iVarC.c(appBrandRuntimeA, 2);
            appBrandRuntimeA.F(iVarC);
        }
        m0 m0Var = this.f325770i;
        if (m0Var != null) {
            m0Var.onStop();
        } else {
            this.f325771j = 6;
        }
    }

    public void f(i0 i0Var, ze.f fVar, Bundle bundle) {
        boolean z16;
        this.f325762a = bundle.getBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_MIC, this.f325762a);
        this.f325763b = bundle.getBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_CAMERA, this.f325763b);
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "registerForBackgroundVOIPIfNeed enableMic:%b, enableCamera:%b", Boolean.valueOf(this.f325762a), Boolean.valueOf(this.f325763b));
        a();
        boolean z17 = bundle.getBoolean(V2TXJSAdapterConstants.IS_VOIP, this.f325764c);
        this.f325764c = z17;
        if (z17) {
            l81.i iVarC = c(fVar);
            AppBrandRuntime appBrandRuntimeA = h81.h.a(fVar);
            if (iVarC == null) {
                iVarC = new l81.i(appBrandRuntimeA);
                appBrandRuntimeA.l(iVarC);
                z16 = true;
            } else {
                z16 = false;
            }
            if (i0Var != null) {
                iVarC.f296581f = i0Var;
                m2.j(iVarC.f296579d, "registerLivePusher:%s", i0Var.h());
            }
            iVarC.b(h81.h.a(fVar), this.f325762a);
            if (z16 && this.f325766e) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "registerForBackgroundVOIPIfNeed, is pushing", null);
                AppBrandRuntime appBrandRuntimeA2 = h81.h.a(fVar);
                m2.j(iVarC.f296579d, "onPushBegin, runtime:%s, LivePusher:%s", appBrandRuntimeA2.f70470m, i0Var.h());
                iVarC.c(appBrandRuntimeA2, 1);
            }
        }
    }

    public final void g(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "bitmap recycle " + bitmap.toString(), null);
        bitmap.recycle();
    }
}
