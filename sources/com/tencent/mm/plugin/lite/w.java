package com.tencent.mm.plugin.lite;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.util.DisplayMetrics;
import com.eclipsesource.mmv8.Platform;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.comm.PlatformComm;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiteAppOnPreloadViewFinishEvent;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.plugin.lite.config.LiteAppConfigModel;
import com.tencent.mm.plugin.lite.launch.WxaLiteAppLaunchInfo;
import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppLiteUI;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppProxyUI;
import com.tencent.mm.plugin.lite.utils.LiteAppReporterDependencyImpl;
import com.tencent.mm.plugin.magicbrush.i4;
import com.tencent.mm.plugin.magicbrush.l6;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.RegionCodeDecoder$Region;
import com.tencent.mm.storage.e9;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.rosseta.ConstructProxy;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import dh.e1;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import org.chromium.net.impl.CronetLibraryLoader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qo4.k2;
import qo4.w1;
import rd5.t0;
import rd5.u0;
import tq4.lf;
import vn.w0;
import wq4.eg4;
import xb0.h4;
import yb0.m3;

/* loaded from: classes12.dex */
public class w extends LiteAppCenter implements LiteAppCenter.IWxaLiteAppCallback {

    /* renamed from: n */
    public static final List f135846n = Arrays.asList("wxalitecce81f5fba338df4dd5f74df8229c600", "wxalitea95723728764364c6f996b4bdab3af52");

    /* renamed from: o */
    public static final boolean[] f135847o = {false};

    /* renamed from: p */
    public static final Set f135848p = new HashSet();

    /* renamed from: q */
    public static final HashMap f135849q = new HashMap();

    /* renamed from: r */
    public static final ArrayList f135850r = new ArrayList();

    /* renamed from: s */
    public static final HashMap f135851s = new HashMap();

    /* renamed from: t */
    public static final HashMap f135852t = new HashMap();

    /* renamed from: u */
    public static final HashMap f135853u = new HashMap();

    /* renamed from: v */
    public static final HashMap f135854v = new HashMap();

    /* renamed from: w */
    public static final Object f135855w = new Object();

    /* renamed from: x */
    public static final Object f135856x = new Object();

    /* renamed from: d */
    public y10.i0 f135860d;

    /* renamed from: g */
    public LinkedList f135863g;

    /* renamed from: a */
    public final HashMap f135857a = new HashMap();

    /* renamed from: b */
    public final HashMap f135858b = new HashMap();

    /* renamed from: c */
    public final HashMap f135859c = new HashMap();

    /* renamed from: e */
    public int f135861e = 3;

    /* renamed from: f */
    public boolean f135862f = false;

    /* renamed from: h */
    public String f135864h = null;

    /* renamed from: i */
    public boolean f135865i = false;

    /* renamed from: j */
    public int f135866j = 0;

    /* renamed from: k */
    public final y10.g0 f135867k = new y10.g0() { // from class: com.tencent.mm.plugin.lite.w$$j
        @Override // y10.g0
        public final boolean a(LinkedList linkedList, Boolean bool) {
            w wVar = this.f135907a;
            wVar.getClass();
            Object obj = w.f135855w;
            synchronized (obj) {
                m2.j("MicroMsg.MMWxaLiteAppCenter", "albums result size:%d", Integer.valueOf(linkedList.size()));
                wVar.f135863g = linkedList;
                m2.j("MicroMsg.MMWxaLiteAppCenter", "after albums result size:%d", Integer.valueOf(linkedList.size()));
                wVar.f135862f = true;
                obj.notifyAll();
            }
            return true;
        }
    };

    /* renamed from: l */
    public final com.tencent.mm.network.s0 f135868l = new i0(this);

    /* renamed from: m */
    public final com.tencent.mm.network.b0 f135869m = new j0(this);

    public w() {
        if (a3.q()) {
            u0 u0Var = t0.f344539d;
            h0 h0Var = new h0(this);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(h0Var, 30000L, false);
        }
    }

    public static boolean a() {
        boolean[] zArr = f135847o;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!zArr[0]) {
                    try {
                        LiteAppCenter.initLib();
                        eo.d0.n(CronetLibraryLoader.libraryName());
                        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_liteapp_enable_new_websocket, true)) {
                            ea5.d.a(a3.f181960a, new m0());
                        }
                        eo.d0.n("liteapphelper");
                        eo.d0.n("mmv8");
                        eo.d0.n("flutter");
                        eo.d0.n("wechatlv");
                        zArr[0] = true;
                    } catch (UnsatisfiedLinkError e16) {
                        m2.e("MicroMsg.MMWxaLiteAppCenter", "initLib fail. %s", e16.toString());
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static yt4.g0 b(String str) throws NumberFormatException {
        int i16;
        String str2 = LiteAppConfigMgr.getInstance().getConfigModel(str).systemPermission.businessScene;
        if (str2 == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "businessScene is null!", null);
            return null;
        }
        try {
            i16 = Integer.parseInt(str2);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.MMWxaLiteAppCenter", e16, "parse businessScene error!", new Object[0]);
            i16 = 0;
        }
        for (yt4.g0 g0Var : yt4.g0.values()) {
            int i17 = g0Var.f439617e;
            if (i17 == i16) {
                m2.j("MicroMsg.MMWxaLiteAppCenter", "business matched! %d %s", Integer.valueOf(i17), g0Var.f439616d);
                return g0Var;
            }
        }
        return null;
    }

    public static String c(String str) {
        String str2 = LiteAppConfigMgr.getInstance().getConfigModel(str).systemPermission.businessName;
        m2.j("MicroMsg.MMWxaLiteAppCenter", "businessName: %s", str2);
        return str2;
    }

    public static WxaLiteAppLiteUI d(long j16) {
        Object objHb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Hb(j16, "context");
        if (!(objHb instanceof WeakReference)) {
            return null;
        }
        Object obj = ((WeakReference) objHb).get();
        if (obj instanceof WxaLiteAppLiteUI) {
            return (WxaLiteAppLiteUI) obj;
        }
        return null;
    }

    public static String e(GalleryItem$MediaItem galleryItem$MediaItem, boolean z16) throws JSONException, IOException {
        String strConcat;
        if (galleryItem$MediaItem == null) {
            return null;
        }
        String strN = galleryItem$MediaItem.n();
        if (strN == null || galleryItem$MediaItem.getType() != 2) {
            return strN;
        }
        int iLastIndexOf = strN.lastIndexOf(".");
        if (iLastIndexOf != -1) {
            strConcat = strN.substring(0, iLastIndexOf) + ResourcesUtils.JPG;
        } else {
            strConcat = strN.concat(ResourcesUtils.JPG);
        }
        String name = new File(strConcat).getName();
        StringBuilder sb6 = new StringBuilder();
        String str = p2.e("photoalbum", null, null) + "LiteAppPhotoAlbum";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        sb6.append(str);
        sb6.append("/");
        sb6.append(name);
        String string = sb6.toString();
        if (z16) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "realProcessThumbnail async", null);
            u0 u0Var = t0.f344539d;
            ((t0) u0Var).h(new x(galleryItem$MediaItem, string), "liteappphotoalbum" + name);
        } else {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "realProcessThumbnail sync", null);
            m(galleryItem$MediaItem, string);
        }
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0031, code lost:
    
        r3 = r5.getInteger("frame-rate");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static float h(java.lang.String r8) {
        /*
            java.lang.String r0 = "frame-rate"
            java.lang.String r1 = "MicroMsg.MMWxaLiteAppCenter"
            fo.c r2 = new fo.c
            r2.<init>()
            r3 = 0
            r2.k(r8)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            int r8 = r2.d()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            r4 = r3
        L12:
            if (r4 >= r8) goto L36
            android.media.MediaFormat r5 = r2.e(r4)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            java.lang.String r6 = "mime"
            java.lang.String r6 = r5.getString(r6)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            java.lang.String r7 = "video/"
            boolean r6 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r6 == 0) goto L33
            boolean r6 = r5.containsKey(r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r6 == 0) goto L33
            int r8 = r5.getInteger(r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            r3 = r8
            goto L36
        L33:
            int r4 = r4 + 1
            goto L12
        L36:
            r2.g()
            goto L45
        L3a:
            r8 = move-exception
            goto L57
        L3c:
            r8 = move-exception
            java.lang.String r0 = ""
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L3a
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r4)     // Catch: java.lang.Throwable -> L3a
            goto L36
        L45:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "getVideoFrameRate fps: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r8)
            float r8 = (float) r3
            r0 = 1065353216(0x3f800000, float:1.0)
            float r8 = r8 * r0
            return r8
        L57:
            r2.g()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.h(java.lang.String):float");
    }

    public static void i(String str, String str2, String str3, String str4) {
        LiteAppCenter.OpenLiteAppInfo openLiteAppInfo = new LiteAppCenter.OpenLiteAppInfo();
        if (str.isEmpty()) {
            str = str2;
        }
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        if (wxaLiteAppInfoX == null) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", "getLiteAppInfo return null", null);
            return;
        }
        openLiteAppInfo.appId = str;
        openLiteAppInfo.page = str3;
        openLiteAppInfo.query = str4;
        openLiteAppInfo.path = wxaLiteAppInfoX.path;
        openLiteAppInfo.signatureKey = wxaLiteAppInfoX.signatureKey;
        LiteAppCenter.onOpenLiteAppEvent(openLiteAppInfo, str2);
    }

    public static void initLib() {
        boolean[] zArr = f135847o;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            if (!zArr[0]) {
                try {
                    LiteAppCenter.initLib();
                    eo.d0.n(CronetLibraryLoader.libraryName());
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_liteapp_enable_new_websocket, true)) {
                        ea5.d.a(a3.f181960a, new l0());
                    }
                    eo.d0.n("liteapphelper");
                    eo.d0.n("mmv8");
                    eo.d0.n("flutter");
                    eo.d0.n("rosseta");
                    eo.d0.n("wechatlv");
                    ConstructProxy.proxyDefaultConstructor(LiteAppReporterDependencyImpl.class, "LiteAppReporterDependency");
                    zArr[0] = true;
                } catch (UnsatisfiedLinkError e16) {
                    m2.e("MicroMsg.MMWxaLiteAppCenter", "initLib fail. %s", e16.toString());
                }
            }
        }
    }

    public static Map.Entry j(WxaLiteAppLiteUI wxaLiteAppLiteUI, String str, long j16, String str2, String str3, q03.s sVar) {
        q03.p pVar;
        q03.i iVar = null;
        if (((p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da()) {
            q03.p pVar2 = wxaLiteAppLiteUI.B1;
            if (pVar2 != null) {
                pVar = pVar2;
            } else {
                pVar = new q03.p(new q03.r(wxaLiteAppLiteUI));
                wxaLiteAppLiteUI.B1 = pVar;
                pVar.e0(c(str));
                kotlin.jvm.internal.o.g(str, "<set-?>");
                pVar.f332071x = str;
                kotlin.jvm.internal.o.g(str2, "<set-?>");
                pVar.f332072y = str2;
                kotlin.jvm.internal.o.g(str3, "<set-?>");
                pVar.f332073z = str3;
                String strA = q03.p.I.a(pVar.G, pVar.f332071x, pVar.f332072y, str3, sVar.f332082g);
                pVar.F = strA;
                MultiTaskInfo multiTaskInfo = pVar.f13397a;
                if (multiTaskInfo != null) {
                    multiTaskInfo.field_id = strA;
                }
                pVar.B = j16;
                pVar.A = sVar.f332081f;
                String str4 = sVar.f332077b;
                if (str4 == null) {
                    str4 = "";
                }
                pVar.C = str4;
                String str5 = sVar.f332078c;
                if (str5 == null) {
                    str5 = "";
                }
                pVar.D = str5;
                String str6 = sVar.f332079d;
                pVar.E = str6 != null ? str6 : "";
            }
        } else {
            pVar = null;
        }
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa()) {
            q03.i iVar2 = wxaLiteAppLiteUI.C1;
            if (iVar2 != null) {
                iVar = iVar2;
            } else {
                q03.i iVar3 = new q03.i(new q03.e(wxaLiteAppLiteUI));
                wxaLiteAppLiteUI.C1 = iVar3;
                String bizName = c(str);
                kotlin.jvm.internal.o.g(bizName, "bizName");
                iVar3.B = bizName;
                int i16 = kotlin.jvm.internal.o.b(bizName, "ask") ? 55 : 54;
                Intent intent = iVar3.f332059v.getIntent();
                Bundle bundleExtra = intent.getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
                intent.putExtra("key_enter_from_float_ball", bundleExtra != null ? Boolean.valueOf(bundleExtra.getBoolean("key_enter_from_float_ball")) : null);
                Bundle bundleExtra2 = intent.getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
                intent.putExtra("key_enter_with_animation", bundleExtra2 != null ? Boolean.valueOf(bundleExtra2.getBoolean("key_enter_with_animation")) : null);
                Bundle bundleExtra3 = intent.getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
                intent.putExtra("key_enter_group_type", bundleExtra3 != null ? Integer.valueOf(bundleExtra3.getInt("key_enter_group_type")) : null);
                iVar3.x(i16, null);
                BallInfo ballInfo = iVar3.f87720d;
                kotlin.jvm.internal.o.f(ballInfo, "ballInfo");
                ballInfo.f87636f = 1;
                kotlin.jvm.internal.o.g(str, "<set-?>");
                iVar3.f332060w = str;
                kotlin.jvm.internal.o.g(str2, "<set-?>");
                iVar3.f332061x = str2;
                kotlin.jvm.internal.o.g(str3, "<set-?>");
                iVar3.f332062y = str3;
                iVar3.f87720d.f87637g = q03.i.C.a(iVar3.B, iVar3.f332060w, iVar3.f332061x, str3, sVar.f332082g);
                iVar3.A = j16;
                iVar3.f332063z = sVar.f332081f;
                iVar3.w2();
                iVar = iVar3;
            }
        }
        f135854v.put(Long.valueOf(j16), sVar);
        return new AbstractMap.SimpleEntry(pVar, iVar);
    }

    public static void k(String str, String str2, JSONObject jSONObject) {
        if (!f135847o[0]) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "publishGlobalEventToAll %s without initlib", str2);
        } else {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "publishGlobalEventToAll %s", str2);
            LiteAppCenter.publishGlobalEventToAll(str, str2, jSONObject == null ? "{}" : jSONObject.toString());
        }
    }

    public static void l(String str, JSONObject jSONObject) {
        k("", str, jSONObject);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:80|(2:126|81)|(3:83|(1:85)(1:86)|(2:88|(2:120|121)(7:109|124|110|114|122|115|129)))|89|90|127|91|(2:99|(1:103))(1:104)|(1:106)|120|121) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0152, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0157, code lost:
    
        r5 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWxaLiteAppCenter", "exception: %s", com.tencent.mm.sdk.platformtools.c4.c(r0));
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r25, java.lang.String r26) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.m(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void addTask(final String str, final long j16, final String str2, final String str3, String str4) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[addTask] appId: %s | appUuid: %d | page: %s | params: %s", str, Long.valueOf(j16), str2, str4);
        final WxaLiteAppLiteUI wxaLiteAppLiteUID = d(j16);
        if (wxaLiteAppLiteUID == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[addTask] context get null", null);
            return;
        }
        final q03.s sVar = new q03.s();
        sVar.a(str4);
        if ("star".equals(sVar.f332076a)) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.lite.w$$e
                @Override // java.lang.Runnable
                public final void run() {
                    WxaLiteAppLiteUI wxaLiteAppLiteUI = wxaLiteAppLiteUID;
                    q03.p pVar = (q03.p) ((AbstractMap.SimpleEntry) w.j(wxaLiteAppLiteUI, str, j16, str2, str3, sVar)).getKey();
                    if (pVar == null) {
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "[addTask] liteAppMultiTaskHelper is null", null);
                        return;
                    }
                    pVar.B(true);
                    wxaLiteAppLiteUI.R6(180);
                    wxaLiteAppLiteUI.f27622p0 = 1;
                }
            });
        } else {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.lite.w$$f
                @Override // java.lang.Runnable
                public final void run() {
                    WxaLiteAppLiteUI wxaLiteAppLiteUI = wxaLiteAppLiteUID;
                    q03.i iVar = (q03.i) ((AbstractMap.SimpleEntry) w.j(wxaLiteAppLiteUI, str, j16, str2, str3, sVar)).getValue();
                    if (iVar == null) {
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "[addTask] liteappFloatBallHelper is null", null);
                        return;
                    }
                    iVar.H1(true, 2);
                    wxaLiteAppLiteUI.R6(180);
                    wxaLiteAppLiteUI.f27622p0 = 2;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x016a  */
    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String callNativeRecorder(long r27, java.lang.String r29, java.lang.String r30, java.lang.String r31) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.callNativeRecorder(long, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String checkGlobalPkg(String str, String str2) throws JSONException, InterruptedException {
        if (str.isEmpty()) {
            return "";
        }
        String[] strArrSplit = str.split(",");
        String[] strArrSplit2 = str2.split(",");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        int i17 = 0;
        while (i17 < strArrSplit.length) {
            String str3 = strArrSplit[i17];
            String str4 = i17 < strArrSplit2.length ? strArrSplit2[i17] : "";
            WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str3, null);
            if (wxaLiteAppInfoX == null || !(str4.isEmpty() || LiteAppCenter.versionGreater(wxaLiteAppInfoX.version, str4))) {
                arrayList.add(str3);
            } else {
                arrayList2.add(str3);
            }
            i17++;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            z0.r().l((String) it.next(), false, 2, 0L, null, null);
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            z0.r().g(arrayList, new k0(this, countDownLatch));
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (InterruptedException e16) {
                m2.j("MicroMsg.MMWxaLiteAppCenter", "checkGlobalPkg " + e16.toString(), null);
            }
        }
        JSONObject jSONObject = new JSONObject();
        while (i16 < strArrSplit.length) {
            String str5 = strArrSplit[i16];
            String str6 = i16 < strArrSplit2.length ? strArrSplit2[i16] : "0";
            WxaLiteAppInfo wxaLiteAppInfoX2 = z0.r().x(str5, null);
            if (wxaLiteAppInfoX2 != null && !wxaLiteAppInfoX2.path.isEmpty() && LiteAppCenter.versionGreater(wxaLiteAppInfoX2.version, str6)) {
                try {
                    jSONObject.put(str5, wxaLiteAppInfoX2.path);
                } catch (JSONException e17) {
                    m2.j("MicroMsg.MMWxaLiteAppCenter", "checkGlobalPkg " + e17.toString(), null);
                }
            }
            i16++;
        }
        return jSONObject.toString();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String checkLiteAppAndGetPath(String str, boolean z16, boolean z17) throws InterruptedException {
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        WxaLiteAppStartReport wxaLiteAppStartReport = new WxaLiteAppStartReport();
        LiteAppReporter liteAppReporter = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(str);
        wxaLiteAppStartReport.I = liteAppReporter;
        f135852t.put(str, wxaLiteAppStartReport);
        if (wxaLiteAppInfoX != null && !z17) {
            if (z16) {
                z0.r().l(str, false, 1, 0L, liteAppReporter, null);
            }
            return wxaLiteAppInfoX.path;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String[] strArr = {""};
        z0.r().l(str, z17, 1, 0L, liteAppReporter, new p0(this, strArr, countDownLatch));
        try {
            countDownLatch.await(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e16) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "checkLiteAppAndGetPath " + e16.toString(), null);
        }
        return strArr[0];
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void clearScheduleWakeUp(String str) {
        new q3(Looper.getMainLooper()).post(new f0(this, str));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void dataReporting(String str, String str2, String str3) {
        if (str == null || str2 == null) {
            return;
        }
        if (str.equals("LiteAppReporter")) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", str2, null);
            return;
        }
        reportKv(23449, str + "," + str2.replaceAll(",", ";") + "," + str3);
    }

    public final String f(final String str, final String str2, long j16, boolean z16) {
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(str)) {
            return ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str2, j16, str);
        }
        if (!str.startsWith("http")) {
            return "";
        }
        this.f135864h = null;
        if (z16) {
            ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(str, new d30.y() { // from class: com.tencent.mm.plugin.lite.w$$a
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:46:0x011a  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x0131  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:70:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r6v10 */
                /* JADX WARN: Type inference failed for: r6v13 */
                /* JADX WARN: Type inference failed for: r6v16 */
                /* JADX WARN: Type inference failed for: r6v17 */
                /* JADX WARN: Type inference failed for: r6v18 */
                /* JADX WARN: Type inference failed for: r6v19 */
                /* JADX WARN: Type inference failed for: r6v20 */
                /* JADX WARN: Type inference failed for: r6v5, types: [com.tencent.mm.vfs.r6] */
                /* JADX WARN: Type inference failed for: r6v6 */
                /* JADX WARN: Type inference failed for: r6v9, types: [com.tencent.mm.vfs.y6] */
                @Override // d30.y
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void a(android.graphics.Bitmap r9, byte[] r10) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 321
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w$$a.a(android.graphics.Bitmap, byte[]):void");
                }
            });
        } else {
            com.tencent.mm.plugin.lite.jsapi.comms.d.a(str2, str, new com.tencent.mm.plugin.lite.jsapi.comms.b() { // from class: com.tencent.mm.plugin.lite.w$$b
                @Override // com.tencent.mm.plugin.lite.jsapi.comms.b
                public final void a(String str3, int i16, int i17) {
                    w wVar = this.f135873a;
                    String str4 = str;
                    wVar.f135864h = "";
                    if (str3 != null && str3.endsWith(".temp")) {
                        String strReplace = str3.replace(".temp", "");
                        w6.x(str3, strReplace);
                        m2.j("MicroMsg.MMWxaLiteAppCenter", "download videoPath:%s", strReplace);
                        str3 = strReplace;
                    }
                    if (i16 == 0) {
                        wVar.f135864h = str3;
                    } else if (i16 == 2) {
                        m2.e("MicroMsg.MMWxaLiteAppCenter", "video %s download fail", str4);
                    }
                    Object obj = w.f135856x;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            });
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f135856x) {
            for (long jCurrentTimeMillis2 = 0; this.f135864h == null && jCurrentTimeMillis2 < 3600000; jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis) {
                try {
                    f135856x.wait(3600000 - jCurrentTimeMillis2);
                } catch (InterruptedException e16) {
                    m2.n("MicroMsg.MMWxaLiteAppCenter", e16, "wait album info fail.", new Object[0]);
                }
            }
        }
        m2.j("MicroMsg.MMWxaLiteAppCenter", "download [%s] to [%s] cost:%d", str, this.f135864h, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return this.f135864h;
    }

    public final JSONObject g() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("https.proxyHost");
            if (x8.K0(property) && x8.K0(property2)) {
                jSONObject.put("hasSystemProxy", false);
            } else {
                jSONObject.put("hasSystemProxy", true);
            }
            jSONObject.put("signalStrength", PlatformComm.C2Java.getSignal(w4.y(a3.f181960a)));
            if (!w4.s(a3.f181960a)) {
                jSONObject.put("networkType", LiteAppCenter.FRAMEWORK_TYPE_NONE);
            } else if (w4.o(a3.f181960a)) {
                jSONObject.put("networkType", "2g");
            } else if (w4.p(a3.f181960a)) {
                jSONObject.put("networkType", "3g");
            } else if (w4.q(a3.f181960a)) {
                jSONObject.put("networkType", "4g");
            } else if (w4.r(a3.f181960a)) {
                jSONObject.put("networkType", "5g");
            } else if (w4.y(a3.f181960a)) {
                jSONObject.put("networkType", "wifi");
            } else {
                jSONObject.put("networkType", Platform.UNKNOWN);
            }
            jSONObject.put("isWeakNet", this.f135865i);
            jSONObject.put("rtt", this.f135866j);
            jSONObject.put("isConnected", w4.s(a3.f181960a));
            jSONObject.put("downlink", CdnLogic.getRecentAverageSpeed(2));
        } catch (JSONException e16) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", e16.toString(), null);
        }
        return jSONObject;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String[] getAppInfo(String str) {
        return new String[]{checkLiteAppAndGetPath(str, false, false), ""};
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public long getAppMemory() {
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
        if (processMemoryInfo != null && processMemoryInfo.length != 0) {
            return processMemoryInfo[0].getTotalPss() * 1024;
        }
        m2.e("MicroMsg.MMWxaLiteAppCenter", "getProcessMemoryInfo return null or emtpy array", null);
        return 0L;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getBatteryInfo() throws JSONException {
        BatteryManager batteryManager = (BatteryManager) a3.f181960a.getSystemService("batterymanager");
        if (batteryManager == null) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", "no batteryManager", null);
            return "{}";
        }
        int intProperty = batteryManager.getIntProperty(4);
        boolean zIsCharging = batteryManager.isCharging();
        boolean zC = e1.c(a3.f181960a);
        m2.j("MicroMsg.MMWxaLiteAppCenter", "BatteryInfo level = %d, isCharging = %b, isLowPowerModeEnabled = %b", Integer.valueOf(intProperty), Boolean.valueOf(zIsCharging), Boolean.valueOf(zC));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(oa.b.LEVEL, intProperty);
            jSONObject.put("isCharging", zIsCharging);
            jSONObject.put("isLowPowerModeEnabled", zC);
            return jSONObject.toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.MMWxaLiteAppCenter", e16, "getBatteryInfo fail.", new Object[0]);
            return "{}";
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getClientVersion() {
        return com.tencent.mm.sdk.platformtools.a0.a(a3.f181960a, lf.f366626g);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public float getCpu() throws IOException {
        vn.w wVar = new vn.w(Process.myPid());
        wVar.d();
        return wVar.f384948c != null ? r0.f384924a : 0;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getFilePathByLocalId(String str) {
        ((h4) ((m3) bv4.n0.c(m3.class))).getClass();
        String strI = w6.i(j5.d(str), false);
        return strI == null ? "" : strI;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public LiteAppCenter.HostInfo getHostInfo() {
        LiteAppCenter.HostInfo hostInfo = new LiteAppCenter.HostInfo();
        hostInfo.system = "Android";
        hostInfo.systemVersion = "Android " + Build.VERSION.RELEASE;
        hostInfo.appVersion = com.tencent.mm.sdk.platformtools.z.f182622g;
        hostInfo.appRevision = com.tencent.mm.sdk.platformtools.z.f182620e;
        hostInfo.appBranch = com.tencent.mm.sdk.platformtools.z.f182616a;
        hostInfo.appBuildJob = com.tencent.mm.sdk.platformtools.z.f182617b;
        hostInfo.appBuildTime = com.tencent.mm.sdk.platformtools.z.f182618c;
        hostInfo.appFlavor = "release";
        return hostInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x010f A[Catch: Exception -> 0x0119, TryCatch #2 {Exception -> 0x0119, blocks: (B:110:0x00f3, B:112:0x010f, B:113:0x0114), top: B:147:0x00f3 }] */
    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getImageInfo(java.lang.String r18, java.lang.String r19, long r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.getImageInfo(java.lang.String, java.lang.String, long):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public int getKeepAliveInfoCountLimit(int i16) {
        if (i16 == 1) {
            return LiteAppConfigMgr.getInstance().getEngineConfigModel().starTask.aliveCount;
        }
        if (i16 == 2) {
            return LiteAppConfigMgr.getInstance().getEngineConfigModel().minimizeTask.aliveCount;
        }
        return 1;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public int getKeepAliveTimeSecondsLimit(int i16, int i17) {
        return i17 == 1 ? LiteAppConfigMgr.getInstance().getEngineConfigModel().starTask.aliveTime : i17 == 2 ? LiteAppConfigMgr.getInstance().getEngineConfigModel().minimizeTask.aliveTime : i16;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public WxaLiteAppBaselibInfo getLiteAppBaselibInfo(String str) {
        initLib();
        return z0.r().v(str);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public WxaLiteAppInfo getLiteAppInfo(String str, String str2) {
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        if (wxaLiteAppInfoX == null || !LiteAppCenter.versionGreater(str2, wxaLiteAppInfoX.version)) {
            return wxaLiteAppInfoX;
        }
        m2.e("MicroMsg.MMWxaLiteAppCenter", "getLiteAppInfo fail, can't get minVersion%s for appId:%s", str2, str);
        return null;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getLiteAppModelConfig(String str) {
        LiteAppConfigModel configModel = LiteAppConfigMgr.getInstance().getConfigModel(str);
        m2.j("MicroMsg.MMWxaLiteAppCenter", "getLiteAppModelConfig:%s %s", str, configModel.toString());
        return configModel.toString();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getLiteAppRoot() {
        return com.tencent.mm.storage.z2.f184813c;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public LiteAppCenter.LiteAppViewportMetrics getLiteAppViewportMetrics(Context context) throws Resources.NotFoundException {
        if (com.tencent.mm.app.x.k() != null && com.tencent.mm.app.x.k().get() != null) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "getLiteAppViewportMetrics getTopActivity", null);
            context = (Context) com.tencent.mm.app.x.k().get();
        }
        LiteAppCenter.LiteAppViewportMetrics liteAppViewportMetrics = new LiteAppCenter.LiteAppViewportMetrics();
        Point pointI = oj.i(context);
        Point pointH = oj.h(context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        boolean zIsInMultiWindowMode = context instanceof Activity ? ((Activity) context).isInMultiWindowMode() : false;
        pg pgVarA = qg.a(context);
        int iC = nk.c(context);
        int iP = oj.p(context);
        int iA = nk.a(context);
        liteAppViewportMetrics.width = pointI.x;
        liteAppViewportMetrics.height = pointI.y;
        liteAppViewportMetrics.deviceWidth = pointH.x;
        liteAppViewportMetrics.deviceHeight = pointH.y;
        liteAppViewportMetrics.statusBarHeight = iP;
        liteAppViewportMetrics.actionBarHeight = iA;
        liteAppViewportMetrics.navigationBarHeight = iC;
        liteAppViewportMetrics.densityDpi = displayMetrics.densityDpi;
        liteAppViewportMetrics.density = displayMetrics.density;
        liteAppViewportMetrics.inMultiWindowMode = zIsInMultiWindowMode;
        liteAppViewportMetrics.multiWindowWidth = pgVarA.f196354a;
        liteAppViewportMetrics.multiWindowHeight = pgVarA.f196355b;
        return liteAppViewportMetrics;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public WxaLiteAppStartReport getLiteAppWidgetStartReporter(String str) {
        HashMap map = f135852t;
        WxaLiteAppStartReport wxaLiteAppStartReport = (WxaLiteAppStartReport) map.get(str);
        map.remove(str);
        if (wxaLiteAppStartReport == null) {
            wxaLiteAppStartReport = new WxaLiteAppStartReport();
            wxaLiteAppStartReport.I = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(str);
        }
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        wxaLiteAppStartReport.I.setVersion(LiteAppCenter.getLiteAppVersion(wxaLiteAppInfoX.path, wxaLiteAppInfoX.appId, wxaLiteAppInfoX.signatureKey));
        wxaLiteAppStartReport.I.logStart(StartAction.START, new r0(this));
        return wxaLiteAppStartReport;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public boolean getMulitExpt(String str, boolean z16) {
        return qy1.d.g().l(str, z16, true, true);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getNetworkInfo() {
        return g().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0081  */
    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getOfflineResource(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            com.tencent.mm.plugin.lite.logic.z0 r10 = com.tencent.mm.plugin.lite.logic.z0.r()
            java.util.HashMap r10 = r10.f135469p
            java.lang.Object r10 = r10.get(r9)
            java.util.HashSet r10 = (java.util.HashSet) r10
            java.lang.String r0 = ""
            if (r10 == 0) goto L92
            java.util.Iterator r10 = r10.iterator()
        L14:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r10.next()
            i40.t r1 = (i40.t) r1
            gt3.a r1 = (gt3.a) r1
            r1.getClass()
            java.lang.String r1 = "getOfflineResource"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.liteapp.offline.AdLiteAppOfflineResTask"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r3 = 1
            r4 = 0
            if (r9 == 0) goto L39
            int r5 = r9.length()
            if (r5 != 0) goto L37
            goto L39
        L37:
            r5 = r4
            goto L3a
        L39:
            r5 = r3
        L3a:
            r6 = 0
            java.lang.String r7 = "SnsAd.LiteAppOffRes"
            if (r5 != 0) goto L81
            if (r11 == 0) goto L49
            int r5 = r11.length()
            if (r5 != 0) goto L48
            goto L49
        L48:
            r3 = r4
        L49:
            if (r3 == 0) goto L4c
            goto L81
        L4c:
            java.lang.String r3 = "adId"
            java.lang.String r3 = mx3.t0.l(r3, r11)     // Catch: java.lang.Throwable -> L66
            if (r3 != 0) goto L55
            r3 = r0
        L55:
            boolean r5 = com.tencent.mm.vfs.w6.k(r3)     // Catch: java.lang.Throwable -> L66
            if (r5 == 0) goto L61
            java.lang.String r3 = com.tencent.mm.vfs.w6.i(r3, r4)     // Catch: java.lang.Throwable -> L66
            if (r3 != 0) goto L62
        L61:
            r3 = r0
        L62:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)     // Catch: java.lang.Throwable -> L66
            goto L8b
        L66:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "there is an exception "
            r4.<init>(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r7, r3, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            goto L8a
        L81:
            java.lang.String r3 = "the app id or url is empty!!"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r3, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
        L8a:
            r3 = r0
        L8b:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r1 != 0) goto L14
            r0 = r3
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.getOfflineResource(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getOpenOption(String str) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[getOpenOption] appId: %s", str);
        WxaLiteAppInfo wxaLiteAppInfoY = z0.r().y(str);
        if (wxaLiteAppInfoY == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "can't get liteapp iteminfo", null);
            return "{}";
        }
        JSONObject jSONObject = wxaLiteAppInfoY.openOption;
        return jSONObject != null ? jSONObject.toString() : "{}";
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public List getPermissionBlackList(String str) {
        HashMap map = this.f135857a;
        if (map.containsKey(str)) {
            return (List) map.get(str);
        }
        LinkedList linkedListAa = ((l6) ((i4) bv4.n0.c(i4.class))).aa(str, "liteapp");
        map.put(str, linkedListAa);
        return linkedListAa;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getRecentForward(String str) throws JSONException {
        String str2 = p2.e(str, "bundle", null) + "headImage";
        String str3 = str2 + "/defaultHeadForLiteApp.png";
        if (!w6.k(str3)) {
            r6 r6Var = new r6(str2);
            if (!r6Var.m()) {
                r6Var.H();
            }
            if (r6Var.m()) {
                try {
                    Bitmap bitmapC = com.tencent.mm.sdk.platformtools.j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
                    if (bitmapC != null) {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmapC, 100, Bitmap.CompressFormat.PNG, str3, true);
                    }
                } catch (IOException e16) {
                    m2.e("MicroMsg.MMWxaLiteAppCenter", "getRecentForward can't get defaultHeadImage", e16);
                }
            }
        }
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) bv4.n0.c(w1.class))).getClass();
        ArrayList arrayListYa = new com.tencent.mm.pluginsdk.forward.m().ya();
        if (arrayListYa.isEmpty()) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < arrayListYa.size(); i16++) {
            try {
                k2 k2Var = (k2) arrayListYa.get(i16);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MimeTypes.BASE_TYPE_TEXT, k2Var.f338533b);
                jSONObject.put("content", com.tencent.mm.sdk.platformtools.z2.a(k2Var.f338532a));
                jSONObject.put("icon", k2Var.f338534c);
                jSONObject.put("defaultHeadIcon", str3);
                jSONObject.put("iconType", "img");
                jSONArray.put(jSONObject);
            } catch (Exception e17) {
                m2.n("MicroMsg.MMWxaLiteAppCenter", e17, "getRecentForward fail.", new Object[0]);
                return "";
            }
        }
        String strE = ym5.k.e(jSONArray.toString());
        m2.j("MicroMsg.MMWxaLiteAppCenter", "result0 %s", strE);
        return strE;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getRecentForwardTitle(String str) {
        return a3.j(R.string.ifh);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getRegionInfo(String str, String str2) {
        u03.e eVar = (u03.e) ((i40.q) bv4.n0.c(i40.q.class));
        eVar.getClass();
        lf0.e eVar2 = new lf0.e();
        try {
            if (!x8.K0(str2)) {
                eVar2 = new lf0.e(str2);
            }
            lf0.e eVar3 = new lf0.e();
            if (str.equals("province")) {
                Iterator it = ((ArrayList) eVar.f368784e).iterator();
                while (it.hasNext()) {
                    eVar3.q(((RcptItem) it.next()).f70006d);
                }
            } else {
                boolean zEquals = str.equals("city");
                o01.f0 f0Var = eVar.f368783d;
                int i16 = 0;
                if (zEquals) {
                    Iterator it5 = ((ArrayList) f0Var.e(((RcptItem) ((ArrayList) eVar.f368784e).get(eVar2.getInt(0))).f70007e)).iterator();
                    while (it5.hasNext()) {
                        eVar3.q(((RcptItem) it5.next()).f70006d);
                    }
                } else if (str.equals("region")) {
                    Iterator it6 = ((ArrayList) f0Var.e(((RcptItem) ((ArrayList) f0Var.e(((RcptItem) ((ArrayList) eVar.f368784e).get(eVar2.getInt(0))).f70007e)).get(eVar2.getInt(1))).f70007e)).iterator();
                    while (it6.hasNext()) {
                        eVar3.q(((RcptItem) it6.next()).f70006d);
                    }
                } else if (str.equals("subDistrict")) {
                    Iterator it7 = ((ArrayList) f0Var.e(((RcptItem) ((ArrayList) f0Var.e(((RcptItem) ((ArrayList) f0Var.e(((RcptItem) ((ArrayList) eVar.f368784e).get(eVar2.getInt(0))).f70007e)).get(eVar2.getInt(1))).f70007e)).get(eVar2.getInt(2))).f70007e)).iterator();
                    while (it7.hasNext()) {
                        eVar3.q(((RcptItem) it7.next()).f70006d);
                    }
                    if (eVar3.length() == 0) {
                        eVar3.q("");
                    }
                } else if (str.equals("internationalCountry")) {
                    RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrG = e9.k().g();
                    int length = regionCodeDecoder$RegionArrG.length;
                    while (i16 < length) {
                        eVar3.q(regionCodeDecoder$RegionArrG[i16].getName());
                        i16++;
                    }
                } else if (str.equals("internationalProvince")) {
                    RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrN = e9.k().n(e9.k().g()[eVar2.getInt(0)].getCode());
                    int length2 = regionCodeDecoder$RegionArrN.length;
                    while (i16 < length2) {
                        eVar3.q(regionCodeDecoder$RegionArrN[i16].getName());
                        i16++;
                    }
                    if (eVar3.length() == 0) {
                        eVar3.q("");
                    }
                } else if (str.equals("internationalCity")) {
                    RegionCodeDecoder$Region regionCodeDecoder$Region = e9.k().g()[eVar2.getInt(0)];
                    RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrN2 = e9.k().n(regionCodeDecoder$Region.getCode());
                    if (regionCodeDecoder$RegionArrN2.length == 0) {
                        eVar3.q("");
                    } else {
                        RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrE = e9.k().e(regionCodeDecoder$Region.getCode(), regionCodeDecoder$RegionArrN2[eVar2.getInt(1)].getCode());
                        int length3 = regionCodeDecoder$RegionArrE.length;
                        while (i16 < length3) {
                            eVar3.q(regionCodeDecoder$RegionArrE[i16].getName());
                            i16++;
                        }
                    }
                    if (eVar3.length() == 0) {
                        eVar3.q("");
                    }
                }
            }
            return eVar3.toString();
        } catch (lf0.f e16) {
            m2.e("LiteAppAddressService", e16.toString(), null);
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getScheduleWakeUpInfo(String str) throws InterruptedException {
        String[] strArr = new String[1];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        new q3(Looper.getMainLooper()).post(new g0(this, strArr, str, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e16) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", "error: " + e16.toString(), null);
        }
        return strArr[0];
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public LiteAppCenter.SystemInfo getSystemInfo() throws ExecutionException, InterruptedException {
        LiteAppCenter.SystemInfo systemInfo = new LiteAppCenter.SystemInfo();
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Context context = (weakReferenceK == null || weakReferenceK.get() == null) ? a3.f181960a : (Context) weakReferenceK.get();
        if (!w4.s(context)) {
            systemInfo.networkType = LiteAppCenter.FRAMEWORK_TYPE_NONE;
        } else if (w4.o(context)) {
            systemInfo.networkType = "2g";
        } else if (w4.p(context)) {
            systemInfo.networkType = "3g";
        } else if (w4.q(context)) {
            systemInfo.networkType = "4g";
        } else if (w4.r(context)) {
            systemInfo.networkType = "5g";
        } else {
            if (w4.i(context) == 0) {
                systemInfo.networkType = "wifi";
            } else {
                systemInfo.networkType = Platform.UNKNOWN;
            }
        }
        float f16 = context.getResources().getDisplayMetrics().density;
        systemInfo.brand = Build.MANUFACTURER;
        systemInfo.model = w0.m();
        systemInfo.language = com.tencent.mm.sdk.platformtools.k2.f(context);
        systemInfo.platform = "Android";
        systemInfo.system = "Android" + Build.VERSION.RELEASE;
        systemInfo.fontScale = LiteAppCenter.fontScaleFollowSystem ? context.getResources().getConfiguration().fontScale : LiteAppCenter.fontScale;
        systemInfo.version = "0x" + Integer.toHexString(lf.f366626g).toUpperCase();
        systemInfo.pixelRatio = f16;
        try {
            ((t0) t0.f344539d).B(new o0(this, systemInfo, context, f16)).get();
        } catch (InterruptedException | ExecutionException e16) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", e16.toString(), null);
            systemInfo.navigationBarHeight = nk.c(a3.f181960a);
        }
        systemInfo.statusBarHeight = nk.j(context) / f16;
        systemInfo.titleBarHeight = nk.a(a3.f181960a) / f16;
        systemInfo.darkMode = oj.C();
        return systemInfo;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getTaskState(String str, long j16, String str2, String str3, String str4) throws JSONException {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[getTaskState] appId: %s | appUuid: %d | page: %s | key: %s", str, Long.valueOf(j16), str2, str4);
        if (d(j16) == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[getTaskState] context get null", null);
            return "{}";
        }
        String bizName = c(str);
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        q03.l lVar = q03.p.I;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        multiTaskInfo.field_type = kotlin.jvm.internal.o.b(bizName, "ask") ? 29 : 28;
        multiTaskInfo.field_id = lVar.a(bizName, str, str2, str3, str4);
        boolean zSa = ((p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).sa(multiTaskInfo);
        BallInfo ballInfo = new BallInfo(kotlin.jvm.internal.o.b(bizName, "ask") ? 55 : 54, q03.i.C.a(bizName, str, str2, str3, str4), null);
        ballInfo.f87636f = 1;
        boolean z16 = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().p0(ballInfo) != null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("star", zSa);
            jSONObject.put("minimize", z16);
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[getTaskState] exception: %s", e16.toString());
            return "{}";
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getTaskSwitch() throws JSONException {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[getTaskSwitch] ", null);
        boolean zDa = ((p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da();
        boolean zFa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("star", zDa);
            jSONObject.put("minimize", zFa);
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[getTaskSwitch] exception: %s", e16.toString());
            return "{}";
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getUin() {
        return rj.k.g(("" + rg0.l.d()).getBytes());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x002f  */
    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getUserAgent() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.getUserAgent():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0041, code lost:
    
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.STORAGE, r14) == false) goto L130;
     */
    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getUserAlbums(java.lang.String r13, java.lang.String r14) throws org.json.JSONException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.w.getUserAlbums(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getVideoInfo(String str, String str2, long j16) throws Throwable {
        String strF = f(str, str2, j16, false);
        String string = "{}";
        if (strF.isEmpty()) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "get filepath from src: %s fail", str);
            return "{}";
        }
        fo.d dVar = null;
        try {
            try {
                try {
                    fo.d dVar2 = new fo.d();
                    try {
                        dVar2.setDataSource(strF);
                        int iO = x8.O(dVar2.extractMetadata(24), 0);
                        String strExtractMetadata = dVar2.extractMetadata(12);
                        int iO2 = x8.O(dVar2.extractMetadata(9), 0);
                        long jL = w6.l(strF);
                        int iO3 = x8.O(dVar2.extractMetadata(18), 0);
                        int iO4 = x8.O(dVar2.extractMetadata(19), 0);
                        int iO5 = x8.O(dVar2.extractMetadata(20), 0);
                        float fK = x8.K(dVar2.extractMetadata(25), 0.0f);
                        if (fK == 0.0f) {
                            m2.j("MicroMsg.MMWxaLiteAppCenter", "fps is 0", null);
                            fK = h(strF);
                        }
                        m2.j("MicroMsg.MMWxaLiteAppCenter", "filepath: %s, rotation: %d, type: %s, duration: %d, size %d, width: %d, height: %d, bitrate: %d, fps: %f", strF, Integer.valueOf(iO), strExtractMetadata, Integer.valueOf(iO2), Long.valueOf(jL), Integer.valueOf(iO3), Integer.valueOf(iO4), Integer.valueOf(iO5), Float.valueOf(fK));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("orientation", iO != 90 ? iO != 180 ? iO != 270 ? "up" : "left" : "down" : "right");
                        jSONObject.put("type", strExtractMetadata.replace("video/", ""));
                        jSONObject.put("duration", iO2);
                        jSONObject.put("size", jL);
                        jSONObject.put("height", iO4);
                        jSONObject.put("width", iO3);
                        jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, (int) fK);
                        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, iO5);
                        string = jSONObject.toString();
                        dVar2.release();
                    } catch (Exception e16) {
                        e = e16;
                        dVar = dVar2;
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "getVideoInfo error: %s", e.toString());
                        if (dVar != null) {
                            dVar.release();
                        }
                        return string;
                    } catch (Throwable th6) {
                        th = th6;
                        dVar = dVar2;
                        if (dVar != null) {
                            try {
                                dVar.release();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (IOException unused2) {
        }
        return string;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getVolume() {
        AudioManager audioManager = (AudioManager) a3.f181960a.getSystemService("audio");
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f16 = streamVolume / streamMaxVolume;
        int ringerMode = audioManager.getRingerMode();
        String str = "normal";
        String str2 = ringerMode == 0 ? "silent" : ringerMode == 1 ? "vibrate" : "normal";
        int mode = audioManager.getMode();
        if (mode == 1) {
            str = "ringtone";
        } else if (mode == 2) {
            str = "call";
        } else if (mode == 3) {
            str = "communication";
        }
        m2.j("MicroMsg.MMWxaLiteAppCenter", "currentVolume = %d, maxVolume = %d, mode = %s, ringerMode = %s", Integer.valueOf(streamVolume), Integer.valueOf(streamMaxVolume), str, str2);
        return "{\"volume\": " + String.format("%.4f", Float.valueOf(f16)) + ", \"mode\": \"" + str + "\", \"ringerMode\": \"" + str2 + "\"}";
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getWebviewLocalIdByPath(String str, String str2) {
        return str2.isEmpty() ? "" : ((h4) ((m3) bv4.n0.c(m3.class))).aa(str2).f172704e;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void hideKeyboard() {
        new q3(Looper.getMainLooper()).post(new y(this));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public boolean isDarkMode() {
        return oj.C();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetCreateStore(String str, int i16, boolean z16, int i17) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hb(str, i16, z16, i17, new s0(this, str));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetCreateStoreWithPkgPath(String str, int i16, String str2) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).cb(str, i16, str2);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public int liteAppWidgetDispatchStore(String str, String str2, Map map) {
        return ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(str, str2, map);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetPublishEventToTopPage(int i16, int i17, String str, Map map) {
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        long j16 = i16;
        JSONObject jSONObject = new JSONObject(map);
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        initLib();
        LiteAppCenter.publishEventToTopPage(j16, i17, str, jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetPublishGlobalEvent(int i16, int i17, String str, Map map) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(i16, i17, str, new JSONObject(map));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetPublishGlobalEventToAll(String str, Map map) {
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        JSONObject jSONObject = new JSONObject(map);
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        l(str, jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetPublishGlobalEventToAllByAppId(String str, String str2, Map map) {
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        JSONObject jSONObject = new JSONObject(map);
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        k(str, str2, jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetPublishGlobalEventToTopPage(int i16, String str, Map map) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ad(i16, str, new JSONObject(map));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetReleaseStore(String str) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jd(str);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public boolean liteAppWidgetStoreIsAlive(String str) {
        return ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(str);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetSubscribeStore(String str, List list) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        initLib();
        LiteAppCenter.subscribeStore(str, (String[]) list.toArray(new String[0]));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void liteAppWidgetUnsubscribeStore(String str, List list) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        initLib();
        LiteAppCenter.unSubscribeStore(str, (String[]) list.toArray(new String[0]));
    }

    public final String n(String str, String str2, boolean z16) throws JSONException {
        if (x8.K0(str)) {
            str = "";
        }
        if (x8.K0(str2)) {
            str2 = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
            jSONObject.put("error", str2);
            jSONObject.put("isNoisy", z16);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onCheckBaseLibSumFail(String str, List list) {
        p.f135520a.f(null);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        z0.r().A(str, null);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onInitJsRuntime(String str, long j16, long j17, long j18, long j19) {
        HashMap map = this.f135858b;
        if (map.containsKey(Long.valueOf(j16))) {
            map.remove(Long.valueOf(j16));
        }
        map.put(Long.valueOf(j16), new i03.c(str, j16, j17, j18, j19));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onLiteAppWidgetPrepared() {
        o oVar = p.f135520a;
        oVar.b(4, new WxaLiteAppStartReport());
        oVar.d();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onPreReleaseLiteApp(String str, long j16, boolean z16) {
        if (z16) {
            i03.c cVar = (i03.c) this.f135858b.remove(Long.valueOf(j16));
            if (cVar == null || cVar.f265990a == null) {
                return;
            }
            m2.j("MicroMsg.LiteAppAudioBinding", "destroy wxAudio", null);
            cVar.f265990a.destroyWebAudioContext();
            cVar.f265990a = null;
            return;
        }
        l03.f fVar = (l03.f) this.f135859c.remove(Long.valueOf(j16));
        if (fVar != null) {
            fVar.a();
        }
        ArrayList arrayList = (ArrayList) ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).f63243i;
        if (arrayList.contains(str)) {
            arrayList.remove(str);
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ma(j16, 0L, "releaseLiteApp", null, null);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onPreloadLitePageViewFailed(String str, String str2) {
        m2.e("MicroMsg.MMWxaLiteAppCenter", "onPreloadLitePageViewFailed appId: " + str + ", page: " + str2, null);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Fd(str, str2);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onPreloadLitePageViewFinish(long j16, String str, long j17) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "onPreloadLitePageViewFinish appId: " + str, null);
        LiteAppOnPreloadViewFinishEvent liteAppOnPreloadViewFinishEvent = new LiteAppOnPreloadViewFinishEvent();
        liteAppOnPreloadViewFinishEvent.f51816g.getClass();
        liteAppOnPreloadViewFinishEvent.e();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onShowStatusChange(String str, String str2, long j16, long j17, boolean z16) {
        new q3(Looper.getMainLooper()).post(new b0(this, str, str2, z16, j16, j17));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onStoreSendResult(String str, int i16, String str2, Object obj) {
        new q3(Looper.getMainLooper()).post(new z(this, str, i16, str2, obj));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onStoreSetData(String str, Map map) {
        new q3(Looper.getMainLooper()).post(new a0(this, str, map));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void onUnsetUICallback(long j16, LiteAppCenter.LVUICallback lVUICallback) {
        HashMap map = f135851s;
        synchronized (map) {
            map.remove(Long.valueOf(j16));
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void openPage(String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        initLib();
        try {
            jSONObject = new JSONObject(str4);
        } catch (JSONException e16) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", "openPage fail. %s", e16.toString());
        }
        boolean z16 = jSONObject.has(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT) ? jSONObject.getBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT) : false;
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        if (wxaLiteAppInfoX == null) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", "openPage fail. appId:%s, path:%s query:%s, config:%s", str, str2, str3, str4);
            return;
        }
        WxaLiteAppLaunchInfo wxaLiteAppLaunchInfo = new WxaLiteAppLaunchInfo();
        String str5 = wxaLiteAppInfoX.appId;
        kotlin.jvm.internal.o.g(str5, "<set-?>");
        wxaLiteAppLaunchInfo.f135261d = str5;
        wxaLiteAppLaunchInfo.f135262e = wxaLiteAppInfoX.path;
        wxaLiteAppLaunchInfo.f135263f = wxaLiteAppInfoX.signatureKey;
        wxaLiteAppLaunchInfo.f135267m = System.currentTimeMillis();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        bundle.putString("query", str3);
        if (z16) {
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
        }
        wxaLiteAppLaunchInfo.f135264g = bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
        wxaLiteAppLaunchInfo.f135265h = bundle.getString("query");
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setClass(a3.f181960a, WxaLiteAppProxyUI.class);
        intent.putExtra("WxaLiteAppLaunchInfo", wxaLiteAppLaunchInfo);
        intent.putExtra("bundle", bundle);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/lite/MMWxaLiteAppCenter", "openPage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/lite/MMWxaLiteAppCenter", "openPage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void prepareTask(final String str, final long j16, final String str2, final String str3, String str4) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[prepareTask] appId: %s | appUuid: %d | page: %s | params: %s", str, Long.valueOf(j16), str2, str4);
        final WxaLiteAppLiteUI wxaLiteAppLiteUID = d(j16);
        if (wxaLiteAppLiteUID == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[prepareTask] context get null", null);
            return;
        }
        final q03.s sVar = new q03.s();
        sVar.a(str4);
        ((t0) t0.f344539d).C(new Callable() { // from class: com.tencent.mm.plugin.lite.w$$i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return w.j(wxaLiteAppLiteUID, str, j16, str2, str3, sVar);
            }
        });
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void reloadDebug(String str, String str2) {
        com.tencent.mm.plugin.lite.debug.b.a(str, str2);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void removeForwardUser(String str) {
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) bv4.n0.c(w1.class))).getClass();
        ArrayList arrayListYa = new com.tencent.mm.pluginsdk.forward.m().ya();
        if (arrayListYa.isEmpty()) {
            return;
        }
        for (int i16 = 0; i16 < arrayListYa.size(); i16++) {
            String str2 = ((k2) arrayListYa.get(i16)).f338532a;
            if (str.equals(com.tencent.mm.sdk.platformtools.z2.a(str2))) {
                ((com.tencent.mm.pluginsdk.forward.m) ((w1) bv4.n0.c(w1.class))).Ma(str2);
                return;
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void removeTask(final String str, long j16, final String str2, final String str3, String str4) {
        final WxaLiteAppLiteUI wxaLiteAppLiteUID = d(j16);
        if (wxaLiteAppLiteUID == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[removeTask] context get null", null);
            return;
        }
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[removeTask] appId: %s | appUuid: %d | page: %s | params: %s", str, Long.valueOf(j16), str2, str4);
        final q03.s sVar = new q03.s();
        sVar.a(str4);
        if ("star".equals(sVar.f332076a)) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.lite.w$$g
                @Override // java.lang.Runnable
                public final void run() {
                    WxaLiteAppLiteUI wxaLiteAppLiteUI = wxaLiteAppLiteUID;
                    q03.p pVar = wxaLiteAppLiteUI.B1;
                    if (pVar == null) {
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "[removeTask] liteAppMultiTaskHelper get null", null);
                        return;
                    }
                    String str5 = str;
                    kotlin.jvm.internal.o.g(str5, "<set-?>");
                    pVar.f332071x = str5;
                    String str6 = str2;
                    kotlin.jvm.internal.o.g(str6, "<set-?>");
                    pVar.f332072y = str6;
                    String str7 = str3;
                    kotlin.jvm.internal.o.g(str7, "<set-?>");
                    pVar.f332073z = str7;
                    String strA = q03.p.I.a(pVar.G, pVar.f332071x, pVar.f332072y, str7, sVar.f332082g);
                    pVar.F = strA;
                    MultiTaskInfo multiTaskInfo = pVar.f13397a;
                    if (multiTaskInfo != null) {
                        multiTaskInfo.field_id = strA;
                    }
                    pVar.B(false);
                    wxaLiteAppLiteUI.R6(0);
                }
            });
        } else {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.lite.w$$h
                @Override // java.lang.Runnable
                public final void run() {
                    WxaLiteAppLiteUI wxaLiteAppLiteUI = wxaLiteAppLiteUID;
                    q03.i iVar = wxaLiteAppLiteUI.C1;
                    if (iVar == null) {
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "[removeTask] liteAppFloatBallHelper get null", null);
                        return;
                    }
                    String str5 = str;
                    kotlin.jvm.internal.o.g(str5, "<set-?>");
                    iVar.f332060w = str5;
                    String str6 = str2;
                    kotlin.jvm.internal.o.g(str6, "<set-?>");
                    iVar.f332061x = str6;
                    String str7 = str3;
                    kotlin.jvm.internal.o.g(str7, "<set-?>");
                    iVar.f332062y = str7;
                    iVar.f87720d.f87637g = q03.i.C.a(iVar.B, iVar.f332060w, iVar.f332061x, str7, sVar.f332082g);
                    iVar.H1(false, 2);
                    wxaLiteAppLiteUI.R6(0);
                }
            });
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void reportIdKey(long j16, long j17, long j18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, j17, j18);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void reportKv(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i16, str);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void setOpenOption(String str, String str2) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[setOpenOption] appId: %s | params: %s", str, str2);
        WxaLiteAppInfo wxaLiteAppInfoY = z0.r().y(str);
        if (wxaLiteAppInfoY == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "can't get liteapp iteminfo", null);
            return;
        }
        JSONObject jSONObject = wxaLiteAppInfoY.openOption;
        if (jSONObject != null && str2.equals(jSONObject.toString())) {
            m2.j("MicroMsg.MMWxaLiteAppCenter", "openOption is same", null);
            return;
        }
        try {
            wxaLiteAppInfoY.openOption = new JSONObject(str2);
        } catch (JSONException e16) {
            m2.e("MicroMsg.MMWxaLiteAppCenter", "json parse error: ", e16.toString());
        }
        z0.r().T(wxaLiteAppInfoY);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void setScheduleWakeUp(String str, int i16, int i17, String str2, String str3, boolean z16, int i18) {
        new q3(Looper.getMainLooper()).post(new e0(this, str, i16, i17, str2, str3, z16, i18));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void updateTask(String str, long j16, String str2, String str3, String str4) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[updateTask] appId: %s | appUuid: %d | page: %s | params: %s", str, Long.valueOf(j16), str2, str4);
        final WxaLiteAppLiteUI wxaLiteAppLiteUID = d(j16);
        if (wxaLiteAppLiteUID == null) {
            m2.s("MicroMsg.MMWxaLiteAppCenter", "[updateTask] context get null", null);
            return;
        }
        m2.j("MicroMsg.MMWxaLiteAppCenter", "[updateTask] appId: %s | appUuid: %d | page: %s | params: %s", str, Long.valueOf(j16), str2, str4);
        final q03.s sVar = new q03.s();
        sVar.a(str4);
        if ("star".equals(sVar.f332076a)) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.lite.w$$c
                @Override // java.lang.Runnable
                public final void run() {
                    q03.p pVar = wxaLiteAppLiteUID.B1;
                    if (pVar == null) {
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "[updateTask] liteAppMultiTaskHelper get null", null);
                        return;
                    }
                    q03.s tasksParams = sVar;
                    kotlin.jvm.internal.o.g(tasksParams, "tasksParams");
                    String str5 = tasksParams.f332077b;
                    if (str5 != null) {
                        if (str5.length() > 0) {
                            pVar.C = str5;
                        }
                    }
                    String str6 = tasksParams.f332078c;
                    if (str6 != null) {
                        if (str6.length() > 0) {
                            pVar.D = str6;
                        }
                    }
                    String str7 = tasksParams.f332079d;
                    if (str7 != null) {
                        if (str7.length() > 0) {
                            pVar.E = str7;
                        }
                    }
                    String str8 = tasksParams.f332081f;
                    if (str8 != null) {
                        pVar.A = str8;
                    }
                    MultiTaskInfo multiTaskInfo = pVar.f13397a;
                    if (multiTaskInfo != null) {
                        pVar.j();
                        com.tencent.mm.plugin.multitask.l0 l0Var = (com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
                        String str9 = pVar.F;
                        String bizName = pVar.G;
                        kotlin.jvm.internal.o.g(bizName, "bizName");
                        int i16 = kotlin.jvm.internal.o.b(bizName, "ask") ? 29 : 28;
                        eg4 eg4VarE0 = multiTaskInfo.E0();
                        kotlin.jvm.internal.o.f(eg4VarE0, "getShowData(...)");
                        ((p1) l0Var).Fa(str9, i16, eg4VarE0, multiTaskInfo.field_data);
                    }
                }
            });
        } else {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.lite.w$$d
                @Override // java.lang.Runnable
                public final void run() {
                    q03.i iVar = wxaLiteAppLiteUID.C1;
                    if (iVar == null) {
                        m2.s("MicroMsg.MMWxaLiteAppCenter", "[updateTask] liteAppFloatBallHelper get null", null);
                        return;
                    }
                    String str5 = sVar.f332081f;
                    if (str5 != null) {
                        iVar.f332063z = str5;
                    }
                    iVar.w2();
                    ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().Q(iVar.f87720d);
                }
            });
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public String getMulitExpt(String str, String str2) {
        return qy1.d.g().j(str, str2, true, true);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IWxaLiteAppCallback
    public void checkLiteAppAndGetPath(String str, boolean z16, boolean z17, di5.l lVar) {
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(str, null);
        WxaLiteAppStartReport wxaLiteAppStartReport = new WxaLiteAppStartReport();
        LiteAppReporter liteAppReporter = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(str);
        wxaLiteAppStartReport.I = liteAppReporter;
        f135852t.put(str, wxaLiteAppStartReport);
        if (wxaLiteAppInfoX != null && !z17) {
            if (z16) {
                z0.r().l(str, false, 1, 0L, liteAppReporter, null);
            }
            lVar.invoke(wxaLiteAppInfoX.path);
            return;
        }
        z0.r().l(str, z17, 1, 0L, liteAppReporter, new q0(this, lVar));
    }
}
