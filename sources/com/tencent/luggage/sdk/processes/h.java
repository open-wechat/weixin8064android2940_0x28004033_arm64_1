package com.tencent.luggage.sdk.processes;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.autogen.mmdata.rpt.WAQuotaControlReportStruct;
import com.tencent.mm.ipcinvoker.s0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.c0;
import com.tencent.mm.plugin.appbrand.app.e0;
import com.tencent.mm.plugin.appbrand.jsapi.file.f2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import ph5.d0;
import ph5.n0;
import rd5.t0;
import rg0.j1;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: g */
    public static final e f29155g = new e(null);

    /* renamed from: a */
    public final Set f29156a;

    /* renamed from: b */
    public final AtomicBoolean f29157b;

    /* renamed from: c */
    public LuggageServiceType f29158c;

    /* renamed from: d */
    public LuggageServiceType f29159d;

    /* renamed from: e */
    public final s0 f29160e;

    /* renamed from: f */
    public b f29161f;

    public h() {
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        kotlin.jvm.internal.o.f(setNewSetFromMap, "newSetFromMap(...)");
        this.f29156a = setNewSetFromMap;
        this.f29157b = new AtomicBoolean(false);
        this.f29158c = LuggageServiceType.f29144g;
        LuggageServiceType.f29141d.getClass();
        this.f29159d = null;
        this.f29160e = new f(this);
    }

    public static /* synthetic */ s f(h hVar, String str, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findAppRecord");
        }
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        return hVar.e(str, i16);
    }

    public static /* synthetic */ void q(h hVar, LuggageClientProcessMessage luggageClientProcessMessage, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageToLuggageProcess");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        hVar.p(luggageClientProcessMessage, aVar);
    }

    public final void a() {
        b bVar = this.f29161f;
        if (bVar != null) {
            Collection<String> collectionG = g();
            m2.j("MicroMsg.AppBrandProcessDiedWatcher[mountTest]", "process " + ((c0) bVar).f70693a + " died, reset directory space[" + ((ArrayList) collectionG).size() + "]. ", null);
            for (String appId : collectionG) {
                r6 r6VarD = f2.d();
                if (r6VarD == null || !j1.a()) {
                    m2.j("MicroMsg.AppBrandProcessDiedWatcher[mountTest]", "[resetDirSpace] appId = " + appId + ", not ready.", null);
                } else {
                    r6 r6Var = new r6(f2.e() + appId);
                    r6 r6Var2 = new r6(r6VarD.t() + '/' + f2.f(rj.v.a(j1.b().h()), appId));
                    String strT = r6Var2.t();
                    kotlin.jvm.internal.o.f(strT, "getPath(...)");
                    kotlin.jvm.internal.o.g(appId, "appId");
                    WAQuotaControlReportStruct wAQuotaControlReportStruct = new WAQuotaControlReportStruct();
                    wAQuotaControlReportStruct.f59124d = wAQuotaControlReportStruct.b("appid", appId, true);
                    wAQuotaControlReportStruct.f59125e = 2;
                    wAQuotaControlReportStruct.f59126f = -1L;
                    wAQuotaControlReportStruct.f59127g = -1L;
                    wAQuotaControlReportStruct.f59128h = wAQuotaControlReportStruct.b(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strT, true);
                    wAQuotaControlReportStruct.f59129i = wAQuotaControlReportStruct.b("fileOp", "", true);
                    wAQuotaControlReportStruct.f59130j = -1L;
                    wAQuotaControlReportStruct.k();
                    m2.j("MicroMsg.AppBrandProcessDiedWatcher[mountTest]", "[resetDirSpace] appId = " + appId + ", appFlattenRoot = " + r6Var.t() + ", appUsrRoot = " + r6Var2.t(), null);
                    ((t0) t0.f344539d).p(new e0(appId, r6Var, r6Var2));
                }
            }
        }
        this.f29156a.clear();
    }

    public final void b(s record) {
        kotlin.jvm.internal.o.g(record, "record");
        boolean z16 = record.f29204e;
        String appId = record.f29200a;
        if (z16) {
            m2.j("Luggage.LuggageMiniProgramProcess", "detachApp: [%s][%d] is persistent, do not detach", appId, Integer.valueOf(record.f29201b));
            return;
        }
        if (!this.f29156a.remove(record)) {
            m2.s("Luggage.LuggageMiniProgramProcess", "detachApp: detach[%s] fail", record);
        }
        if (k()) {
            this.f29158c = LuggageServiceType.f29144g;
        }
        b bVar = this.f29161f;
        if (bVar != null) {
            kotlin.jvm.internal.o.g(appId, "appId");
            m2.j("MicroMsg.AppBrandProcessDiedWatcher[mountTest]", "process " + ((c0) bVar).f70693a + " app " + appId + " detached.", null);
        }
    }

    public final void c(String excludeInstanceId, String appId, boolean z16) {
        kotlin.jvm.internal.o.g(excludeInstanceId, "excludeInstanceId");
        kotlin.jvm.internal.o.g(appId, "appId");
        ArrayList arrayList = new ArrayList();
        Set set = this.f29156a;
        for (Object obj : set) {
            s sVar = (s) obj;
            if (kotlin.jvm.internal.o.b(sVar.f29200a, appId) && !kotlin.jvm.internal.o.b(sVar.f29207h, excludeInstanceId)) {
                arrayList.add(obj);
            }
        }
        Set setV0 = n0.V0(arrayList);
        if (z16) {
            Iterator it = setV0.iterator();
            while (it.hasNext()) {
                o((s) it.next());
            }
        }
        set.removeAll(setV0);
    }

    public final void d(String appId, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        ArrayList arrayList = new ArrayList();
        Set set = this.f29156a;
        for (Object obj : set) {
            if (kotlin.jvm.internal.o.b(((s) obj).f29200a, appId)) {
                arrayList.add(obj);
            }
        }
        Set setV0 = n0.V0(arrayList);
        if (z16) {
            Iterator it = setV0.iterator();
            while (it.hasNext()) {
                o((s) it.next());
            }
        }
        set.removeAll(setV0);
    }

    public final s e(String appId, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(appId, "appId");
        Iterator it = this.f29156a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            s sVar = (s) next;
            if (kotlin.jvm.internal.o.b(sVar.f29200a, appId) && (-1 == i16 || sVar.f29201b == i16)) {
                break;
            }
        }
        return (s) next;
    }

    public final Collection g() {
        Set set = this.f29156a;
        ArrayList arrayList = new ArrayList(d0.q(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((s) it.next()).f29200a);
        }
        return new ArrayList(arrayList);
    }

    public final Collection h() {
        return new ArrayList(this.f29156a);
    }

    public final String i() {
        return f29155g.a(((com.tencent.mm.plugin.appbrand.task.j) this).f83863h);
    }

    public final void j() {
        boolean z16;
        String strI = i();
        if (strI != null) {
            AtomicBoolean atomicBoolean = this.f29157b;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (ym5.l.c(com.tencent.mm.app.z.f51272c, strI)) {
                z16 = true;
                break;
            }
            try {
                Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) systemService).getRunningAppProcesses().iterator();
                while (it.hasNext()) {
                    String str = it.next().processName;
                    if (str != null && kotlin.jvm.internal.o.b(str, strI)) {
                        z16 = true;
                        break;
                    }
                }
            } catch (Exception e16) {
                m2.s("Luggage.LuggageMiniProgramProcess", "isProcessRunning: ", Log.getStackTraceString(e16));
            }
            z16 = false;
            atomicBoolean.set(z16);
        }
    }

    public final boolean k() {
        return this.f29156a.isEmpty();
    }

    public final boolean l() {
        return this.f29157b.get();
    }

    public abstract void m();

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.luggage.sdk.processes.s n(java.lang.String r18, boolean r19, int r20, java.lang.String r21, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r22) {
        /*
            r17 = this;
            r0 = r17
            r11 = r18
            r12 = r21
            java.lang.String r1 = "appId"
            kotlin.jvm.internal.o.g(r11, r1)
            java.lang.String r1 = "instanceId"
            kotlin.jvm.internal.o.g(r12, r1)
            java.lang.String r1 = "initConfig"
            r5 = r22
            kotlin.jvm.internal.o.g(r5, r1)
            r1 = 0
            r2 = 2
            r13 = 0
            com.tencent.luggage.sdk.processes.s r1 = f(r0, r11, r1, r2, r13)
            java.lang.String r14 = "Luggage.LuggageMiniProgramProcess"
            if (r1 == 0) goto L34
            boolean r2 = r1.f29204e
            r15 = r19
            if (r2 != r15) goto L36
            int r2 = r1.f29201b
            r3 = r20
            if (r2 != r3) goto L38
            java.lang.String r2 = "registerApp: use existed"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r2, r13)
            goto L62
        L34:
            r15 = r19
        L36:
            r3 = r20
        L38:
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "registerApp: createRecord stack:[%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r2, r1)
            com.tencent.mm.plugin.appbrand.task.n r16 = new com.tencent.mm.plugin.appbrand.task.n
            com.tencent.luggage.sdk.processes.t r4 = com.tencent.luggage.sdk.processes.t.f29208d
            r7 = 0
            r8 = 0
            r9 = 96
            r10 = 0
            r1 = r16
            r2 = r18
            r3 = r20
            r5 = r22
            r6 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1 = r16
        L62:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r19)
            int r3 = r1.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r11, r2, r3, r12}
            java.lang.String r3 = "registerApp: appId[%s]isPersistent[%s]record_hash[%s]instanceId[%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r3, r2)
            r1.f29207h = r12
            java.util.Set r2 = r0.f29156a
            boolean r2 = r2.add(r1)
            if (r2 != 0) goto L97
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "registerApp: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r3 = " already added"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r14, r2, r13)
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.luggage.sdk.processes.h.n(java.lang.String, boolean, int, java.lang.String, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig):com.tencent.luggage.sdk.processes.s");
    }

    public abstract void o(s sVar);

    public final void p(LuggageClientProcessMessage message, di5.a aVar) {
        kotlin.jvm.internal.o.g(message, "message");
        com.tencent.mm.ipcinvoker.d0.d(i(), message, b0.class, new g(aVar));
    }

    public final void r(LuggageClientProcessMessage message) {
        kotlin.jvm.internal.o.g(message, "message");
        com.tencent.mm.ipcinvoker.d0.f(i(), message, z.class);
    }

    public final void s() {
        com.tencent.mm.ipcinvoker.d0.f(i(), new IPCString(i()), a.class);
        com.tencent.mm.ipcinvoker.d0.a(i(), this.f29160e);
        this.f29157b.set(true);
    }

    public final void t(LuggageServiceType luggageServiceType) {
        if (!(luggageServiceType != LuggageServiceType.f29144g)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f29159d != null) {
            throw new IllegalStateException("const field");
        }
        this.f29159d = luggageServiceType;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LuggageMiniProgramProcess(appList=");
        sb6.append(this.f29156a);
        sb6.append(", isProcessAlive=");
        sb6.append(this.f29157b);
        sb6.append(", processName='");
        sb6.append(i());
        sb6.append("', usedAs=");
        sb6.append(this.f29158c);
        sb6.append(", isNoAppAttached=");
        sb6.append(k());
        sb6.append(", allAppId=");
        sb6.append(g());
        sb6.append(", supportType=");
        sb6.append(this.f29159d);
        sb6.append(", uiClass=");
        com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) this;
        sb6.append(jVar.f83863h);
        sb6.append(", pluginUIClass=");
        sb6.append(jVar.f83864i);
        sb6.append(')');
        return sb6.toString();
    }

    public final boolean u(LuggageServiceType type) {
        kotlin.jvm.internal.o.g(type, "type");
        LuggageServiceType luggageServiceType = this.f29159d;
        LuggageServiceType.f29141d.getClass();
        return luggageServiceType == null || this.f29159d == type;
    }
}
