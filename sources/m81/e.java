package m81;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.HashMap;
import zc1.e0;

/* loaded from: classes8.dex */
public class e implements ef.a {

    /* renamed from: a */
    public df.b f303316a;

    /* renamed from: b */
    public com.tencent.mm.plugin.appbrand.extendplugin.b f303317b;

    /* renamed from: c */
    public String f303318c;

    /* renamed from: d */
    public boolean f303319d = false;

    /* renamed from: e */
    public volatile boolean f303320e = false;

    /* renamed from: f */
    public final r11.f f303321f = new d(this);

    public void a(ze.f fVar, Bundle bundle) {
        AppBrandRuntime appBrandRuntimeA = h81.h.a(fVar);
        if (appBrandRuntimeA != null) {
            this.f303318c = appBrandRuntimeA.f70470m;
            appBrandRuntimeA.M.a(this.f303321f);
            boolean z16 = bundle.getBoolean(V2TXJSAdapterConstants.IS_VOIP, this.f303319d);
            this.f303319d = z16;
            if (z16) {
                l81.i iVar = (l81.i) appBrandRuntimeA.Y(l81.i.class);
                if (iVar != null) {
                    df.b bVar = this.f303316a;
                    iVar.f296582g.add(bVar);
                    m2.j(iVar.f296579d, "registerLivePlayer:%s", bVar.h());
                    return;
                }
                l81.i iVar2 = new l81.i(appBrandRuntimeA);
                appBrandRuntimeA.l(iVar2);
                df.b bVar2 = this.f303316a;
                iVar2.f296582g.add(bVar2);
                m2.j(iVar2.f296579d, "registerLivePlayer:%s", bVar2.h());
            }
        }
    }

    public void b(int i16, int i17, Bundle bundle) {
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar;
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar2;
        if (this.f303320e) {
            m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "onXWebLivePlayerEvent, released", null);
            return;
        }
        if (i17 != -2301) {
            if (i17 == 2004) {
                if (this.f303319d) {
                    m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayStart, is voip mode", null);
                    return;
                }
                if (this.f303316a == null || (bVar2 = this.f303317b) == null) {
                    m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayStart, mPluginHandler or mInvokeContext is null", null);
                    return;
                }
                h81.f fVarA = af.k.a(bVar2);
                if (fVarA == null) {
                    m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayStart, audioOfVideoBackgroundPlayManager is null", null);
                    return;
                } else {
                    fVarA.n(this.f303316a);
                    return;
                }
            }
            if (i17 != 2006) {
                return;
            }
        }
        if (this.f303319d) {
            m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayPauseOrStop, is voip mode", null);
            return;
        }
        if (this.f303316a == null || (bVar = this.f303317b) == null) {
            m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayPauseOrStop, pluginHandler or invokeContext is null", null);
            return;
        }
        h81.f fVarA2 = af.k.a(bVar);
        if (fVarA2 == null) {
            m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayPauseOrStop, audioOfVideoBackgroundPlayManager is null", null);
        } else {
            fVarA2.m(this.f303316a, true);
        }
    }

    public void c(ze.f fVar, Bitmap bitmap) {
        if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
            if (bitmap == null || bitmap.isRecycled()) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "operateSnapshot, bitmap is null", null);
                fVar.h(f51.g.f225967f);
                return;
            }
            com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar.l();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            e0 e0Var = new e0();
            if (lVarL.getFileSystem() == null) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "operateSnapshot, file system is null", null);
                d(bitmap);
                fVar.h(f51.f.f225949d);
                return;
            }
            r6 r6VarAllocTempFile = lVarL.getFileSystem().allocTempFile("liveplayer_" + System.currentTimeMillis() + ResourcesUtils.JPG);
            f51.d dVar = f51.g.f225968g;
            if (r6VarAllocTempFile == null) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "operateSnapshot, tempFile is null", null);
                d(bitmap);
                fVar.h(dVar);
                return;
            }
            try {
                x.z0(bitmap, 90, Bitmap.CompressFormat.JPEG, r6VarAllocTempFile.o(), true);
                if (lVarL.getFileSystem().createTempFileFrom(r6VarAllocTempFile, "jpg", true, e0Var) != i1.OK) {
                    m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "operateSnapshot, save snapshot failed", null);
                    d(bitmap);
                    fVar.h(dVar);
                    return;
                }
                r6 absoluteFile = lVarL.getFileSystem().getAbsoluteFile((String) e0Var.f443487a);
                m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "operateSnapshot, realPath: %s, path:%s", (absoluteFile == null || !absoluteFile.m()) ? "" : w6.i(absoluteFile.o(), false), e0Var.f443487a);
                d(bitmap);
                HashMap map = new HashMap();
                map.put("tempImagePath", e0Var.f443487a);
                map.put("width", Integer.valueOf(width));
                map.put("height", Integer.valueOf(height));
                fVar.b(f51.f.f225946a, map);
            } catch (IOException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "operateSnapshot, save bitmap exception", e16);
                d(bitmap);
                fVar.h(dVar);
            }
        }
    }

    public final void d(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "bitmap recycle " + bitmap.toString(), null);
        bitmap.recycle();
    }
}
