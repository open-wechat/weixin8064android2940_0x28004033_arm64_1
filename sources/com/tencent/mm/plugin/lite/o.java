package com.tencent.mm.plugin.lite;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import com.google.android.gms.common.Scopes;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1;
import com.tencent.mm.plugin.appbrand.jsapi.de;
import com.tencent.mm.plugin.appbrand.jsapi.finder.y0;
import com.tencent.mm.plugin.appbrand.jsapi.le;
import com.tencent.mm.plugin.appbrand.jsapi.share.d1;
import com.tencent.mm.plugin.appbrand.jsapi.vd;
import com.tencent.mm.plugin.appbrand.jsapi.wa;
import com.tencent.mm.plugin.appbrand.jsapi.zb;
import com.tencent.mm.plugin.lite.dynamic_module.LiteAppModuleGyroscope;
import com.tencent.mm.plugin.lite.dynamic_module.LiteAppModuleMotion;
import com.tencent.mm.plugin.lite.dynamic_module.LiteAppModuleWx;
import com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiGetBackgroundAudioState;
import com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiRecognizeQRCode;
import com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiSetBackgroundAudioStateMV;
import com.tencent.mm.plugin.lite.jsapi.comms.a1;
import com.tencent.mm.plugin.lite.jsapi.comms.a2;
import com.tencent.mm.plugin.lite.jsapi.comms.a5;
import com.tencent.mm.plugin.lite.jsapi.comms.b1;
import com.tencent.mm.plugin.lite.jsapi.comms.b2;
import com.tencent.mm.plugin.lite.jsapi.comms.b4;
import com.tencent.mm.plugin.lite.jsapi.comms.b5;
import com.tencent.mm.plugin.lite.jsapi.comms.c2;
import com.tencent.mm.plugin.lite.jsapi.comms.c3;
import com.tencent.mm.plugin.lite.jsapi.comms.c5;
import com.tencent.mm.plugin.lite.jsapi.comms.d2;
import com.tencent.mm.plugin.lite.jsapi.comms.e3;
import com.tencent.mm.plugin.lite.jsapi.comms.e4;
import com.tencent.mm.plugin.lite.jsapi.comms.f1;
import com.tencent.mm.plugin.lite.jsapi.comms.f2;
import com.tencent.mm.plugin.lite.jsapi.comms.f3;
import com.tencent.mm.plugin.lite.jsapi.comms.g2;
import com.tencent.mm.plugin.lite.jsapi.comms.g5;
import com.tencent.mm.plugin.lite.jsapi.comms.h2;
import com.tencent.mm.plugin.lite.jsapi.comms.i1;
import com.tencent.mm.plugin.lite.jsapi.comms.i2;
import com.tencent.mm.plugin.lite.jsapi.comms.i3;
import com.tencent.mm.plugin.lite.jsapi.comms.i5;
import com.tencent.mm.plugin.lite.jsapi.comms.j1;
import com.tencent.mm.plugin.lite.jsapi.comms.j3;
import com.tencent.mm.plugin.lite.jsapi.comms.k5;
import com.tencent.mm.plugin.lite.jsapi.comms.l2;
import com.tencent.mm.plugin.lite.jsapi.comms.l3;
import com.tencent.mm.plugin.lite.jsapi.comms.l4;
import com.tencent.mm.plugin.lite.jsapi.comms.l5;
import com.tencent.mm.plugin.lite.jsapi.comms.m1;
import com.tencent.mm.plugin.lite.jsapi.comms.m4;
import com.tencent.mm.plugin.lite.jsapi.comms.n1;
import com.tencent.mm.plugin.lite.jsapi.comms.n2;
import com.tencent.mm.plugin.lite.jsapi.comms.n3;
import com.tencent.mm.plugin.lite.jsapi.comms.n4;
import com.tencent.mm.plugin.lite.jsapi.comms.o1;
import com.tencent.mm.plugin.lite.jsapi.comms.o2;
import com.tencent.mm.plugin.lite.jsapi.comms.o5;
import com.tencent.mm.plugin.lite.jsapi.comms.p2;
import com.tencent.mm.plugin.lite.jsapi.comms.p3;
import com.tencent.mm.plugin.lite.jsapi.comms.p5;
import com.tencent.mm.plugin.lite.jsapi.comms.q2;
import com.tencent.mm.plugin.lite.jsapi.comms.q3;
import com.tencent.mm.plugin.lite.jsapi.comms.r1;
import com.tencent.mm.plugin.lite.jsapi.comms.r3;
import com.tencent.mm.plugin.lite.jsapi.comms.r5;
import com.tencent.mm.plugin.lite.jsapi.comms.s1;
import com.tencent.mm.plugin.lite.jsapi.comms.s5;
import com.tencent.mm.plugin.lite.jsapi.comms.t0;
import com.tencent.mm.plugin.lite.jsapi.comms.t1;
import com.tencent.mm.plugin.lite.jsapi.comms.t3;
import com.tencent.mm.plugin.lite.jsapi.comms.t5;
import com.tencent.mm.plugin.lite.jsapi.comms.u0;
import com.tencent.mm.plugin.lite.jsapi.comms.u1;
import com.tencent.mm.plugin.lite.jsapi.comms.u3;
import com.tencent.mm.plugin.lite.jsapi.comms.v1;
import com.tencent.mm.plugin.lite.jsapi.comms.v2;
import com.tencent.mm.plugin.lite.jsapi.comms.v3;
import com.tencent.mm.plugin.lite.jsapi.comms.v5;
import com.tencent.mm.plugin.lite.jsapi.comms.w0;
import com.tencent.mm.plugin.lite.jsapi.comms.w1;
import com.tencent.mm.plugin.lite.jsapi.comms.w2;
import com.tencent.mm.plugin.lite.jsapi.comms.w3;
import com.tencent.mm.plugin.lite.jsapi.comms.w5;
import com.tencent.mm.plugin.lite.jsapi.comms.x0;
import com.tencent.mm.plugin.lite.jsapi.comms.x5;
import com.tencent.mm.plugin.lite.jsapi.comms.y1;
import com.tencent.mm.plugin.lite.jsapi.comms.z0;
import com.tencent.mm.plugin.lite.jsapi.comms.z2;
import com.tencent.mm.plugin.lite.jsapi.comms.z4;
import com.tencent.mm.plugin.lite.jsapi.module.LiteAppDebugPannelModule;
import com.tencent.mm.plugin.lite.nfc.hce.LiteAppNFCModule;
import com.tencent.mm.plugin.lite.secure.LiteAppSecureModule;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import ph5.c1;
import q90.d4;
import r90.c4;

/* loaded from: classes12.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005e, code lost:
    
        r1 = com.tencent.mm.plugin.lite.p.f135520a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppProcessProfileInit", "copyLibs file " + r7, null);
        r1 = com.tencent.mm.vfs.w6.O("assets:///LiteappBaseLib/" + r7, 0, -1);
        com.tencent.mm.vfs.w6.v(r6.o());
        r8 = new com.tencent.mm.vfs.r6(r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
    
        if (r8.m() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        r8.l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009f, code lost:
    
        com.tencent.mm.vfs.w6.S(r8.o(), r1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppProcessProfileInit", "copyBundlePackage path: %s", r8.o());
        com.tencent.mm.mm7zip.SevenZipUtil.extract(com.tencent.mm.vfs.w6.i(r8.o(), false), com.tencent.mm.vfs.w6.i(r4, true));
        r8.l();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.LiteAppProcessProfileInit"
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.AssetManager r1 = r1.getAssets()
            java.lang.String r2 = "LiteappBaseLib"
            java.lang.String[] r1 = r1.list(r2)
            r2 = 0
            if (r1 == 0) goto Ld1
            r3 = -1
            com.tencent.mm.plugin.lite.o r4 = com.tencent.mm.plugin.lite.p.f135520a     // Catch: java.lang.Exception -> Lc6
            java.lang.String r4 = "LiteappBaseLib files count: %d"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lc6
            int r7 = r1.length     // Catch: java.lang.Exception -> Lc6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> Lc6
            r6[r2] = r7     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r6)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r4 = com.tencent.mm.plugin.lite.logic.p2.a()     // Catch: java.lang.Exception -> Lc6
            boolean r6 = com.tencent.mm.vfs.w6.k(r4)     // Catch: java.lang.Exception -> Lc6
            if (r6 == 0) goto L30
            com.tencent.mm.vfs.w6.g(r4, r5)     // Catch: java.lang.Exception -> Lc6
        L30:
            com.tencent.mm.vfs.w6.v(r4)     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Exception -> Lc6
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> Lc6
            java.io.File r7 = r7.getCacheDir()     // Catch: java.lang.Exception -> Lc6
            java.lang.String r8 = "liteapp"
            r6.<init>(r7, r8)     // Catch: java.lang.Exception -> Lc6
            java.util.Iterator r1 = kotlin.jvm.internal.c.a(r1)     // Catch: java.lang.Exception -> Lc6
        L44:
            r7 = r1
            kotlin.jvm.internal.b r7 = (kotlin.jvm.internal.b) r7     // Catch: java.lang.Exception -> Lc6
            boolean r8 = r7.hasNext()     // Catch: java.lang.Exception -> Lc6
            if (r8 == 0) goto Ld1
            java.lang.Object r7 = r7.next()     // Catch: java.lang.Exception -> Lc6
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> Lc6
            kotlin.jvm.internal.o.d(r7)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r8 = ".7z"
            boolean r8 = wk5.i0.l(r7, r8, r2)     // Catch: java.lang.Exception -> Lc6
            if (r8 == 0) goto L44
            com.tencent.mm.plugin.lite.o r1 = com.tencent.mm.plugin.lite.p.f135520a     // Catch: java.lang.Exception -> Lc6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc6
            r1.<init>()     // Catch: java.lang.Exception -> Lc6
            java.lang.String r8 = "copyLibs file "
            r1.append(r8)     // Catch: java.lang.Exception -> Lc6
            r1.append(r7)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc6
            r8 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r8)     // Catch: java.lang.Exception -> Lc6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc6
            r1.<init>()     // Catch: java.lang.Exception -> Lc6
            java.lang.String r8 = "assets:///LiteappBaseLib/"
            r1.append(r8)     // Catch: java.lang.Exception -> Lc6
            r1.append(r7)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc6
            byte[] r1 = com.tencent.mm.vfs.w6.O(r1, r2, r3)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r8 = r6.o()     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.vfs.w6.v(r8)     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.vfs.r6 r8 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Exception -> Lc6
            r8.<init>(r6, r7)     // Catch: java.lang.Exception -> Lc6
            boolean r6 = r8.m()     // Catch: java.lang.Exception -> Lc6
            if (r6 == 0) goto L9f
            r8.l()     // Catch: java.lang.Exception -> Lc6
        L9f:
            java.lang.String r6 = r8.o()     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.vfs.w6.S(r6, r1)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r1 = "copyBundlePackage path: %s"
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lc6
            java.lang.String r7 = r8.o()     // Catch: java.lang.Exception -> Lc6
            r6[r2] = r7     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r6)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r1 = r8.o()     // Catch: java.lang.Exception -> Lc6
            java.lang.String r1 = com.tencent.mm.vfs.w6.i(r1, r2)     // Catch: java.lang.Exception -> Lc6
            java.lang.String r4 = com.tencent.mm.vfs.w6.i(r4, r5)     // Catch: java.lang.Exception -> Lc6
            com.tencent.mm.mm7zip.SevenZipUtil.extract(r1, r4)     // Catch: java.lang.Exception -> Lc6
            r8.l()     // Catch: java.lang.Exception -> Lc6
            goto Ld1
        Lc6:
            r1 = move-exception
            com.tencent.mm.plugin.lite.o r4 = com.tencent.mm.plugin.lite.p.f135520a
            java.lang.String r4 = ""
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r4, r2)
            return r3
        Ld1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.o.a():int");
    }

    public final WxaLiteAppStartReport b(int i16, WxaLiteAppStartReport reportLiteApp) {
        kotlin.jvm.internal.o.g(reportLiteApp, "reportLiteApp");
        o oVar = p.f135520a;
        m2.j("MicroMsg.LiteAppProcessProfileInit", "doInit", null);
        synchronized (this) {
            o oVar2 = p.f135520a;
            AtomicBoolean atomicBoolean = p.f135521b;
            if (atomicBoolean.get()) {
                LiteAppReporter liteAppReporter = reportLiteApp.I;
                if (liteAppReporter != null) {
                    liteAppReporter.logStart(StartAction.BASE_ENVIRONMENT_PRELOADED);
                    reportLiteApp.I.logStart(StartAction.LOAD_BASE_ENVIRONMENT_SUCCESS);
                }
                reportLiteApp.f27540w = true;
                reportLiteApp.f27537t = true;
                if (i16 == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1404, 1);
                } else if (i16 == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1404, 3);
                }
                reportLiteApp.f27528h = true;
                return reportLiteApp;
            }
            atomicBoolean.set(true);
            p.f135524e = x8.m1(com.tencent.mm.booter.s.b(a3.f181960a).a(".com.tencent.mm.debug.liteapp.not.use.bundle.package"), false);
            LiteAppReporter liteAppReporter2 = reportLiteApp.I;
            if (liteAppReporter2 != null) {
                liteAppReporter2.logStart(StartAction.LOAD_BASE_ENVIRONMENT);
            }
            reportLiteApp.f27527g = true;
            LiteAppReporter liteAppReporter3 = reportLiteApp.I;
            if (liteAppReporter3 != null) {
                liteAppReporter3.logStart(StartAction.BASE_ENVIRONMENT_NOT_PRELOADED);
            }
            m2.j("MicroMsg.LiteAppProcessProfileInit", "real doInit", null);
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            kotlin.jvm.internal.o.d(stackTrace);
            for (StackTraceElement stackTraceElement : stackTrace) {
                o oVar3 = p.f135520a;
                m2.j("MicroMsg.LiteAppProcessProfileInit", stackTraceElement.toString(), null);
            }
            w.initLib();
            o oVar4 = p.f135520a;
            if (!p.f135522c) {
                oVar4.e(reportLiteApp);
            }
            oVar4.c(reportLiteApp);
            LiteAppReporter liteAppReporter4 = reportLiteApp.I;
            if (liteAppReporter4 != null) {
                liteAppReporter4.logStart(StartAction.LOAD_BASE_ENVIRONMENT_SUCCESS);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1404, i16);
            reportLiteApp.f27540w = false;
            reportLiteApp.f27537t = false;
            reportLiteApp.f27528h = false;
            return reportLiteApp;
        }
    }

    public final void c(WxaLiteAppStartReport wxaLiteAppStartReport) throws SecurityException, IOException {
        zz2.g gVar;
        yz2.d dVar;
        o oVar = p.f135520a;
        m2.j("MicroMsg.LiteAppProcessProfileInit", "start init lvcpp", null);
        LiteAppCenter.updateDarkMode(oj.C());
        LiteAppCenter.fontScaleFollowSystem = false;
        LiteAppCenter.registerModule("wxalitec8a16f9bf80f65dffb97cdf7760c1142", "debugPannel", LiteAppDebugPannelModule.class);
        LiteAppCenter.registerModule("gyroscope", LiteAppModuleGyroscope.class);
        LiteAppCenter.registerModule("motion", LiteAppModuleMotion.class);
        LiteAppCenter.registerModule("nfc", LiteAppNFCModule.class);
        LiteAppCenter.registerModule("secure", LiteAppSecureModule.class);
        LiteAppCenter.registerModule("wx", LiteAppModuleWx.class);
        LiteAppCenter.addJsApi("login", (Class<? extends qc.b>) z2.class);
        LiteAppCenter.addJsApi("session", (Class<? extends qc.b>) c5.class);
        LiteAppCenter.addJsApi("startWebView", (Class<? extends qc.b>) p5.class);
        LiteAppCenter.addJsApi("openUserProfile", (Class<? extends qc.b>) e03.c.class);
        LiteAppCenter.addJsApi("doGoToRecVideoList", (Class<? extends qc.b>) e03.a.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME, (Class<? extends qc.b>) v2.class);
        LiteAppCenter.addJsApi("sendAppMessage", (Class<? extends qc.b>) n4.class);
        LiteAppCenter.addJsApi("webSendAppMessage", (Class<? extends qc.b>) s5.class);
        LiteAppCenter.addJsApi(d1.NAME, (Class<? extends qc.b>) i5.class);
        LiteAppCenter.addJsApi("webShareTimeline", (Class<? extends qc.b>) t5.class);
        LiteAppCenter.addJsApi("openFinderView", (Class<? extends qc.b>) b03.t.class);
        LiteAppCenter.addJsApi("preloadFinderFeed", (Class<? extends qc.b>) b03.u.class);
        LiteAppCenter.addJsApi("handleFinderJump", (Class<? extends qc.b>) b03.f.class);
        LiteAppCenter.addJsApi(Scopes.PROFILE, (Class<? extends qc.b>) b4.class);
        LiteAppCenter.addJsApi("addContact", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.k.class);
        LiteAppCenter.addJsApi("preloadMiniProgramContacts", (Class<? extends qc.b>) wz2.c.class);
        LiteAppCenter.addJsApi("preloadMiniProgramEnv", (Class<? extends qc.b>) wz2.d.class);
        LiteAppCenter.addJsApi(le.NAME, (Class<? extends qc.b>) w5.class);
        LiteAppCenter.addJsApi("batchAddCard", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.l.class);
        LiteAppCenter.addJsApi("calRqt", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.m.class);
        LiteAppCenter.addJsApi("jumpToBizProfile", (Class<? extends qc.b>) q2.class);
        LiteAppCenter.addJsApi("openFinderTopicView", (Class<? extends qc.b>) b03.s.class);
        LiteAppCenter.addJsApi("openFinderPostView", (Class<? extends qc.b>) b03.o.class);
        LiteAppCenter.addJsApi("getFinderLivePreviewUrl", (Class<? extends qc.b>) b03.e.class);
        LiteAppCenter.addJsApi("openFinderCreateAcctView", (Class<? extends qc.b>) b03.k.class);
        LiteAppCenter.addJsApi("openFinderCreateContactHalfVC", (Class<? extends qc.b>) b03.m.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi.f.NAME, (Class<? extends qc.b>) b03.h.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME, (Class<? extends qc.b>) b03.p.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.finder.d0.NAME, (Class<? extends qc.b>) b03.i.class);
        LiteAppCenter.addJsApi("openFinderSearchView", (Class<? extends qc.b>) b03.q.class);
        LiteAppCenter.addJsApi("openFinderTimeLineView", (Class<? extends qc.b>) b03.r.class);
        LiteAppCenter.addJsApi("getFinderAliasInfos", (Class<? extends qc.b>) b03.a.class);
        LiteAppCenter.addJsApi("prerenderMiniProgram", (Class<? extends qc.b>) wz2.b.class);
        LiteAppCenter.addJsApi("verifiyWXPassword", (Class<? extends qc.b>) b03.v.class);
        LiteAppCenter.addJsApi("webTransfer", (Class<? extends qc.b>) v5.class);
        LiteAppCenter.addJsApi("downloadGameVideo", (Class<? extends qc.b>) c03.b.class);
        LiteAppCenter.addJsApi("getFinderLivePreviewMicCover", (Class<? extends qc.b>) b03.c.class);
        LiteAppCenter.addJsApi("uploadGameMediaFile", (Class<? extends qc.b>) c03.n.class);
        LiteAppCenter.addJsApi("wxalite5d5719b5b15738e645a321789ebccb5d", "getUin", com.tencent.mm.plugin.lite.jsapi.comms.m2.class);
        LiteAppCenter.addJsApi("startGameLifeConversation", (Class<? extends qc.b>) c03.l.class);
        LiteAppCenter.addJsApi("openGameLifeChatroom", (Class<? extends qc.b>) c03.i.class);
        LiteAppCenter.addJsApi("quitGameLifeChatroom", (Class<? extends qc.b>) c03.k.class);
        LiteAppCenter.addJsApi("chatRoomAtMember", (Class<? extends qc.b>) c03.a.class);
        LiteAppCenter.addJsApi("getAccountInfo", (Class<? extends qc.b>) b2.class);
        LiteAppCenter.addJsApi("setBackgroundAudioStateMV", (Class<? extends qc.b>) LiteAppJsApiSetBackgroundAudioStateMV.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.NAME, (Class<? extends qc.b>) LiteAppJsApiGetBackgroundAudioState.class);
        LiteAppCenter.addJsApi("extTransfer", (Class<? extends qc.b>) y1.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.contact.c0.NAME, (Class<? extends qc.b>) v1.class);
        LiteAppCenter.addJsApi(y0.NAME, (Class<? extends qc.b>) b03.x.class);
        LiteAppCenter.addJsApi("getLiveInfo", (Class<? extends qc.b>) b03.z.class);
        LiteAppCenter.addJsApi("liveCustomBusiness", (Class<? extends qc.b>) b03.g.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.finder.s.NAME, (Class<? extends qc.b>) b03.a0.class);
        LiteAppCenter.addJsApi("postDataToMiniProgram", (Class<? extends qc.b>) q3.class);
        LiteAppCenter.addJsApi("closeWindow", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.t.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.finder.c0.NAME, (Class<? extends qc.b>) c3.class);
        LiteAppCenter.addJsApi("getMsgProofItems", (Class<? extends qc.b>) h2.class);
        LiteAppCenter.addJsApi(a51.e.NAME, (Class<? extends qc.b>) i3.class);
        LiteAppCenter.addJsApi("doExposePreparation", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.z.class);
        LiteAppCenter.addJsApi("chooseChatRoomMember", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.p.class);
        LiteAppCenter.addJsApi("privateGetContext", (Class<? extends qc.b>) v3.class);
        LiteAppCenter.addJsApi("selectBank", (Class<? extends qc.b>) m4.class);
        if (bv4.n0.c(bv2.k.class) != null) {
            ((com.tencent.mm.plugin.game.luggage.e0) ((bv2.k) bv4.n0.c(bv2.k.class))).getClass();
            HashMap map = new HashMap();
            map.put(com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.NAME, iv2.f.class);
            map.put("bookDownloadGame", iv2.h.class);
            map.put(com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.NAME, iv2.i.class);
            map.put("getDownloadWidgetTaskInfos", iv2.k.class);
            map.put(com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0.NAME, iv2.m.class);
            map.put(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.NAME, iv2.q.class);
            map.put("jumpDownloaderWidget", iv2.s.class);
            map.put("launchApplication", iv2.w.class);
            map.put(h1.NAME, iv2.c0.class);
            map.put("openGameUrlWithExtraWebView", iv2.z.class);
            map.put(l1.NAME, iv2.e0.class);
            map.put(zb.NAME, iv2.h0.class);
            map.put("startGameWebview", iv2.p0.class);
            map.put("startGameWebView", iv2.p0.class);
            map.put("openGameCenter", iv2.x.class);
            map.put("openGameTabHome", iv2.y.class);
            ((d4) ((c4) bv4.n0.c(c4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getNameOfLiteAppJsApiOpenAdCanvas", "com.tencent.mm.feature.sns.LiteAppJsApiService");
            SnsMethodCalculate.markEndTimeMs("getNameOfLiteAppJsApiOpenAdCanvas", "com.tencent.mm.feature.sns.LiteAppJsApiService");
            ((d4) ((c4) bv4.n0.c(c4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getClassOfLiteAppJsApiOpenAdCanvas", "com.tencent.mm.feature.sns.LiteAppJsApiService");
            SnsMethodCalculate.markEndTimeMs("getClassOfLiteAppJsApiOpenAdCanvas", "com.tencent.mm.feature.sns.LiteAppJsApiService");
            map.put("openAdCanvas", ft3.r.class);
            map.put("sendGameShareCard", iv2.j0.class);
            map.put("sendGameNameCard", iv2.i0.class);
            map.put("gameShareTimeline", iv2.j.class);
            map.put("showInputToolView", iv2.o0.class);
            map.put("initGameLiteApp", iv2.o.class);
            map.put("setGameTab", iv2.k0.class);
            map.put("handleGameTabNavigationEvent", iv2.n.class);
            map.put("showCloudGameUI", iv2.m0.class);
            LiteAppCenter.addJsApi((Map<String, Class>) map);
        }
        LiteAppCenter.addJsApi("emoticonReward", (Class<? extends qc.b>) f1.class);
        LiteAppCenter.addJsApi("emoticonSingleStatus", (Class<? extends qc.b>) j1.class);
        LiteAppCenter.addJsApi("emoticonOpenDetailVC", (Class<? extends qc.b>) u0.class);
        LiteAppCenter.addJsApi("emoticonOpenBrowseVC", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.s0.class);
        LiteAppCenter.addJsApi("emoticonSingleOperation", (Class<? extends qc.b>) i1.class);
        LiteAppCenter.addJsApi("emoticonBoardUpdateSearchText", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.b0.class);
        LiteAppCenter.addJsApi("emoticonStoreStatus", (Class<? extends qc.b>) t1.class);
        LiteAppCenter.addJsApi("emoticonStoreOperation", (Class<? extends qc.b>) r1.class);
        LiteAppCenter.addJsApi("emoticonDetailPageShare", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.d0.class);
        LiteAppCenter.addJsApi("emoticonUsePackInChat", (Class<? extends qc.b>) u1.class);
        LiteAppCenter.addJsApi("setSearchTagResult", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.h1.class);
        LiteAppCenter.addJsApi("emoticonOpenRewardCharts", (Class<? extends qc.b>) z0.class);
        LiteAppCenter.addJsApi("emoticonOpenSelfie", (Class<? extends qc.b>) a1.class);
        LiteAppCenter.addJsApi("emoticonOpenStoreBegReward", (Class<? extends qc.b>) b1.class);
        LiteAppCenter.addJsApi("emoticonOpenHalfScreenSendView", (Class<? extends qc.b>) x0.class);
        LiteAppCenter.addJsApi("emoticonStartSelect", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.l1.class);
        LiteAppCenter.addJsApi("emoticonStopSelect", (Class<? extends qc.b>) n1.class);
        LiteAppCenter.addJsApi("enterEmojiStore", (Class<? extends qc.b>) w1.class);
        LiteAppCenter.addJsApi("emoticonGetDesc", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.i0.class);
        LiteAppCenter.addJsApi("emoticonGetSingleEmotionPath", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.o0.class);
        LiteAppCenter.addJsApi("emoticonIPPageShare", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.p0.class);
        LiteAppCenter.addJsApi("emoticonDesignerProfileShare", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.c0.class);
        LiteAppCenter.addJsApi("emoticonOpenManageVC", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.y0.class);
        LiteAppCenter.addJsApi("emoticonOpenFullScreenSearch", (Class<? extends qc.b>) w0.class);
        LiteAppCenter.addJsApi("emoticonOpenChartsVC", (Class<? extends qc.b>) t0.class);
        LiteAppCenter.addJsApi("emoticonIsRewardClose", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.r0.class);
        LiteAppCenter.addJsApi("emoticonGetEmoticonDetail", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.m0.class);
        LiteAppCenter.addJsApi("emoticonGetEmoticonDesigner", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.k0.class);
        LiteAppCenter.addJsApi("emoticonDoMoreAction", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.e0.class);
        LiteAppCenter.addJsApi("emoticonPackButtonDesc", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.d1.class);
        LiteAppCenter.addJsApi("preDownloadLiteApp", (Class<? extends qc.b>) r3.class);
        LiteAppCenter.addJsApi("preloadVideo", (Class<? extends qc.b>) u3.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.y.class);
        LiteAppCenter.addJsApi("editImage", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.a0.class);
        LiteAppCenter.addJsApi("saveToPhotosAlbum", (Class<? extends qc.b>) l4.class);
        LiteAppCenter.addJsApi("sendFileMessage", (Class<? extends qc.b>) z4.class);
        LiteAppCenter.addJsApi((HashMap<String, qc.b>) xz2.i.b().f428513c.f428509a);
        synchronized (zz2.g.class) {
            if (zz2.g.f448461d == null) {
                zz2.g.f448461d = new zz2.g();
            }
            gVar = zz2.g.f448461d;
        }
        LiteAppCenter.addJsApi((Map<String, Class>) gVar.f448462a.f448459a);
        synchronized (yz2.d.class) {
            if (yz2.d.f440683d == null) {
                yz2.d.f440683d = new yz2.d();
            }
            dVar = yz2.d.f440683d;
        }
        LiteAppCenter.addJsApi((Map<String, Class>) dVar.f440684a.f440681a);
        LiteAppCenter.addJsApi("showTingWecoinPayPanel", (Class<? extends qc.b>) k5.class);
        LiteAppCenter.addJsApi("platformViewTapEvent", (Class<? extends qc.b>) p3.class);
        LiteAppCenter.addJsApi("getUserInfo", (Class<? extends qc.b>) n2.class);
        LiteAppCenter.addJsApi("sdkCgiReport", (Class<? extends qc.b>) d03.a.class);
        LiteAppCenter.addJsApi("getImageInfo", (Class<? extends qc.b>) f2.class);
        LiteAppCenter.addJsApi("changeViewStatus", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.n.class);
        LiteAppCenter.addJsApi("preloadPag", (Class<? extends qc.b>) t3.class);
        LiteAppCenter.addJsApi("sendSms", (Class<? extends qc.b>) b5.class);
        LiteAppCenter.addJsApi("limitedModeStatus", (Class<? extends qc.b>) w2.class);
        LiteAppCenter.addJsApi("compressImage", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.x.class);
        LiteAppCenter.addJsApi("getLiteAppPackageInfo", (Class<? extends qc.b>) g2.class);
        LiteAppCenter.addJsApi("releaseKeepAlive", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.d4.class);
        LiteAppCenter.addJsApi("getThemeColorForImage", (Class<? extends qc.b>) l2.class);
        LiteAppCenter.addJsApi("emoticonStartSelectV2", (Class<? extends qc.b>) m1.class);
        LiteAppCenter.addJsApi("emoticonStopSelectV2", (Class<? extends qc.b>) o1.class);
        LiteAppCenter.addJsApi("emoticonEnableSendButtonV2", (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.f0.class);
        LiteAppCenter.addJsApi("getServerTime", (Class<? extends qc.b>) i2.class);
        LiteAppCenter.addJsApi("openWeRun", (Class<? extends qc.b>) l3.class);
        LiteAppCenter.addJsApi("getWeRunStatus", (Class<? extends qc.b>) o2.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.lbs.f.NAME, (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.s.class);
        LiteAppCenter.addJsApi("openGameDetail", (Class<? extends qc.b>) c03.h.class);
        LiteAppCenter.addJsApi(com.tencent.mm.plugin.appbrand.jsapi.media.i2.NAME, (Class<? extends qc.b>) com.tencent.mm.plugin.lite.jsapi.comms.o.class);
        LiteAppCenter.addJsApi("shareMediaToTimeline", (Class<? extends qc.b>) g5.class);
        LiteAppCenter.addJsApi("openFinderMovieEditor", (Class<? extends qc.b>) x5.class);
        LiteAppCenter.addJsApi("getGameCenterEntranceState", (Class<? extends qc.b>) c03.c.class);
        LiteAppCenter.addJsApi("openGameCenterEntrance", (Class<? extends qc.b>) c03.f.class);
        LiteAppCenter.addJsApi("getBindPhoneState", (Class<? extends qc.b>) c2.class);
        LiteAppCenter.addJsApi("startBindPhone", (Class<? extends qc.b>) l5.class);
        LiteAppCenter.addJsApi("nativeShareToGameLive", (Class<? extends qc.b>) c03.e.class);
        LiteAppCenter.addJsApi("recognizeQRCode", (Class<? extends qc.b>) LiteAppJsApiRecognizeQRCode.class);
        LiteAppCenter.addJsApi("handleQRCode", (Class<? extends qc.b>) p2.class);
        LiteAppCenter.addJsApi("fetchQRCodeInfo", (Class<? extends qc.b>) a2.class);
        LiteAppCenter.addJsApi("sendMessageToSource", (Class<? extends qc.b>) a5.class);
        LiteAppCenter.addJsApi("reportCustomEvent", (Class<? extends qc.b>) a03.b.class);
        LiteAppCenter.addJsApi("reportCustomCgiEvent", (Class<? extends qc.b>) a03.a.class);
        LiteAppCenter.addJsApi("openGamePluginSettingPage", (Class<? extends qc.b>) c03.j.class);
        LiteAppCenter.addJsApi("loadMoreGamePluginMessages", (Class<? extends qc.b>) c03.d.class);
        LiteAppCenter.addJsApi("requestPreviewFileInfo", (Class<? extends qc.b>) e4.class);
        LiteAppCenter.addJsApi("requestPreviewFileImage", (Class<? extends qc.b>) e4.class);
        LiteAppCenter.addJsApi("startDownloadChatFile", (Class<? extends qc.b>) o5.class);
        LiteAppCenter.addJsApi("pauseDownloadChatFile", (Class<? extends qc.b>) n3.class);
        LiteAppCenter.addJsApi("queryChatFileStatus", (Class<? extends qc.b>) o5.class);
        LiteAppCenter.addJsApi("openBizTimelinePublish", (Class<? extends qc.b>) e3.class);
        LiteAppCenter.addJsApi("openCTID", (Class<? extends qc.b>) f3.class);
        LiteAppCenter.addJsApi(de.NAME, (Class<? extends qc.b>) r5.class);
        LiteAppCenter.addJsApi("processImage", (Class<? extends qc.b>) w3.class);
        LiteAppCenter.addJsApi("emoticonStorePersonalCenterPageRoute", (Class<? extends qc.b>) s1.class);
        LiteAppCenter.addJsApi("getEmoticonPersonalCenterPageConfig", (Class<? extends qc.b>) d2.class);
        LiteAppCenter.addJsApi(a71.c.NAME, (Class<? extends qc.b>) j3.class);
        if (bv4.n0.c(i40.q.class) != null) {
            ((rd5.t0) rd5.t0.f344539d).g(i.f134975d);
        }
        if (bv4.n0.c(c4.class) != null) {
            ((d4) ((c4) bv4.n0.c(c4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("registerAdLiteAppJsApis", "com.tencent.mm.feature.sns.LiteAppJsApiService");
            ht3.a aVar = ht3.a.f264810a;
            SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
            try {
                if (ht3.a.f264811b.compareAndSet(0, 1)) {
                    m2.j("SnsAdJs.Register", "the ad lite app registered", null);
                    ht3.a aVar2 = ht3.a.f264810a;
                    aVar2.a();
                    aVar2.b();
                }
            } catch (Throwable th6) {
                m2.e("SnsAdJs.Register", "the register has error, " + th6.getMessage(), null);
            }
            SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
            SnsMethodCalculate.markEndTimeMs("registerAdLiteAppJsApis", "com.tencent.mm.feature.sns.LiteAppJsApiService");
        }
        if (bv4.n0.c(zz.x.class) != null) {
            ((hk.e) ((zz.x) bv4.n0.c(zz.x.class))).getClass();
            LiteAppCenter.addJsApi((Map<String, Class>) ph5.b1.d(new oh5.l("favoriteAction", hk.k.class)));
        }
        if (bv4.n0.c(mh4.a1.class) != null) {
            ((sb0.n2) ((mh4.a1) bv4.n0.c(mh4.a1.class))).getClass();
            LiteAppCenter.addJsApi((Map<String, Class>) c1.j(new oh5.l("removeMinimizeTask", xh4.r.class), new oh5.l("isTaskMinimized", xh4.l.class), new oh5.l("isMinimizeTaskEnabled", xh4.k.class), new oh5.l("addMinimizeTask", xh4.b.class), new oh5.l("getSearchData", xh4.h.class), new oh5.l("getSearchSuggestionData", xh4.i.class), new oh5.l("querySearchWeb", xh4.o.class), new oh5.l("getPermanentData", xh4.g.class), new oh5.l("removePermanentData", xh4.s.class), new oh5.l("savePermanentData", xh4.y.class), new oh5.l("getTeachSearchData", xh4.j.class), new oh5.l("reportSearchRealTimeStatistics", xh4.t.class), new oh5.l("reportSearchStatistics", xh4.u.class), new oh5.l("fetchUniformReddot", xh4.d.class), new oh5.l("fetchUniformReddotList", xh4.e.class), new oh5.l("disposeUniformReddot", xh4.c.class), new oh5.l("observeUniformReddot", xh4.n.class), new oh5.l("getExpConfig", xh4.f.class), new oh5.l("systemCapabilityAuthorizationStatus", xh4.a0.class), new oh5.l("requestSystemCapabilityAuthorization", xh4.x.class), new oh5.l("registerNativeEventMonitor", xh4.q.class), new oh5.l("startCircleToSearch", xh4.z.class)));
        }
        if (bv4.n0.c(tb0.s0.class) != null) {
            ((com.tencent.mm.plugin.webview.ui.tools.liteappapi.j) ((tb0.s0) bv4.n0.c(tb0.s0.class))).getClass();
            LiteAppCenter.addJsApi((Map<String, Class>) c1.j(new oh5.l("openCameraForImageSearch", com.tencent.mm.plugin.webview.ui.tools.liteappapi.e.class), new oh5.l("updateSearchReddotTimeStamps", com.tencent.mm.plugin.webview.ui.tools.liteappapi.i.class), new oh5.l(vd.NAME, com.tencent.mm.plugin.webview.ui.tools.liteappapi.h.class), new oh5.l(wa.NAME, com.tencent.mm.plugin.webview.ui.tools.liteappapi.f.class), new oh5.l("removePreloadWebSearchPage", com.tencent.mm.plugin.webview.ui.tools.liteappapi.g.class)));
        }
        if (bv4.n0.c(h94.x.class) != null) {
            ((wa0.d0) ((h94.x) bv4.n0.c(h94.x.class))).getClass();
            LiteAppCenter.addJsApi((Map<String, Class>) c1.j(new oh5.l("queryWebCommCgi", m94.a.class), new oh5.l("getTopStoryTabConfig", m94.f.class), new oh5.l("searchDataHasResult", m94.m.class), new oh5.l("getSearchDisplayNameList", m94.e.class), new oh5.l("getK1KData", m94.c.class), new oh5.l("openK1KWebview", m94.l.class), new oh5.l("startSearchItemDetailPage", m94.p.class), new oh5.l(x61.z.NAME, m94.d.class), new oh5.l("showNavBarShadow", m94.o.class), new oh5.l("hideNavBarShadow", m94.h.class), new oh5.l("k1kContainerCommand", m94.k.class), new oh5.l("batchGetUserIcon", m94.b.class)));
        }
        Context context = a3.f181960a;
        Point pointH = oj.h(context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int iJ = nk.j(context);
        int iC = nk.c(context);
        int i16 = displayMetrics.densityDpi;
        int i17 = pointH.x;
        int i18 = pointH.y;
        float f16 = displayMetrics.density;
        float f17 = 48 * f16;
        LiteAppCenter.mDisplayMetrics = displayMetrics;
        o oVar2 = p.f135520a;
        m2.j("MicroMsg.LiteAppProcessProfileInit", "SetDisplayParams w=%d h=%d screen=%d,%d, density=%f dpi=%d, statusBar=%d actionBarHeight:%f, navigationBarHeight:%d", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(pointH.x), Integer.valueOf(pointH.y), Float.valueOf(f16), Integer.valueOf(i16), Integer.valueOf(iJ), Float.valueOf(f17), Integer.valueOf(iC));
        LiteAppCenter.setDisplayParams(0L, i17 / f16, i18 / f16, pointH.x / f16, pointH.y / f16, i16, f16, f17 / f16, iJ / f16, iC / f16);
        wxaLiteAppStartReport.f27541x = System.currentTimeMillis();
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        Object liteAppBaseLibLock = com.tencent.mm.plugin.lite.logic.z0.r().f135455b;
        kotlin.jvm.internal.o.f(liteAppBaseLibLock, "liteAppBaseLibLock");
        synchronized (liteAppBaseLibLock) {
            o oVar3 = p.f135520a;
            m2.j("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibTable", null);
            w.initLib();
            String strA = com.tencent.mm.plugin.lite.logic.p2.a();
            if (oVar3.a() != 0) {
                m2.e("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibTable copyLibs error.", null);
            } else {
                WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoT = com.tencent.mm.plugin.lite.logic.z0.r().t(liteAppReporter);
                String baseLibVersionByPath = LiteAppCenter.getBaseLibVersionByPath(strA);
                m2.j("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibTable local: " + wxaLiteAppBaselibInfoT + ", assetsVersion: " + baseLibVersionByPath, null);
                if (wxaLiteAppBaselibInfoT == null) {
                    oVar3.g(liteAppReporter);
                } else if (LiteAppCenter.versionGreater(baseLibVersionByPath, LiteAppCenter.getBaseLibVersionByPath(w6.i(wxaLiteAppBaselibInfoT.path, false)))) {
                    oVar3.g(liteAppReporter);
                }
            }
        }
        if (p.f135524e) {
            m2.j("MicroMsg.LiteAppProcessProfileInit", "updateLiteAppTable ignore.", null);
        } else {
            String[] list = a3.f181960a.getAssets().list("LiteappPackage");
            if (list != null) {
                for (String str : list) {
                    kotlin.jvm.internal.o.d(str);
                    String strSubstring = str.substring(0, wk5.n0.H(str, '_', 0, false, 6, null));
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    com.tencent.mm.plugin.lite.logic.z0.r().f135457d.add(strSubstring);
                }
            }
        }
        wxaLiteAppStartReport.f27542y = System.currentTimeMillis() - wxaLiteAppStartReport.f27541x;
        o oVar4 = p.f135520a;
        m2.j("MicroMsg.LiteAppProcessProfileInit", "end init lvcpp", null);
    }

    public final void d() {
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = com.tencent.mm.plugin.lite.logic.z0.r().s(null);
        if (wxaLiteAppBaselibInfoS == null) {
            o oVar = p.f135520a;
            m2.e("MicroMsg.LiteAppProcessProfileInit", "latestLiteAppBaselibInfo is null!", null);
            return;
        }
        if (wxaLiteAppBaselibInfoS.isDebug()) {
            o oVar2 = p.f135520a;
            m2.j("MicroMsg.LiteAppProcessProfileInit", "preload base lib using rdm version", null);
            LiteAppCenter.setPath(w6.i(wxaLiteAppBaselibInfoS.path, false), LiteAppCenter.FRAMEWORK_TYPE_BASE);
            return;
        }
        String str = wxaLiteAppBaselibInfoS.path;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            LiteAppCenter.setPath(w6.i(str, false), LiteAppCenter.FRAMEWORK_TYPE_BASE);
        } else {
            o oVar3 = p.f135520a;
            m2.e("MicroMsg.LiteAppProcessProfileInit", "baselibFile not exists!", null);
        }
    }

    public final void e(WxaLiteAppStartReport reportLiteApp) {
        kotlin.jvm.internal.o.g(reportLiteApp, "reportLiteApp");
        o oVar = p.f135520a;
        m2.j("MicroMsg.LiteAppProcessProfileInit", "setupLiteApp", null);
        List list = w.f135846n;
        if (!LiteAppCenter.isInitialized) {
            LiteAppCenter.setWxaLiteAppCallback(new w());
            com.tencent.mm.app.c5.b().a(new n0());
            LiteAppCenter.isInitialized = true;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gc.b bVar = new gc.b(context, "liteApp");
        bVar.f237176f = false;
        rc.c.f344136a = new j();
        reportLiteApp.f27538u = System.currentTimeMillis();
        bv4.m mVarC = bv4.n0.c(qt1.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        JSONObject jSONObject = new JSONObject();
        nt1.g gVar = (nt1.g) ((qt1.t) mVarC);
        if (kotlin.jvm.internal.o.b(gVar.f314586d, "")) {
            String str = com.tencent.mm.smiley.p0.f182850f;
            if (!w6.k(str)) {
                str = com.tencent.mm.smiley.p0.f182851g;
            }
            gVar.f314586d = str;
        }
        jSONObject.put("SystemEmojiResPath", gVar.f314586d);
        if (kotlin.jvm.internal.o.b(gVar.f314587e, "")) {
            gVar.f314587e = com.tencent.mm.smiley.s1.f182888q;
        }
        jSONObject.put("QQSmileyDirPath", gVar.f314587e);
        if (kotlin.jvm.internal.o.b(gVar.f314588f, "")) {
            gVar.f314588f = com.tencent.mm.smiley.s1.f182887p;
        }
        jSONObject.put("NewSmileyDirPath", gVar.f314588f);
        jSONObject.put("EmojiPanelConfigPath", gVar.aa());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("initParams", jSONObject);
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bVar.f237177g = ph5.b0.c(string);
        qf5.n.i().f336591l = new k();
        if (qy1.d.g().l("clicfg_liteapp_engine_group_enable", true, true, true)) {
            qf5.n.i().f336590k = new m();
        }
        gc.c.f237188a = bVar;
        Context context2 = bVar.f237171a;
        kotlin.jvm.internal.o.g(context2, "<set-?>");
        gc.c.f237189b = context2;
        gc.b bVar2 = gc.c.f237188a;
        if (bVar2 == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        String packageName = bVar2.f237171a.getPackageName();
        kotlin.jvm.internal.o.f(packageName, "getPackageName(...)");
        gc.c.f237190c = packageName;
        gc.b bVar3 = gc.c.f237188a;
        if (bVar3 == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        qf5.h hVar = new qf5.h(bVar3.f237171a);
        hc.a aVar = new hc.a();
        HashSet hashSet = hVar.f336573c;
        if (!hashSet.contains(aVar)) {
            hashSet.add(aVar);
        }
        hVar.f336571a = bVar3.f237172b;
        hVar.f336575e.addAll(bVar3.f237175e);
        hVar.f336574d = new gc.a();
        gc.b bVar4 = gc.c.f237188a;
        if (bVar4 == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        Boolean boolValueOf = Boolean.valueOf(bVar4.f237176f);
        if (gc.c.f237188a == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        hVar.f336572b = bVar3.f237173c;
        hVar.f336577g = bVar3.f237177g;
        qf5.n nVar = bVar3.f237174d;
        nVar.f336580a = hVar;
        tf5.b bVar5 = hVar.f336574d;
        if (bVar5 != null) {
            tf5.c.f364289a = bVar5;
        }
        if (boolValueOf.booleanValue()) {
            nVar.n();
        }
        reportLiteApp.f27539v = System.currentTimeMillis() - reportLiteApp.f27538u;
        yq.k.f438418a = new n();
        p.f135522c = true;
    }

    public final WxaLiteAppBaselibInfo f(LiteAppReporter liteAppReporter) {
        Object liteAppBaseLibLock = com.tencent.mm.plugin.lite.logic.z0.r().f135455b;
        kotlin.jvm.internal.o.f(liteAppBaseLibLock, "liteAppBaseLibLock");
        synchronized (liteAppBaseLibLock) {
            o oVar = p.f135520a;
            m2.j("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibTableUseAsset", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            w.initLib();
            if (oVar.a() != 0) {
                m2.e("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibTable copyLibs error.", null);
                return null;
            }
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoG = oVar.g(liteAppReporter);
            m2.j("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibTableUseAsset Execution time:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            return wxaLiteAppBaselibInfoG;
        }
    }

    public final WxaLiteAppBaselibInfo g(LiteAppReporter liteAppReporter) {
        w.initLib();
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.COPY_BUILTIN_BASE_LIBRARY);
        }
        try {
            String strA = com.tencent.mm.plugin.lite.logic.p2.a();
            String baseLibVersionByPath = LiteAppCenter.getBaseLibVersionByPath(strA);
            kotlin.jvm.internal.o.d(baseLibVersionByPath);
            String strSubstring = baseLibVersionByPath.substring(0, wk5.n0.H(baseLibVersionByPath, '.', 0, false, 6, null));
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = new WxaLiteAppBaselibInfo();
            wxaLiteAppBaselibInfo.majorVersion = strSubstring;
            wxaLiteAppBaselibInfo.path = strA;
            wxaLiteAppBaselibInfo.version = baseLibVersionByPath;
            wxaLiteAppBaselibInfo.type = "bundle";
            wxaLiteAppBaselibInfo.updateTime = System.currentTimeMillis() / 1000;
            o oVar = p.f135520a;
            m2.j("MicroMsg.LiteAppProcessProfileInit", "updateBaseLibUseAsset assetsVersion: " + baseLibVersionByPath + ", bundlePath: " + strA, null);
            com.tencent.mm.plugin.lite.logic.z0.r().S(wxaLiteAppBaselibInfo);
            d();
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.COPY_BUILTIN_BASE_LIBRARY_SUCCESS);
            }
            m2.j("MicroMsg.LiteAppProcessProfileInit", "Preload base lib use asset, path:" + strA, null);
            return wxaLiteAppBaselibInfo;
        } catch (Exception e16) {
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.COPY_BUILTIN_BASE_LIBRARY_FAILED);
            }
            o oVar2 = p.f135520a;
            m2.n("MicroMsg.LiteAppProcessProfileInit", e16, "", new Object[0]);
            return null;
        }
    }
}
