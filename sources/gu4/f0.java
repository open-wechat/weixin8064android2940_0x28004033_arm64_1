package gu4;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class f0 {

    /* renamed from: a */
    public static final ConcurrentHashMap f256187a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final Vector f256188b = new Vector();

    /* renamed from: c */
    public static final Vector f256189c = new Vector();

    /* renamed from: d */
    public static final ConcurrentHashMap f256190d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final ConcurrentHashMap f256191e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentHashMap f256192f = new ConcurrentHashMap();

    /* renamed from: g */
    public static boolean f256193g = false;

    public static boolean a(Intent intent, ServiceConnection serviceConnection, int i16, String str, boolean z16, Intent intent2) {
        String str2;
        boolean z17;
        long j16;
        if (intent == null) {
            m2.j("MicroMsg.MMServiceHelper", "bindService Intent == null", null);
            return false;
        }
        String className = intent.getComponent().getClassName();
        if (x8.K0(className)) {
            m2.j("MicroMsg.MMServiceHelper", "bindService() processName = %s", str);
            return false;
        }
        if ("com.tencent.mm.service.ProcessService$MMProcessService".equals(intent2.getComponent().getClassName()) && a3.f181967h) {
            m2.s("MicroMsg.MMServiceHelper", "manProc standby, skip pulling from: " + Log.getStackTraceString(new Throwable()), null);
            return false;
        }
        ConcurrentHashMap concurrentHashMap = f256187a;
        l lVar = (l) concurrentHashMap.get(str);
        intent.putExtra("class_name", className);
        intent.putExtra("service_connection", serviceConnection.hashCode());
        f256190d.put(Integer.valueOf(serviceConnection.hashCode()), className);
        if (lVar == null) {
            j0.a(32L, 1L, false);
            f256189c.add(intent);
            Context context = a3.f181960a;
            c(context, str, intent2);
            try {
                z17 = true;
                try {
                    str2 = "MicroMsg.MMServiceHelper";
                } catch (Exception e16) {
                    e = e16;
                    str2 = "MicroMsg.MMServiceHelper";
                }
            } catch (Exception e17) {
                e = e17;
                str2 = "MicroMsg.MMServiceHelper";
                z17 = true;
            }
            try {
                m2.j(str2, "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s bindService_result = %b", intent2.getComponent().getClassName(), className, str, Boolean.valueOf(context.bindService(intent2, new a0(intent2, intent2, className, str, intent, serviceConnection, z16, i16, context), 1)));
            } catch (Exception e18) {
                e = e18;
                m2.j(str2, "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s Context.bindService() Exception = %s", intent2.getComponent().getClassName(), className, str, e.getMessage());
                j16 = 1;
                m2.j(str2, "bindService() ClassName = %s ProcessName = %s", className, str);
                j0.a(31L, j16, false);
                return z17;
            }
            j16 = 1;
        } else {
            str2 = "MicroMsg.MMServiceHelper";
            z17 = true;
            j16 = 1;
            j0.a(37L, 1L, false);
            try {
                m2.j(str2, "IMMServiceStub_AIDL != null, bindService() ClassName = %s ProcessName = %s ", className, str);
            } catch (Exception e19) {
                e = e19;
            }
            try {
                lVar.qc(intent, new c0(intent2, className, str, serviceConnection));
            } catch (Exception e26) {
                e = e26;
                concurrentHashMap.remove(str);
                if (z16) {
                    a(intent, serviceConnection, i16, str, false, intent2);
                    j0.a(36L, 1L, false);
                }
                m2.j(str2, "bindService ClassName = %s ProcessName = %s exception = %s stack[%s]", className, str, e.getMessage(), new c4());
                m2.j(str2, "bindService() ClassName = %s ProcessName = %s", className, str);
                j0.a(31L, j16, false);
                return z17;
            }
        }
        m2.j(str2, "bindService() ClassName = %s ProcessName = %s", className, str);
        j0.a(31L, j16, false);
        return z17;
    }

    public static boolean b(Intent intent, ServiceConnection serviceConnection, int i16, String str, boolean z16, Intent intent2) {
        long j16;
        if (intent == null) {
            m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate Intent == null", null);
            return false;
        }
        String className = intent.getComponent().getClassName();
        if (x8.K0(className)) {
            m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() processName = %s", str);
            return false;
        }
        ConcurrentHashMap concurrentHashMap = f256187a;
        l lVar = (l) concurrentHashMap.get(str);
        intent.putExtra("class_name", className);
        intent.putExtra("service_connection", serviceConnection.hashCode());
        f256190d.put(Integer.valueOf(serviceConnection.hashCode()), className);
        m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() is waiting for conn? %s", Boolean.valueOf(f256193g));
        if (lVar != null) {
            j16 = 1;
            j0.a(37L, 1L, false);
            try {
                m2.j("MicroMsg.MMServiceHelper", "IMMServiceStub_AIDL != null, bindService() ClassName = %s ProcessName = %s ", className, str);
                try {
                    lVar.qc(intent, new x(intent2, className, str, serviceConnection));
                } catch (Exception e16) {
                    e = e16;
                    concurrentHashMap.remove(str);
                    if (z16) {
                        a(intent, serviceConnection, i16, str, false, intent2);
                        j0.a(36L, 1L, false);
                    }
                    m2.j("MicroMsg.MMServiceHelper", "bindService ClassName = %s ProcessName = %s exception = %s stack[%s]", className, str, e.getMessage(), new c4());
                    m2.j("MicroMsg.MMServiceHelper", "bindService() ClassName = %s ProcessName = %s", className, str);
                    j0.a(31L, j16, false);
                    return true;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } else {
            if (f256193g) {
                return false;
            }
            j0.a(32L, 1L, false);
            f256189c.add(intent);
            Context context = a3.f181960a;
            try {
                f256193g = true;
                m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s bindService_result = %b", intent2.getComponent().getClassName(), className, str, Boolean.valueOf(context.bindService(intent2, new v(intent2, className, str, intent, serviceConnection, z16, i16, context), 32)));
            } catch (Exception e18) {
                m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s Context.bindService() Exception = %s", intent2.getComponent().getClassName(), className, str, e18.getMessage());
            }
            j16 = 1;
        }
        m2.j("MicroMsg.MMServiceHelper", "bindService() ClassName = %s ProcessName = %s", className, str);
        j0.a(31L, j16, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.content.Context r5, java.lang.String r6, android.content.Intent r7) {
        /*
            android.content.ComponentName r0 = r7.getComponent()
            java.lang.String r0 = r0.getClassName()
            java.lang.String r1 = "com.tencent.mm.service.ProcessService$MMProcessService"
            boolean r0 = r1.equals(r0)
            java.lang.String r1 = "MicroMsg.MMServiceHelper"
            if (r0 == 0) goto L32
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.f181967h
            if (r0 == 0) goto L32
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "manProc standby, skip pulling from: "
            r5.<init>(r6)
            java.lang.Throwable r6 = new java.lang.Throwable
            r6.<init>()
            java.lang.String r6 = android.util.Log.getStackTraceString(r6)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r6)
            return
        L32:
            java.lang.String r0 = "mm"
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.D0(r6, r0)
            r0 = 0
            if (r6 != 0) goto L3c
            goto L6a
        L3c:
            r6 = 26
            boolean r6 = eo.h.c(r6)
            r2 = 1
            if (r6 == 0) goto L69
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r3 = "service_launch_way"
            r4 = 4
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r3, r4)
            java.lang.String r3 = "huawei_switch"
            int r6 = r6.getInt(r3, r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "ifTarget26StartServiceHuawei() huaweiEnable : %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r3)
            if (r6 != 0) goto L65
            r6 = r2
            goto L66
        L65:
            r6 = r0
        L66:
            if (r6 == 0) goto L69
            goto L6a
        L69:
            r0 = r2
        L6a:
            if (r0 == 0) goto L86
            r5.startService(r7)     // Catch: java.lang.Exception -> L70
            goto L86
        L70:
            r5 = move-exception
            java.lang.Class r6 = r5.getClass()
            java.lang.String r6 = r6.toString()
            java.lang.String r5 = r5.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[]{r6, r5}
            java.lang.String r6 = "startProcessService() Exception:%s %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r5)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gu4.f0.c(android.content.Context, java.lang.String, android.content.Intent):void");
    }

    public static void d(String str, boolean z16, Intent intent) {
        if ("com.tencent.mm.service.ProcessService$MMProcessService".equals(intent.getComponent().getClassName()) && a3.f181967h) {
            m2.s("MicroMsg.MMServiceHelper", "manProc standby, skip pulling from: " + Log.getStackTraceString(new Throwable()), null);
        } else {
            Context context = a3.f181960a;
            c(context, str, intent);
            context.bindService(intent, new e0(intent, str, context, z16, intent), 1);
            m2.j("MicroMsg.MMServiceHelper", "startProcessService() processName = %s", str);
        }
    }

    public static void e(Intent intent, String str, boolean z16, Intent intent2) {
        long j16;
        if (intent == null) {
            m2.j("MicroMsg.MMServiceHelper", "startService Intent == null", null);
            return;
        }
        String className = intent.getComponent().getClassName();
        if (x8.K0(className)) {
            m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = null processName = %s", str);
            return;
        }
        if ("com.tencent.mm.service.ProcessService$MMProcessService".equals(intent2.getComponent().getClassName()) && a3.f181967h) {
            m2.s("MicroMsg.MMServiceHelper", "manProc standby, skip pulling from: " + Log.getStackTraceString(new Throwable()), null);
            return;
        }
        intent.putExtra("class_name", className);
        ConcurrentHashMap concurrentHashMap = f256187a;
        l lVar = (l) concurrentHashMap.get(str);
        if (lVar == null) {
            f256188b.add(intent);
            Context context = a3.f181960a;
            c(context, str, intent2);
            try {
                m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = %s ProcessName = %s bindService_result = %b", className, str, Boolean.valueOf(context.bindService(intent2, new r(intent2, className, str, intent, z16, intent2, context), 1)));
            } catch (Exception e16) {
                m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = %s ProcessName = %s  Context.bindService() Exception = %s", className, str, e16.getMessage());
            }
            j0.a(1L, 1L, false);
            j16 = 1;
        } else {
            try {
                lVar.startService(intent);
            } catch (Exception e17) {
                concurrentHashMap.remove(str);
                if (z16) {
                    e(intent, str, false, intent2);
                    j0.a(5L, 1L, false);
                }
                m2.j("MicroMsg.MMServiceHelper", "startService ClassName = %s ProcessName = %s  exception = %s stack[%s]", className, str, e17.getMessage(), new c4());
            }
            m2.j("MicroMsg.MMServiceHelper", "IMMServiceStub_AIDL != null, startService() ClassName = %s ProcessName = %s ", className, str);
            j16 = 1;
            j0.a(6L, 1L, false);
        }
        m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = %s ProcessName = %s", className, str);
        j0.a(0L, j16, false);
    }

    public static void f(Intent intent, String str, boolean z16, Intent intent2) {
        long j16;
        if (intent == null) {
            m2.j("MicroMsg.MMServiceHelper", "stopService Intent == null", null);
            return;
        }
        String className = intent.getComponent().getClassName();
        if (x8.K0(className)) {
            m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = null processName = %s", str);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f256187a;
        l lVar = (l) concurrentHashMap.get(str);
        intent.putExtra("class_name", className);
        if (lVar == null) {
            j0.a(17L, 1L, false);
            Context context = a3.f181960a;
            c(context, str, intent2);
            try {
                m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = %s ProcessName = %s bindService_result = %b", className, str, Boolean.valueOf(context.bindService(intent2, new s(intent2, className, str, intent, z16, intent2, context), 1)));
            } catch (Exception e16) {
                m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = %s ProcessName = %s  Context.bindService() Exception = %s", className, str, e16.getMessage());
            }
        } else {
            try {
                lVar.stopService(intent);
                j16 = 1;
            } catch (Exception e17) {
                concurrentHashMap.remove(str);
                if (z16) {
                    f(intent, str, false, intent2);
                    j16 = 1;
                    j0.a(21L, 1L, false);
                } else {
                    j16 = 1;
                }
                m2.j("MicroMsg.MMServiceHelper", "stopService ClassName = %s ProcessName = %s exception = %s", className, str, e17.getMessage());
            }
            j0.a(22L, j16, false);
            m2.j("MicroMsg.MMServiceHelper", "IMMServiceStub_AIDL != null, stopService() ClassName = %s ProcessName = %s stack[%s]", className, str, new c4());
        }
        m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = %s ProcessName = %s", className, str);
        j0.a(16L, 1L, false);
    }

    public static void g(ServiceConnection serviceConnection, String str, boolean z16, Intent intent) {
        long j16;
        if (serviceConnection == null) {
            m2.j("MicroMsg.MMServiceHelper", "unbindService ServiceConnection == null", null);
            return;
        }
        String str2 = (String) f256190d.remove(Integer.valueOf(serviceConnection.hashCode()));
        IBinder iBinder = (IBinder) f256191e.remove(Integer.valueOf(serviceConnection.hashCode()));
        IBinder.DeathRecipient deathRecipient = (IBinder.DeathRecipient) f256192f.remove(Integer.valueOf(serviceConnection.hashCode()));
        if (iBinder != null) {
            iBinder.unlinkToDeath(deathRecipient, 0);
        }
        if (x8.K0(str2)) {
            m2.j("MicroMsg.MMServiceHelper", "unbindService() processName = %s", str);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("class_name", str2);
        intent2.putExtra("service_connection", serviceConnection.hashCode());
        ConcurrentHashMap concurrentHashMap = f256187a;
        l lVar = (l) concurrentHashMap.get(str);
        if (lVar == null) {
            j0.a(47L, 1L, false);
            Context context = a3.f181960a;
            c(context, str, intent);
            try {
                m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s bindService_result = %b", str2, str, Boolean.valueOf(context.bindService(intent, new d0(intent, str2, str, intent2, z16, serviceConnection, intent, context), 1)));
            } catch (Exception e16) {
                m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s  Context.bindService() Exception = %s", str2, str, e16.getMessage());
            }
            j16 = 1;
        } else {
            try {
                lVar.fa(intent2);
                j16 = 1;
            } catch (Exception e17) {
                concurrentHashMap.remove(str);
                if (z16) {
                    g(serviceConnection, str, false, intent);
                    j16 = 1;
                    j0.a(51L, 1L, false);
                } else {
                    j16 = 1;
                }
                m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s exception = %s stack[%s]", str2, str, e17.getMessage(), new c4());
            }
            j0.a(52L, j16, false);
            m2.j("MicroMsg.MMServiceHelper", "IMMServiceStub_AIDL != null, unbindService() ClassName = %s ProcessName = %s ", str2, str);
        }
        m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s processName = %s", str2, str);
        j0.a(46L, j16, false);
    }
}
