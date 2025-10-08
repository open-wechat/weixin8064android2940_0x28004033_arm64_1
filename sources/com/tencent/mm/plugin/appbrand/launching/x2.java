package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KV14609ReportEvent;
import com.tencent.mm.autogen.events.WxaGetDownloadUrlReportEvent;
import com.tencent.mm.autogen.events.WxaGetTestDownloadUrlReportEvent;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemGetDownloadCGIStruct;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.backgroundfetch.AppBrandBackgroundFetchDataParcel;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.bi;
import dl.d30;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import wq4.xi3;

/* loaded from: classes8.dex */
public final class x2 implements j7, z6 {

    /* renamed from: y1 */
    public static com.tencent.mm.sdk.platformtools.r4 f80444y1;
    public final boolean A;
    public final boolean B;
    public final WxaAttributes$WxaVersionInfo C;
    public final int D;
    public final AppBrandLaunchFromNotifyReferrer E;
    public final String F;
    public final AppBrandRuntimeReloadReportBundle G;
    public final int H;
    public boolean I;

    /* renamed from: J */
    public final com.tencent.luggage.sdk.launching.p f80446J;
    public final int K;
    public final int L;
    public final boolean M;
    public final String N;
    public final long P;
    public final boolean Q;
    public final QualitySession R;
    public final AppStartupPerformanceReportBundle S;
    public volatile long T;
    public final List U;
    public final IListener V;
    public final List W;
    public final IListener X;
    public final IListener Y;
    public final LinkedList Z;

    /* renamed from: d */
    public final String f80447d;

    /* renamed from: e */
    public final long f80448e;

    /* renamed from: f */
    public final boolean f80449f;

    /* renamed from: g */
    public final boolean f80450g;

    /* renamed from: h */
    public volatile i3 f80451h;

    /* renamed from: i */
    public volatile boolean f80452i;

    /* renamed from: l1 */
    public volatile Boolean f80453l1;

    /* renamed from: m */
    public volatile boolean f80454m;

    /* renamed from: n */
    public volatile h65.c f80455n;

    /* renamed from: o */
    public volatile long f80456o;

    /* renamed from: p */
    public final String f80457p;

    /* renamed from: p0 */
    public volatile g9 f80458p0;

    /* renamed from: p1 */
    public volatile HashMap f80459p1;

    /* renamed from: q */
    public final String f80460q;

    /* renamed from: q1 */
    public volatile HashMap f80461q1;

    /* renamed from: r */
    public final String f80462r;

    /* renamed from: r1 */
    public volatile boolean f80463r1;

    /* renamed from: s */
    public final int f80464s;

    /* renamed from: s1 */
    public volatile boolean f80465s1;

    /* renamed from: t */
    public final int f80466t;

    /* renamed from: t1 */
    public volatile boolean f80467t1;

    /* renamed from: u */
    public final int f80468u;

    /* renamed from: u1 */
    public volatile boolean f80469u1;

    /* renamed from: v */
    public final String f80470v;

    /* renamed from: v1 */
    public volatile AppBrandBackgroundFetchDataParcel f80471v1;

    /* renamed from: w */
    public final String f80472w;

    /* renamed from: w1 */
    public final Queue f80473w1;

    /* renamed from: x */
    public final AppBrandLaunchReferrer f80474x;

    /* renamed from: x0 */
    public volatile boolean f80475x0;

    /* renamed from: y */
    public final String f80476y;

    /* renamed from: y0 */
    public volatile boolean f80477y0;

    /* renamed from: z */
    public final ICommLibReader f80478z;

    /* renamed from: x1 */
    public static final t0.b f80443x1 = new t0.b();

    /* renamed from: z1 */
    public static final h65.c f80445z1 = h65.j.d(null, null, null);

    /* JADX WARN: Illegal instructions before constructor call */
    public x2(String str, AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        ICommLibReader iCommLibReaderA = e7.a();
        this(str, appBrandInitConfigWC, appBrandStatObject, iCommLibReaderA == null ? com.tencent.mm.plugin.appbrand.appcache.p7.a() : iCommLibReaderA);
    }

    public static nt0.s7[] g(boolean z16, AppBrandSysConfigWC appBrandSysConfigWC) {
        AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle;
        byte[] bArr;
        String str = appBrandSysConfigWC.f258267e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.tencent.mm.plugin.appbrand.appstorage.r(str));
        if (!z16 || ((appRuntimeApiPermissionBundle = appBrandSysConfigWC.A.f28833d) != null && (bArr = appRuntimeApiPermissionBundle.f82296d) != null && bArr.length >= 1073 && bArr[1072] == 1)) {
            long jLongValue = new rj.v(rg0.j1.b().h()).longValue();
            if (com.tencent.mm.sdk.platformtools.r4.G().getBoolean("hadTransferToEncryptMMKV#" + jLongValue + '#' + str, false)) {
                com.tencent.mm.plugin.appbrand.appstorage.h hVar = com.tencent.mm.plugin.appbrand.appstorage.h.f71787a;
                String str2 = Long.valueOf(jLongValue).longValue() + '#' + str + "#is_dirty";
                com.tencent.mm.sdk.platformtools.r4 r4Var = com.tencent.mm.plugin.appbrand.appstorage.h.f71788b;
                boolean z17 = r4Var.getBoolean(str2, false);
                com.tencent.mm.plugin.appbrand.appstorage.g gVar = com.tencent.mm.plugin.appbrand.appstorage.g.f71784d;
                boolean z18 = r4Var.getBoolean((String) gVar.invoke(Long.valueOf(jLongValue), str), false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptMMKVStorageDirtyDataFixer", "[tryCleanDirty] isDirty[" + z17 + "]  hadBeenCleanedDirty[" + z18 + ']', null);
                if (z17 && !z18) {
                    ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).a(str);
                    r4Var.putBoolean((String) gVar.invoke(Long.valueOf(jLongValue), str), true);
                    hVar.a(jLongValue, str);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptMMKVStorageDirtyDataFixer", "[tryCleanDirty] finish clean", null);
                }
            }
            arrayList.add(new com.tencent.mm.plugin.appbrand.appstorage.b(str, t11.a.f360227a.a(str, rg0.j1.b().h())));
        }
        arrayList.add(new r2(str));
        return (nt0.s7[]) arrayList.toArray(new nt0.s7[arrayList.size()]);
    }

    public static x2 j(String str) {
        x2 x2Var;
        t0.b bVar = f80443x1;
        synchronized (bVar) {
            x2Var = (x2) bVar.getOrDefault(str, null);
        }
        return x2Var;
    }

    public static x2 k(String str, boolean z16) {
        x2 x2Var;
        t0.b bVar = f80443x1;
        synchronized (bVar) {
            x2Var = (x2) bVar.remove(str);
        }
        if (z16) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            if (x2Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "pollStagingProcess appId(%s) type(%d) instanceId(%s), stacktrace=%s", x2Var.f80462r, Integer.valueOf(x2Var.f80464s), str, stackTraceString);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "pollStagingProcess instanceId(%s) get NULL, stacktrace=%s", str, stackTraceString);
            }
        }
        return x2Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:402|(4:404|(1:409)(1:408)|410|(1:412))|413|(4:415|(4:418|(3:712|420|715)(1:714)|713|416)|711|421)|422|(1:486)(5:426|(1:432)(1:431)|433|(6:436|(1:438)(1:439)|(1:441)(6:707|442|(1:444)(3:(1:450)(1:449)|451|(1:453)(1:454))|455|462|(3:477|478|(12:480|(1:482)(1:483)|484|488|(1:490)(1:491)|492|704|493|494|(1:498)|499|(3:501|(6:505|(1:511)(1:510)|512|(1:514)|(1:520)(1:519)|(1:522))|523)(30:524|(1:526)|527|(5:529|(1:531)(1:532)|533|(1:535)(1:536)|537)|(2:539|(3:541|(1:543)(1:544)|545))|546|(2:549|(5:551|(1:553)(1:554)|555|(1:557)|558))|559|(1:561)(1:562)|563|(1:565)(1:566)|567|(1:569)(1:570)|571|(1:573)|574|(1:576)(1:577)|578|(1:580)|581|6a1|585|(3:587|6d5|(1:596)(1:597))(2:601|(1:603)(2:604|(2:606|(1:608)(1:609))(2:610|(1:612)(2:613|(1:615)))))|702|616|617|623|694|624|631))(1:485))(6:469|(1:471)(1:472)|473|(0)(1:476)|478|(0)(0)))|461|462|(3:477|478|(0)(0))(0))(0)|(0)(0))|487|488|(0)(0)|492|704|493|494|(2:496|498)|499|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x0772, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0773, code lost:
    
        if (r8 != false) goto L643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x0775, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r14, "fillConfig, get app pkg timeout, try fallback backup wxaattrs, username[%s] appId[%s] awaitTimeout[%d]", r13.f80460q, r13.f80462r, java.lang.Long.valueOf(r3));
        r0 = r13.C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x0788, code lost:
    
        if (r0 != null) goto L645;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x078a, code lost:
    
        r0 = r0.f73023d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x078d, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x078e, code lost:
    
        com.tencent.mm.plugin.appbrand.y5.b(9, r13.f80462r, r0, r13.f80464s, r13.D);
        r13.f80467t1 = true;
        r0 = r13.f80451h;
        r4 = new java.lang.Object[3];
        r4[0] = r13.f80460q;
        r4[1] = r13.f80462r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x07aa, code lost:
    
        if (r0 == null) goto L649;
     */
    /* JADX WARN: Code restructure failed: missing block: B:649:0x07ac, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x07ae, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x07af, code lost:
    
        r4[2] = java.lang.Boolean.valueOf(r1);
        com.tencent.mm.sdk.platformtools.m2.j(r14, "notifyFallbackBackupWxaAttrs username[%s] appId[%s] null==callback[%b]", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x07bb, code lost:
    
        if (r0 != null) goto L653;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x07bd, code lost:
    
        ((com.tencent.mm.plugin.appbrand.launching.j1) r0).b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x07c2, code lost:
    
        r0 = new com.tencent.mm.autogen.mmdata.rpt.WAAppTaskVersionFallBackActionStruct();
        r0.f58969d = r0.b("Appid", r13.f80462r, true);
        r0.f58970e = r0.b("Username", r13.f80460q, true);
        r0.f58971f = r13.f80468u;
        r0.f58972g = r13.C.f73023d;
        r0.f58973h = ((h21.g3) com.tencent.mm.plugin.appbrand.app.h9.Ma(r12)).v1(r13.f80462r, "versionInfo").F0().f73023d;
        r0.f58974i = 1;
        r0.f58975j = ((com.tencent.mm.plugin.appbrand.launching.a9) r7).f79620a;
        r0.f58976k = r0.b("NetType", com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a), true);
        r0.f58977l = 0;
        r0.f58978m = r0.b("InstanceId", r13.R.f83042d, true);
        r0.k();
        r1 = r13.R.f83042d;
        r2 = com.tencent.mm.plugin.appbrand.launching.z8.f80577a;
        kotlin.jvm.internal.o.g(r1, "instanceId");
        com.tencent.mm.plugin.appbrand.launching.z8.f80577a.put(r1, r0);
        com.tencent.mm.plugin.appbrand.launching.z8.b(r13.R.f83042d, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x0848, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x0849, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r14, "fillConfig, report fallback get exception %s", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x0853, code lost:
    
        throw r0;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:477:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0894  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final h65.c a() throws java.util.concurrent.ExecutionException, org.json.JSONException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instructions count: 2397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.x2.a():h65.c");
    }

    public final void b(String str, h3 h3Var) {
        if (!this.f80452i || this.f80451h == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "inqueue CallbackEvent(%s) for appId:%s, instanceId:%s", str, this.f80462r, this.f80447d);
            ((ConcurrentLinkedQueue) this.f80473w1).add(Pair.create(str, h3Var));
            return;
        }
        if (f()) {
            return;
        }
        boolean zA = h3Var.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "runCallbackEvent(%s) for appId:%s, instanceId:%s, return %b", str, this.f80462r, this.f80447d, Boolean.valueOf(zA));
    }

    public final void c(String str) {
        try {
            AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = this.f80471v1;
            if (appBrandBackgroundFetchDataParcel != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "dispatchDeferredBackgroundFetchDataResponse(%s), instanceId:%s, appId:%s, updateTime:%d", str, this.f80447d, this.f80462r, Long.valueOf(appBrandBackgroundFetchDataParcel.f72366m));
                com.tencent.mm.plugin.appbrand.ipc.j0.b(this.f80462r, appBrandBackgroundFetchDataParcel);
            }
        } finally {
            this.f80471v1 = null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.z6
    public final boolean d() {
        return !this.f80446J.h();
    }

    public void e(String str) {
        LinkedList linkedList;
        synchronized (this.Z) {
            linkedList = new LinkedList(this.Z);
            this.Z.clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "emitPendingPluginUpdateStatusChangeEventsToClientProcess, instanceId:%s, events.size:%d, reason:%s", this.f80447d, Integer.valueOf(linkedList.size()), str);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sa saVar = (sa) it.next();
            AppBrandPluginUpdateStatusChangeIPCMessage.f79484n.b(this.f80447d, saVar.f80304a, saVar.f80305b, saVar.f80306c, saVar.f80307d);
        }
    }

    public final boolean f() {
        Pair pair;
        boolean zA;
        do {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f80473w1;
            if (concurrentLinkedQueue.isEmpty() || (pair = (Pair) concurrentLinkedQueue.poll()) == null) {
                return false;
            }
            String str = (String) pair.first;
            zA = ((h3) pair.second).a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "runCallbackEvent(%s) for appId:%s, instanceId:%s, return %b", str, this.f80462r, this.f80447d, Boolean.valueOf(zA));
        } while (!zA);
        return true;
    }

    public final void h(h65.c cVar) throws JSONException {
        Object[] objArr = new Object[6];
        objArr[0] = this.f80462r;
        objArr[1] = Integer.valueOf(this.f80464s);
        objArr[2] = this.f80476y;
        objArr[3] = this.f80447d;
        objArr[4] = this.f80457p;
        objArr[5] = Boolean.valueOf(this.f80451h != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch] onPrepareDone %s %d in mm process, sessionId:%s, instanceId:%s, receiverProcess:%s, callback?:%b", objArr);
        i(cVar);
        he.d dVar = he.d.f260741a;
        he.c cVarB = dVar.b(this.f80447d, false);
        if (cVarB instanceof i91.c) {
            ((i91.c) cVarB).b(this.R);
        }
        dVar.a(this.f80447d);
    }

    public final void i(h65.c cVar) throws JSONException {
        this.f80455n = cVar;
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) cVar.a(0);
        AppBrandLaunchErrorAction appBrandLaunchErrorActionA = (AppBrandLaunchErrorAction) cVar.a(1);
        if (this.f80458p0 != null) {
            if (appBrandSysConfigWC != null) {
                this.f80458p0.D0(appBrandSysConfigWC);
                appBrandSysConfigWC.A.f28836g = this.f80475x0;
                appBrandSysConfigWC.A.f28837h = this.f80477y0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch][ILaunchWxaAppInfoNotify][permission] onResult, update permissionBundle[%s] username[%s] appId[%s] relyCommLibUpdate[%b] restartOnWxaAttrAsyncUpdatedByLaunch[%b]", appBrandSysConfigWC.A.f28833d, this.f80460q, this.f80462r, Boolean.valueOf(this.f80475x0), Boolean.valueOf(this.f80477y0));
            }
            appBrandLaunchErrorActionA = AppBrandLaunchErrorAction.CREATOR.a(this.f80462r, this.f80464s, this.f80458p0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch][ILaunchWxaAppInfoNotify][permission] onResult, updated errorAction[%s] username[%s] appId[%s]", appBrandLaunchErrorActionA, this.f80460q, this.f80462r);
            if (appBrandLaunchErrorActionA != null) {
                appBrandSysConfigWC = null;
            }
        }
        if (this.f80459p1 != null && appBrandSysConfigWC != null) {
            appBrandSysConfigWC.B = this.f80459p1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch][ILaunchWxaAppInfoNotify][notifPluginPermissionInfoUpdate]] onResult, update permissionBundle[%s] username[%s] appId[%s]", appBrandSysConfigWC.A.f28833d, this.f80460q, this.f80462r);
        }
        if (this.f80461q1 != null && appBrandSysConfigWC != null) {
            HashMap map = this.f80461q1;
            appBrandSysConfigWC.C = map;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch][ILaunchWxaAppInfoNotify][notifyAppidABTestPermissionInfoUpdate]] onResult, update permissionBundle[%s] username[%s] appId[%s]", map, this.f80460q, this.f80462r);
        }
        if (this.f80451h == null) {
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_appbrand_ahead_parse_app_config, com.tencent.mm.sdk.platformtools.z.f182623h <= 671097855) || appBrandSysConfigWC == null || TextUtils.isEmpty(this.f80457p)) {
                return;
            }
            String targetProcess = this.f80457p;
            AppBrandAppConfigParserHelper$AheadRequestArgs appBrandAppConfigParserHelper$AheadRequestArgs = new AppBrandAppConfigParserHelper$AheadRequestArgs(this.f80447d, this.f80462r, h21.r2.a(this.D), this.B, appBrandSysConfigWC.f258277r);
            kotlin.jvm.internal.o.g(targetProcess, "targetProcess");
            if (com.tencent.mm.sdk.platformtools.a3.r(targetProcess)) {
                com.tencent.mm.ipcinvoker.f.b(targetProcess, appBrandAppConfigParserHelper$AheadRequestArgs, i.f79791a);
                return;
            }
            return;
        }
        i3 i3Var = this.f80451h;
        AppStartupPerformanceReportBundle appStartupPerformanceReportBundle = (AppStartupPerformanceReportBundle) cVar.a(2);
        j1 j1Var = (j1) i3Var;
        com.tencent.mm.ipcinvoker.r rVar = j1Var.f79813d;
        if (rVar != null) {
            String str = j1Var.f79814e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "AppBrandRuntimeProfile| startPrepare onResult %s", str);
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_PREPARE_DONE;
            appBrandPrepareTask$PrepareResult.f79514f = appBrandSysConfigWC;
            appBrandPrepareTask$PrepareResult.f79513e = appBrandLaunchErrorActionA;
            appBrandPrepareTask$PrepareResult.f79515g = appStartupPerformanceReportBundle;
            rVar.a(appBrandPrepareTask$PrepareResult);
            if (appBrandSysConfigWC != null) {
                AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams = j1Var.f79815f;
                n7 n7Var = new n7(appBrandPrepareTask$PrepareParams.f79507d, str);
                if (appBrandPrepareTask$PrepareParams.f79508e || !com.tencent.mm.plugin.appbrand.appcache.g0.b(j1Var.f79816g)) {
                    n7Var.a(b71.j.NO_UPDATE, 0, null, appBrandSysConfigWC.f72921y1, appBrandSysConfigWC.f72922z1);
                } else {
                    new x4(appBrandPrepareTask$PrepareParams, n7Var).a();
                }
            } else {
                try {
                    com.tencent.mm.plugin.appbrand.config.p.n(h21.q3.e(str));
                } catch (Exception unused) {
                }
            }
        }
        k(this.f80447d, false);
        e("notifyResult");
        c("notifyResult");
    }

    public final void l(int i16) {
        if (!this.I && "wxb6d22f922f37b35a".equals(this.f80462r) && com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f80464s)) {
            this.I = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX, i16);
            String str = this.f80462r;
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = this.C;
            com.tencent.mm.plugin.appbrand.report.s0.i(str, wxaAttributes$WxaVersionInfo == null ? 0 : wxaAttributes$WxaVersionInfo.f73023d, this.f80464s, com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX, i16, 1);
        }
    }

    public final void m() throws JSONException {
        if (this.f80452i) {
            return;
        }
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f80462r, KSProcessWeAppLaunch.stepPrepareResourceGroup);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f80462r, KSProcessWeAppLaunch.stepPrepareResourceProcess);
        this.f80452i = true;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.T = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch] startPrepare in mm appId[%s] type[%d] scene[%d], instanceId[%s], sessionId[%s]", this.f80462r, Integer.valueOf(this.f80464s), Integer.valueOf(this.f80468u), this.f80447d, this.f80476y);
        t0.b bVar = f80443x1;
        synchronized (bVar) {
            bVar.put(this.f80447d, this);
        }
        g3 g3Var = new g3(this.f80447d, this.R);
        long millis = TimeUnit.SECONDS.toMillis(300L);
        g3Var.c(millis, millis);
        if (this.C != null) {
            new com.tencent.mm.sdk.platformtools.q3(String.format(Locale.US, "AppLaunchPrepareProcess[%s %d]", this.f80462r, Integer.valueOf(this.f80464s))).post(new z2(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "startPrepare() NULL wxaVersionInfo username[%s], appId[%s]", this.f80460q, this.f80462r);
        eb.a(R.string.ng, this);
        h(f80445z1);
    }

    public x2(String str, AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, ICommLibReader iCommLibReader) {
        String str2;
        ta1.e eVarA;
        String str3 = appBrandInitConfigWC.f28810x;
        String str4 = appBrandInitConfigWC.f72848d;
        int i16 = appBrandInitConfigWC.f72851g;
        int i17 = appBrandStatObject.f82711d;
        int i18 = appBrandStatObject.f82713f;
        String str5 = appBrandInitConfigWC.f72853i;
        String str6 = appBrandInitConfigWC.f28813y;
        AppBrandLaunchReferrer appBrandLaunchReferrer = appBrandInitConfigWC.D;
        String str7 = appBrandInitConfigWC.f28806v;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = appBrandInitConfigWC.N;
        int i19 = appBrandInitConfigWC.f28816z;
        boolean z16 = appBrandInitConfigWC.G;
        boolean z17 = appBrandInitConfigWC.D1.c() && appBrandInitConfigWC.D1.f72940h;
        QualitySession qualitySession = appBrandInitConfigWC.f72862a2;
        boolean z18 = z17;
        long j16 = appBrandInitConfigWC.I;
        boolean z19 = appBrandInitConfigWC.f72873l2;
        com.tencent.luggage.sdk.launching.p pVar = appBrandInitConfigWC.M1;
        AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer = appBrandInitConfigWC.f72867f2;
        String str8 = (1173 != appBrandStatObject.f82713f || (str2 = appBrandInitConfigWC.S) == null || (eVarA = ta1.e.f362807h.a(str2)) == null) ? null : eVarA.f362808d;
        int i26 = appBrandInitConfigWC.C1;
        int i27 = appBrandInitConfigWC.F1;
        AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle = appBrandInitConfigWC.Q1;
        boolean z26 = appBrandInitConfigWC.L1;
        String str9 = appBrandStatObject.f82714g;
        long j17 = appBrandInitConfigWC.f72874m2;
        boolean zC = k21.t.c(appBrandInitConfigWC);
        int i28 = appBrandInitConfigWC.H1;
        boolean z27 = appBrandInitConfigWC.f28802s1;
        this.f80456o = -1L;
        this.I = false;
        this.U = new CopyOnWriteArrayList();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.V = new IListener<KV14609ReportEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.launching.AppLaunchPrepareProcess$1
            {
                this.__eventId = -356225563;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                KV14609ReportEvent kV14609ReportEvent = (KV14609ReportEvent) iEvent;
                x2 x2Var = this.f79530d;
                boolean zEquals = x2Var.f80462r.equals(kV14609ReportEvent.f51798g.f212423a.f82935g);
                List list = x2Var.U;
                QualitySession qualitySession2 = x2Var.R;
                bi biVar = kV14609ReportEvent.f51798g;
                if (zEquals) {
                    int i29 = x2Var.C.f73023d;
                    kv_14609 kv_14609Var = biVar.f212423a;
                    if (i29 == kv_14609Var.f82939n) {
                        kv_14609Var.A = qualitySession2.f83042d;
                        kv_14609Var.B = qualitySession2.f83045g;
                        kv_14609Var.C = qualitySession2.f83046h;
                        kv_14609Var.f82933e = qualitySession2;
                        ((CopyOnWriteArrayList) list).add(kv_14609Var);
                        ((com.tencent.mm.plugin.appbrand.report.model.p0) biVar.f212424b).f82972b = true;
                        return true;
                    }
                }
                kv_14609 kv_14609Var2 = biVar.f212423a;
                if (kv_14609Var2.f82951z != 6) {
                    return false;
                }
                ((CopyOnWriteArrayList) list).add(kv_14609Var2);
                biVar.f212423a.f82933e = qualitySession2;
                ((com.tencent.mm.plugin.appbrand.report.model.p0) biVar.f212424b).f82972b = true;
                return true;
            }
        };
        this.W = new CopyOnWriteArrayList();
        this.X = new IListener<WxaGetDownloadUrlReportEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.launching.AppLaunchPrepareProcess$2
            {
                this.__eventId = 1901080293;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WxaGetDownloadUrlReportEvent wxaGetDownloadUrlReportEvent = (WxaGetDownloadUrlReportEvent) iEvent;
                x2 x2Var = this.f79531d;
                if (x2Var.f80462r.equals(((xi3) wxaGetDownloadUrlReportEvent.f52344g.f212553a.f71573o.f66620a.f66594a).f414342e)) {
                    int i29 = x2Var.C.f73023d;
                    d30 d30Var = wxaGetDownloadUrlReportEvent.f52344g;
                    com.tencent.mm.protobuf.f fVar = d30Var.f212553a.f71573o.f66620a.f66594a;
                    if (i29 == ((xi3) fVar).f414343f && (((xi3) fVar).f414345h == 0 || ((xi3) fVar).f414345h == 4)) {
                        WeAppQualitySystemGetDownloadCGIStruct weAppQualitySystemGetDownloadCGIStruct = new WeAppQualitySystemGetDownloadCGIStruct();
                        weAppQualitySystemGetDownloadCGIStruct.f59833g = fl.j0.release;
                        long j18 = d30Var.f212556d;
                        long j19 = d30Var.f212555c;
                        weAppQualitySystemGetDownloadCGIStruct.f59835i = j18 - j19;
                        weAppQualitySystemGetDownloadCGIStruct.f59837k = j19;
                        weAppQualitySystemGetDownloadCGIStruct.f59838l = j18;
                        weAppQualitySystemGetDownloadCGIStruct.f59839m = ha1.a.b(d30Var.f212554b) ? fl.k0.ok : fl.k0.common_fail;
                        weAppQualitySystemGetDownloadCGIStruct.f59840n = com.tencent.mm.plugin.appbrand.report.quality.s.c();
                        weAppQualitySystemGetDownloadCGIStruct.f59844r = weAppQualitySystemGetDownloadCGIStruct.b("NetworkTypeStr", com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a), true);
                        ((CopyOnWriteArrayList) x2Var.W).add(weAppQualitySystemGetDownloadCGIStruct);
                        return true;
                    }
                }
                return false;
            }
        };
        this.Y = new IListener<WxaGetTestDownloadUrlReportEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.launching.AppLaunchPrepareProcess$3
            {
                this.__eventId = 1694589719;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str10 = this.f79532d.f80462r;
                ((WxaGetTestDownloadUrlReportEvent) iEvent).f52345g.getClass();
                throw null;
            }
        };
        this.Z = new LinkedList();
        this.f80453l1 = null;
        this.f80461q1 = null;
        this.f80463r1 = false;
        this.f80465s1 = false;
        this.f80467t1 = false;
        this.f80469u1 = false;
        this.f80471v1 = null;
        this.f80473w1 = new ConcurrentLinkedQueue();
        this.f80457p = str;
        this.f80460q = str3;
        this.f80462r = str4;
        this.f80464s = i16;
        this.f80466t = i17;
        this.f80468u = i18;
        this.f80470v = str5;
        this.f80472w = str6;
        this.f80474x = appBrandLaunchReferrer;
        this.f80476y = str7;
        this.f80478z = iCommLibReader;
        String str10 = qualitySession.f83042d;
        this.f80447d = str10;
        this.f80448e = j16;
        this.f80449f = z19;
        this.f80446J = pVar;
        this.E = appBrandLaunchFromNotifyReferrer;
        this.F = str8;
        this.K = i26;
        this.L = i27;
        this.G = appBrandRuntimeReloadReportBundle;
        this.f80450g = zC;
        nh5.a.d("<init> NULL wxaVersionInfo " + str4, wxaAttributes$WxaVersionInfo);
        this.C = wxaAttributes$WxaVersionInfo;
        Object[] objArr = new Object[11];
        objArr[0] = str;
        objArr[1] = str3;
        objArr[2] = str4;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(wxaAttributes$WxaVersionInfo.f73023d);
        objArr[5] = Integer.valueOf(i18);
        objArr[6] = str7;
        objArr[7] = str10;
        objArr[8] = Boolean.valueOf(z19);
        boolean z28 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr[9] = str5 == null ? "" : str5;
        objArr[10] = str6 == null ? "" : str6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "<init> receiverProcessName[%s] username[%s] appId[%s] versionType[%d] appVersion[%d], scene[%d] sessionId[%s] instanceId[%s] mIsLaunchedByBackupWxaAttrs[%b] path[%s], entryModule[%s]", objArr);
        if (iCommLibReader == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "<init> NULL acceptedLibReader, instanceId[%s]", str10);
        }
        this.D = i19;
        this.A = z16;
        this.B = z18;
        this.R = qualitySession;
        this.S = new AppStartupPerformanceReportBundle(qualitySession.f83042d);
        this.M = z26;
        this.N = str9;
        this.P = j17;
        this.H = i28;
        this.Q = z27;
        com.tencent.mm.plugin.appbrand.report.t0.a(str4, i19);
    }
}
