package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.media.ImageReader;
import android.util.ArrayMap;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class a2 {

    /* renamed from: a */
    public y73.h f141074a;

    /* renamed from: b */
    public u73.n f141075b;

    /* renamed from: c */
    public boolean f141076c;

    /* renamed from: d */
    public kotlinx.coroutines.x0 f141077d;

    /* renamed from: e */
    public oh5.l f141078e;
    private b83.b mImageReaderWrapper;

    public final void a(VideoView view, String userName) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(userName, "userName");
        b83.j jVar = e().f432783i;
        synchronized (jVar) {
            if (jVar.f13061g) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.RenderTargetHolder", "already closed", null);
                return;
            }
            b83.c cVar = (b83.c) jVar.f13059e.get(userName);
            if (cVar != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MTR.RenderTargetHolder", "arrayMap already has " + userName + " key", null);
                if (kotlin.jvm.internal.o.b(cVar.a(), view)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.RenderTargetHolder", "already has same targetHolder register", null);
                    return;
                }
                jVar.a(cVar);
            }
            b83.c cVar2 = new b83.c(userName, new WeakReference(view), null, null, false, 28, null);
            view.setOnSurfaceTextureAvailable(new b83.e(userName, cVar2));
            view.setOnSurfaceTextureDestroyedCallback(new b83.f(userName, cVar2, jVar));
            view.setOnSurfaceTextureUpdate(new b83.h(userName, jVar, view));
            jVar.f13059e.put(userName, cVar2);
        }
    }

    public final void b() {
        SurfaceTexture surfaceTexture;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkRenderLogic", "close", null);
        this.mImageReaderWrapper = null;
        oh5.l lVar = this.f141078e;
        if (lVar != null && (surfaceTexture = (SurfaceTexture) lVar.f319908e) != null) {
            surfaceTexture.release();
        }
        this.f141078e = null;
        u73.n nVar = this.f141075b;
        if (nVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "stopDecodeVideo", null);
            i4.INSTANCE.P(null);
            nVar.f370777c = false;
        }
        this.f141075b = null;
        y73.h hVar = this.f141074a;
        if (hVar != null) {
            hVar.close();
        }
        this.f141074a = null;
    }

    public final void c() {
        b83.j jVar;
        y73.h hVar = this.f141074a;
        if (hVar != null && (jVar = hVar.f432783i) != null) {
            ArrayMap arrayMap = jVar.f13059e;
            b83.c cVar = (b83.c) arrayMap.get("MTR_ENCODER_TARGET");
            if (cVar != null) {
                jVar.a(cVar);
            }
            b83.d dVarA = cVar != null ? cVar.a() : null;
            b83.b bVar = dVarA instanceof b83.b ? (b83.b) dVarA : null;
            if (bVar != null) {
                bVar.close();
            }
            arrayMap.remove("MTR_ENCODER_TARGET");
        }
        this.mImageReaderWrapper = null;
        kotlinx.coroutines.x0 x0Var = this.f141077d;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.f141077d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.tencent.mm.plugin.multitalk.model.u1
            if (r0 == 0) goto L13
            r0 = r7
            com.tencent.mm.plugin.multitalk.model.u1 r0 = (com.tencent.mm.plugin.multitalk.model.u1) r0
            int r1 = r0.f141347g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f141347g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.multitalk.model.u1 r0 = new com.tencent.mm.plugin.multitalk.model.u1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f141345e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f141347g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f141344d
            com.tencent.mm.plugin.multitalk.model.a2 r0 = (com.tencent.mm.plugin.multitalk.model.a2) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            y73.h r7 = r6.e()
            oh5.l r2 = r6.f141078e
            if (r2 != 0) goto L66
            java.lang.String r2 = "MicroMsg.MTR.MultiTalkRenderLogic"
            java.lang.String r4 = "getCameraSurfaceTexture: create camera texture"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r5)
            a83.l r2 = a83.m.f1590e
            a83.m r2 = a83.m.f1591f
            a83.f r4 = r7.f432780f
            th5.l r2 = r4.plus(r2)
            com.tencent.mm.plugin.multitalk.model.v1 r4 = new com.tencent.mm.plugin.multitalk.model.v1
            r4.<init>(r7, r5)
            r0.f141344d = r6
            r0.f141347g = r3
            java.lang.Object r7 = kotlinx.coroutines.l.g(r2, r4, r0)
            if (r7 != r1) goto L60
            return r1
        L60:
            r0 = r6
        L61:
            r2 = r7
            oh5.l r2 = (oh5.l) r2
            r0.f141078e = r2
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.a2.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final y73.h e() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkRenderLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        y73.h hVar = this.f141074a;
        if (hVar != null && hVar.f432779e) {
            return hVar;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkRenderLogic", "real init", null);
        y73.h hVar2 = new y73.h();
        this.f141074a = hVar2;
        return hVar2;
    }

    public final void f() {
        y73.h hVarE = e();
        if (this.f141075b == null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MTR.MultiTalkRenderLogic", String.valueOf(e3.sa().v()), new Object[0]);
            this.f141075b = new u73.n(new w1(hVarE), hVarE.f432782h);
        }
    }

    public final void g(int i16, int i17) {
        y73.h hVarE = e();
        b83.b bVar = new b83.b();
        if (bVar.f13041d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.ImageReaderWrapper", "already has an instance, release first", null);
            bVar.close();
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i17, i17, 1, 2);
        bVar.f13041d = imageReaderNewInstance;
        if (imageReaderNewInstance != null) {
            imageReaderNewInstance.setOnImageAvailableListener(new b83.a(bVar), null);
        }
        b83.j jVar = hVarE.f432783i;
        jVar.getClass();
        ArrayMap arrayMap = jVar.f13059e;
        if (arrayMap.get("MTR_ENCODER_TARGET") != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MTR.RenderTargetHolder", "arrayMap already has encoder target", null);
        }
        arrayMap.put("MTR_ENCODER_TARGET", new b83.c("MTR_ENCODER_TARGET", new WeakReference(bVar), null, null, false, 28, null));
        this.mImageReaderWrapper = bVar;
        this.f141077d = kotlinx.coroutines.y0.a(((x73.n) ((oh5.n) hVarE.f432786o).getValue()).plus(kotlinx.coroutines.r3.a(null, 1, null)));
        f();
    }

    public final void h(String userName) {
        x73.k kVarA;
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkRenderLogic", "refreshWindow ".concat(userName), null);
        y73.h hVar = this.f141074a;
        if (hVar == null || (kVarA = hVar.a()) == null) {
            return;
        }
        kVarA.a(new z73.n(userName, new e83.g(-1, -1, -1, false, false, 24, null)));
    }

    public final void i(boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkRenderLogic", "setVirtualBackgroundState: curState " + this.f141076c + ", newState " + z16, null);
        this.f141076c = z16;
        jd4.u.f279538a.b(z16 ? 1 : 2, e3.aa().e());
    }

    public final void j(String wxUserName) {
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MTR.MultiTalkRenderLogic", "startDecodeScreen", new Object[0]);
        f();
        u73.n nVar = this.f141075b;
        if (nVar != null) {
            int iC = r83.j.c(wxUserName);
            y1 y1Var = new y1(this);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "startDecodeScreen", null);
            if (e3.sa().v()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "startDecodeScreen: ilink callbcak mode", null);
                i4.INSTANCE.P(nVar.f370780f);
            } else if (nVar.f370778d) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MTR.MultiTalkEngineOp", "screen decode runner is working", null);
            } else {
                nVar.f370778d = true;
                y1Var.invoke(new u73.l(new u73.f(nVar, iC, y1Var)));
            }
        }
    }

    public final void k() {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MTR.MultiTalkRenderLogic", "stopDecodeScreen", new Object[0]);
        u73.n nVar = this.f141075b;
        if (nVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "stopDecodeScreen", null);
            nVar.f370778d = false;
        }
    }

    public final void l(VideoView view, String userName) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(userName, "userName");
        b83.j jVar = e().f432783i;
        synchronized (jVar) {
            b83.c cVar = (b83.c) jVar.f13059e.get(userName);
            b83.c cVar2 = null;
            if (cVar != null) {
                if (!kotlin.jvm.internal.o.b(cVar.a(), view)) {
                    cVar = null;
                }
                if (cVar != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.RenderTargetHolder", "unbindOutputView " + view + ", " + userName, null);
                    cVar.f13047e = false;
                    jVar.a(cVar);
                    cVar2 = (b83.c) jVar.f13059e.remove(userName);
                }
            }
            if (cVar2 == null) {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MTR.RenderTargetHolder", "unbindOutputView not match current", new Object[0]);
            }
        }
    }
}
