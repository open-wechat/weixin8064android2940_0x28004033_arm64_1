package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.database.Cursor;
import android.os.PersistableBundle;
import android.util.ArraySet;
import android.util.Pair;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.launching.cgi.CgiLaunchWxaApp$UpdateLaunchWxaAppInfoBroadcastEvent;
import com.tencent.mm.plugin.appbrand.launching.g9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import wq4.hy;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a */
    public static final k0 f73475a;

    /* renamed from: b */
    public static final a f73476b;

    /* renamed from: c */
    public static volatile boolean f73477c;

    /* renamed from: d */
    public static final Map f73478d;

    /* renamed from: e */
    public static final Map f73479e;

    /* renamed from: f */
    public static final Set f73480f;

    /* renamed from: g */
    public static final Map f73481g;

    /* renamed from: h */
    public static final oh5.g f73482h;

    /* renamed from: i */
    public static final Object f73483i;

    /* renamed from: j */
    public static final Set f73484j;

    /* renamed from: k */
    public static final Map f73485k;

    /* renamed from: l */
    public static final Set f73486l;

    static {
        k0 k0Var = new k0();
        f73475a = k0Var;
        f73476b = new a(k0Var);
        f73478d = new ConcurrentHashMap();
        f73479e = new ConcurrentHashMap();
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        kotlin.jvm.internal.o.f(setNewSetFromMap, "newSetFromMap(...)");
        f73480f = setNewSetFromMap;
        f73481g = new ConcurrentHashMap();
        f73482h = oh5.h.b(oh5.i.f319905f, c0.f73449d);
        f73483i = new Object();
        f73484j = new HashSet();
        f73485k = new HashMap();
        f73486l = new HashSet();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<OnMonitorBluetoothDeviceAuthorizeStateEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.AppBrandMonitoredBluetoothDeviceServiceCore$1
            {
                this.__eventId = -1115899257;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnMonitorBluetoothDeviceAuthorizeStateEvent event = (OnMonitorBluetoothDeviceAuthorizeStateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                m2.j("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "callback, event: " + event, null);
                if (!event.f73435h) {
                    k0 k0Var2 = k0.f73475a;
                    String str = event.f73434g;
                    k0Var2.c(str, 0);
                    k0Var2.c(str, 1);
                    k0Var2.c(str, 2);
                }
                return false;
            }
        }.alive();
        new IListener<CgiLaunchWxaApp$UpdateLaunchWxaAppInfoBroadcastEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.AppBrandMonitoredBluetoothDeviceServiceCore$2
            {
                this.__eventId = -1720382084;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                com.tencent.mm.protobuf.g gVar;
                CgiLaunchWxaApp$UpdateLaunchWxaAppInfoBroadcastEvent event = (CgiLaunchWxaApp$UpdateLaunchWxaAppInfoBroadcastEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                g9 g9Var = event.f79669g;
                if (g9Var != null && (str = g9Var.field_appId) != null) {
                    hy hyVar = g9Var.field_jsapiInfo;
                    byte[] bArr = (hyVar == null || (gVar = hyVar.f401144d) == null) ? null : gVar.f181696a;
                    if (bArr != null) {
                        if (1089 < bArr.length) {
                            int i16 = -x8.O(yy0.o1.f440463m, 0);
                            if (i16 == -2) {
                                m2.j("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "callback#UpdateLaunchWxaAppInfoBroadcastEvent, hardcode perm off, block", null);
                                k0.f73475a.b(str);
                            } else if (i16 != -1) {
                                byte b16 = bArr[1089];
                                if (b16 == 1) {
                                    m2.j("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "callback#UpdateLaunchWxaAppInfoBroadcastEvent, unblock", null);
                                    k0.f73475a.l(str);
                                } else if (b16 == 6) {
                                    m2.j("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "callback#UpdateLaunchWxaAppInfoBroadcastEvent, block", null);
                                    k0.f73475a.b(str);
                                }
                            } else {
                                m2.j("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "callback#UpdateLaunchWxaAppInfoBroadcastEvent, hardcode perm on, unblock", null);
                                k0.f73475a.l(str);
                            }
                        }
                    }
                }
                return false;
            }
        }.alive();
    }

    public static final void a(k0 k0Var, String str) {
        k0Var.getClass();
        Map map = (Map) ((ConcurrentHashMap) f73481g).get(str);
        if (map == null) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "resumeConnect, deviceId2HasConnectedMap is null");
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "resumeConnect, deviceId: " + str2 + ", hasConnected: " + zBooleanValue);
            b1 b1Var = (b1) ((ConcurrentHashMap) f73479e).get(str2);
            if (b1Var != null) {
                b1Var.b(zBooleanValue);
            }
        }
    }

    public final boolean b(String appId) {
        List list;
        kotlin.jvm.internal.o.g(appId, "appId");
        i1 i1VarG = g();
        if (i1VarG != null) {
            synchronized (i1VarG) {
                p21.a aVar = p21.a.f323746a;
                aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "blockAppInfo, appId: ".concat(appId));
                List listX0 = i1VarG.x0(appId);
                list = null;
                if (listX0 != null) {
                    if (!i1VarG.execSQL(i1VarG.getTableName(), "UPDATE " + i1VarG.getTableName() + " SET isBlocked = 1 WHERE appId = '" + appId + '\'')) {
                        aVar.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "blockAppInfo, execSQL fail");
                        listX0 = null;
                    }
                    list = listX0;
                }
            }
            if (list != null) {
                k0 k0Var = f73475a;
                MonitoredBluetoothDeviceInfo[] monitoredBluetoothDeviceInfoArr = (MonitoredBluetoothDeviceInfo[]) list.toArray(new MonitoredBluetoothDeviceInfo[0]);
                k0Var.h(3, (MonitoredBluetoothDeviceInfo[]) Arrays.copyOf(monitoredBluetoothDeviceInfoArr, monitoredBluetoothDeviceInfoArr.length));
                return true;
            }
        }
        p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "blockAppInfo, fail");
        return false;
    }

    public final boolean c(String appId, int i16) {
        List list;
        kotlin.jvm.internal.o.g(appId, "appId");
        i1 i1VarG = g();
        if (i1VarG != null) {
            synchronized (i1VarG) {
                p21.a aVar = p21.a.f323746a;
                aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "deleteAppInfo, appId: " + appId + ", versionType: " + i16);
                List listG0 = i1VarG.G0(appId, i16);
                list = null;
                if (listG0 != null) {
                    MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
                    monitoredBluetoothDeviceInfo.field_appId = appId;
                    monitoredBluetoothDeviceInfo.field_versionType = i16;
                    if (!i1VarG.delete(monitoredBluetoothDeviceInfo, (String[]) Arrays.copyOf(i1.f73470e, 2))) {
                        aVar.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "deleteAppInfo, delete fail");
                        listG0 = null;
                    }
                    list = listG0;
                }
            }
            if (list != null) {
                k0 k0Var = f73475a;
                MonitoredBluetoothDeviceInfo[] monitoredBluetoothDeviceInfoArr = (MonitoredBluetoothDeviceInfo[]) list.toArray(new MonitoredBluetoothDeviceInfo[0]);
                k0Var.h(2, (MonitoredBluetoothDeviceInfo[]) Arrays.copyOf(monitoredBluetoothDeviceInfoArr, monitoredBluetoothDeviceInfoArr.length));
                return true;
            }
        }
        p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "deleteAppInfo, fail");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0055 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "wechatToken"
            kotlin.jvm.internal.o.g(r7, r0)
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.i1 r0 = r5.g()
            if (r0 == 0) goto L67
            java.lang.String r1 = "deleteInfo, appId: "
            monitor-enter(r0)
            p21.a r2 = p21.a.f323746a     // Catch: java.lang.Throwable -> L64
            java.lang.String r3 = "MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L64
            r4.append(r6)     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = ", wechatToken: "
            r4.append(r1)     // Catch: java.lang.Throwable -> L64
            r4.append(r7)     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L64
            r2.a(r3, r1)     // Catch: java.lang.Throwable -> L64
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo r1 = new com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo     // Catch: java.lang.Throwable -> L64
            r1.<init>()     // Catch: java.lang.Throwable -> L64
            r1.field_appId = r6     // Catch: java.lang.Throwable -> L64
            r1.field_wechatToken = r7     // Catch: java.lang.Throwable -> L64
            java.lang.String[] r6 = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.i1.f73469d     // Catch: java.lang.Throwable -> L64
            r7 = 2
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r6, r7)     // Catch: java.lang.Throwable -> L64
            java.lang.String[] r2 = (java.lang.String[]) r2     // Catch: java.lang.Throwable -> L64
            boolean r2 = r0.get(r1, r2)     // Catch: java.lang.Throwable -> L64
            if (r2 == 0) goto L55
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)     // Catch: java.lang.Throwable -> L64
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch: java.lang.Throwable -> L64
            boolean r6 = r0.delete(r1, r6)     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L55
            monitor-exit(r0)
            goto L57
        L55:
            monitor-exit(r0)
            r1 = 0
        L57:
            if (r1 == 0) goto L67
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0 r6 = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0.f73475a
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo[] r0 = new com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo[]{r1}
            r6.h(r7, r0)
            r6 = 1
            goto L71
        L64:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L67:
            p21.a r6 = p21.a.f323746a
            java.lang.String r7 = "MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore"
            java.lang.String r0 = "deleteInfo, fail"
            r6.b(r7, r0)
            r6 = 0
        L71:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0.d(java.lang.String, java.lang.String):boolean");
    }

    public final void e(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        if (f73477c) {
            s65.a1.f(new a0(monitoredBluetoothDeviceInfo));
        } else {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "doMonitor, isMonitor is false");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List f() {
        ph5.p0 p0Var;
        boolean z16;
        i1 i1VarG = g();
        if (i1VarG != null) {
            synchronized (i1VarG) {
                Cursor all = i1VarG.getAll();
                if (all == null) {
                    p21.a.f323746a.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllInfo, allCursor is null");
                    p0Var = ph5.p0.f327427d;
                } else if (all.moveToFirst()) {
                    ArrayList arrayList = new ArrayList();
                    do {
                        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
                        monitoredBluetoothDeviceInfo.convertFrom(all);
                        arrayList.add(monitoredBluetoothDeviceInfo);
                    } while (all.moveToNext());
                    all.close();
                    p0Var = arrayList;
                } else {
                    p21.a.f323746a.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllInfo, allCursor moveToFirst fail");
                    p0Var = ph5.p0.f327427d;
                }
            }
        } else {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getAllInfo, infoStorage is null");
            p0Var = ph5.p0.f327427d;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : p0Var) {
            MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo2 = (MonitoredBluetoothDeviceInfo) obj;
            if (monitoredBluetoothDeviceInfo2.isValid()) {
                z16 = true;
            } else {
                p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getAllInfo, deviceInfo: " + monitoredBluetoothDeviceInfo2 + " is invalid");
                z16 = false;
            }
            if (z16) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final i1 g() {
        String[] strArr = i1.f73469d;
        return (i1) h9.Ma(i1.class);
    }

    public final void h(int i16, MonitoredBluetoothDeviceInfo... monitoredBluetoothDeviceInfoArr) {
        Object next;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, op: " + i16);
        int i17 = 0;
        if (monitoredBluetoothDeviceInfoArr.length == 0) {
            aVar.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, deviceInfoList is empty");
            return;
        }
        Map map = f73478d;
        a1 a1Var = a1.f73444a;
        if (i16 != 1) {
            if (i16 == 2) {
                int length = monitoredBluetoothDeviceInfoArr.length;
                while (i17 < length) {
                    MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = monitoredBluetoothDeviceInfoArr[i17];
                    if (monitoredBluetoothDeviceInfo.isValid()) {
                        v0.a(monitoredBluetoothDeviceInfo, m1.f73493f, a1Var);
                        m(monitoredBluetoothDeviceInfo);
                    } else {
                        p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, deviceInfo is invalid");
                    }
                    i17++;
                }
                return;
            }
            if (i16 != 3) {
                return;
            }
            int length2 = monitoredBluetoothDeviceInfoArr.length;
            while (i17 < length2) {
                MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo2 = monitoredBluetoothDeviceInfoArr[i17];
                if (!monitoredBluetoothDeviceInfo2.isValid()) {
                    p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, deviceInfo is invalid");
                } else if (monitoredBluetoothDeviceInfo2.field_isBlocked) {
                    p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, block");
                    m(monitoredBluetoothDeviceInfo2);
                } else {
                    p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, unblock");
                    String str = monitoredBluetoothDeviceInfo2.field_bluetoothDeviceId;
                    kotlin.jvm.internal.o.d(str);
                    if (!((ConcurrentHashMap) map).containsKey(str)) {
                        e(monitoredBluetoothDeviceInfo2);
                    }
                }
                i17++;
            }
            return;
        }
        int length3 = monitoredBluetoothDeviceInfoArr.length;
        while (i17 < length3) {
            MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo3 = monitoredBluetoothDeviceInfoArr[i17];
            if (monitoredBluetoothDeviceInfo3.isValid()) {
                v0.a(monitoredBluetoothDeviceInfo3, m1.f73492e, a1Var);
                String str2 = monitoredBluetoothDeviceInfo3.field_bluetoothDeviceId;
                kotlin.jvm.internal.o.d(str2);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (concurrentHashMap.containsKey(str2)) {
                    p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, is update");
                    Iterator it = concurrentHashMap.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (kotlin.jvm.internal.o.b(((MonitoredBluetoothDeviceInfo) next).field_wechatToken, monitoredBluetoothDeviceInfo3.field_wechatToken)) {
                                break;
                            }
                        }
                    }
                    MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo4 = (MonitoredBluetoothDeviceInfo) next;
                    if (monitoredBluetoothDeviceInfo4 != null) {
                        f73475a.m(monitoredBluetoothDeviceInfo4);
                    }
                    if (!monitoredBluetoothDeviceInfo3.field_isBlocked) {
                        e(monitoredBluetoothDeviceInfo3);
                    }
                } else {
                    p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, is insert");
                    if (!monitoredBluetoothDeviceInfo3.field_isBlocked) {
                        e(monitoredBluetoothDeviceInfo3);
                    }
                }
            } else {
                p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onInfoChange, deviceInfo is invalid");
            }
            i17++;
        }
    }

    public final boolean i(MonitoredBluetoothDeviceInfo info) {
        boolean zReplace;
        kotlin.jvm.internal.o.g(info, "info");
        i1 i1VarG = g();
        if (i1VarG == null) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "setInfo, infoStorage is null");
            return false;
        }
        info.field_updateTime = System.currentTimeMillis();
        synchronized (i1VarG) {
            zReplace = i1VarG.replace(info);
        }
        if (!zReplace) {
            return zReplace;
        }
        f73475a.h(1, info);
        return zReplace;
    }

    public final boolean j(MonitoredBluetoothDeviceInfo deviceInfo, boolean z16) {
        int i16;
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeAppOnBluetoothDeviceFound, isConnected: " + z16);
        String field_appId = deviceInfo.field_appId;
        kotlin.jvm.internal.o.f(field_appId, "field_appId");
        z zVar = new z(field_appId, deviceInfo.field_versionType);
        synchronized (f73483i) {
            Set set = f73486l;
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                z zVar2 = (z) next;
                zVar2.getClass();
                if (true ^ (com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().c(zVar2.f73552a, zVar2.f73553b) != null)) {
                    arrayList.add(next);
                }
            }
            set.removeAll(arrayList);
            Set set2 = f73486l;
            if (((HashSet) set2).contains(zVar)) {
                p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeAppOnBluetoothDeviceFound, toStartWeApp has started");
            } else {
                if (((HashSet) f73484j).contains(zVar)) {
                    p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeAppOnBluetoothDeviceFound, toStartWeApp is starting");
                    HashMap map = (HashMap) f73485k;
                    Object obj = map.get(zVar);
                    Object obj2 = obj;
                    if (obj == null) {
                        HashSet hashSet = new HashSet();
                        map.put(zVar, hashSet);
                        obj2 = hashSet;
                    }
                    ((Set) obj2).add(deviceInfo);
                    return false;
                }
                int i17 = AppBrandGlobalSystemConfig.b().X;
                if ((set2 instanceof Collection) && set2.isEmpty()) {
                    i16 = 0;
                } else {
                    Iterator it5 = set2.iterator();
                    i16 = 0;
                    while (it5.hasNext()) {
                        if (((z) it5.next()).a() && (i16 = i16 + 1) < 0) {
                            ph5.c0.o();
                            throw null;
                        }
                    }
                }
                int size = ((HashSet) f73484j).size();
                m2.j("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeAppOnBluetoothDeviceFound, maxStartWeAppCount: " + i17 + ", isInBackgroundTemporaryWeAppCount: " + i16 + ", startingWeAppCount: " + size, null);
                if (i17 <= i16 + size) {
                    p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeAppOnBluetoothDeviceFound, reach max start count limit");
                    return false;
                }
            }
            ((HashSet) f73484j).add(zVar);
            e0 e0Var = new e0(deviceInfo);
            com.tencent.mm.plugin.appbrand.task.s0 s0VarA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
            int i18 = zVar.f73553b;
            String str = zVar.f73552a;
            com.tencent.luggage.sdk.processes.s sVarC = s0VarA.c(str, i18);
            if (sVarC == null) {
                p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getRunningStateAsync, aliveAppRecord is null");
                e0Var.invoke(o1.f73516i);
            } else {
                String strI = ((com.tencent.mm.plugin.appbrand.task.j) s0VarA.f(sVarC)).i();
                if (strI == null) {
                    p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getRunningStateAsync, processName is null");
                    e0Var.invoke(o1.f73516i);
                } else {
                    com.tencent.mm.ipcinvoker.f.a(strI, new IPCString(str), v.f73542d, new w(e0Var));
                }
            }
            String str2 = deviceInfo.field_bluetoothDeviceId;
            kotlin.jvm.internal.o.d(str2);
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = deviceInfo.field_appId;
            w0Var.f275954c = deviceInfo.field_versionType;
            w0Var.f275964h = deviceInfo.field_entryPackage;
            w0Var.f275967k = 1217;
            PersistableBundle persistableBundle = new PersistableBundle();
            PersistableBundle persistableBundle2 = new PersistableBundle();
            persistableBundle2.putString("appid", deviceInfo.field_appId);
            persistableBundle2.putString("bluetoothDeviceId", deviceInfo.field_bluetoothDeviceId);
            persistableBundle2.putString("deviceId", deviceInfo.field_wechatToken);
            persistableBundle2.putInt("envVersion", deviceInfo.field_versionType);
            persistableBundle2.putString("entryPackage", deviceInfo.field_entryPackage);
            persistableBundle.putPersistableBundle("DeviceDiscovery_bluetoothDeviceInfo", persistableBundle2);
            persistableBundle.putInt("DeviceDiscovery_isBluetoothDeviceConnected", z16 ? 1 : 0);
            w0Var.f275966j = persistableBundle;
            ((rd5.t0) rd5.t0.f344539d).a(new h0(w0Var, str2, deviceInfo, zVar));
            return true;
        }
    }

    public final void k(String appId, String deviceId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "statWeAppConnectGattSuccess, appId: " + appId + ", deviceId: " + deviceId);
        Map map = (Map) ((ConcurrentHashMap) f73481g).get(appId);
        if (map == null || ((Boolean) map.put(deviceId, Boolean.TRUE)) == null) {
            aVar.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "statWeAppConnectGattSuccess, we dont care");
        }
    }

    public final boolean l(String appId) {
        List list;
        kotlin.jvm.internal.o.g(appId, "appId");
        i1 i1VarG = g();
        if (i1VarG != null) {
            synchronized (i1VarG) {
                p21.a aVar = p21.a.f323746a;
                aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "unblockAppInfo, appId: ".concat(appId));
                List listX0 = i1VarG.x0(appId);
                list = null;
                if (listX0 != null) {
                    if (!i1VarG.execSQL(i1VarG.getTableName(), "UPDATE " + i1VarG.getTableName() + " SET isBlocked = 0 WHERE appId = '" + appId + '\'')) {
                        aVar.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "unblockAppInfo, execSQL fail");
                        listX0 = null;
                    }
                    list = listX0;
                }
            }
            if (list != null) {
                k0 k0Var = f73475a;
                MonitoredBluetoothDeviceInfo[] monitoredBluetoothDeviceInfoArr = (MonitoredBluetoothDeviceInfo[]) list.toArray(new MonitoredBluetoothDeviceInfo[0]);
                k0Var.h(3, (MonitoredBluetoothDeviceInfo[]) Arrays.copyOf(monitoredBluetoothDeviceInfoArr, monitoredBluetoothDeviceInfoArr.length));
                return true;
            }
        }
        p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "unblockAppInfo, fail");
        return false;
    }

    public final void m(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        if (!f73477c) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "undoMonitor, isMonitor is false");
            return;
        }
        a aVar = f73476b;
        aVar.getClass();
        m2.j("MicroMsg.AppBrandBleKeepAlive", "unregisterKeepAlive: " + monitoredBluetoothDeviceInfo, null);
        synchronized (aVar) {
            Iterator it = ((ArraySet) aVar.f73437b).iterator();
            while (it.hasNext()) {
                if (((MonitoredBluetoothDeviceInfo) ((Pair) it.next()).first).equals(monitoredBluetoothDeviceInfo)) {
                    it.remove();
                }
            }
        }
        s65.a1.f(new j0(monitoredBluetoothDeviceInfo));
    }
}
