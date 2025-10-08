package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.media.AudioManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@cv4.b
/* loaded from: classes8.dex */
public final class p5 extends bv4.w {

    /* renamed from: e, reason: collision with root package name */
    public static final TelephonyManager[] f182422e = {null};

    /* renamed from: d, reason: collision with root package name */
    public final List f182423d = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean fa() {
        /*
            java.lang.String r0 = "MicroMsg.PhoneStatusWatcher"
            r1 = 31
            r2 = 0
            boolean r1 = eo.h.a(r1)     // Catch: java.lang.Throwable -> L58
            r3 = 2
            r4 = 1
            if (r1 != 0) goto L2e
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L58
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()     // Catch: java.lang.Throwable -> L58
            int r1 = r1.targetSdkVersion     // Catch: java.lang.Throwable -> L58
            r5 = 30
            if (r1 > r5) goto L1a
            goto L2e
        L1a:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L58
            java.lang.String r5 = "audio"
            java.lang.Object r1 = r1.getSystemService(r5)     // Catch: java.lang.Throwable -> L58
            android.media.AudioManager r1 = (android.media.AudioManager) r1     // Catch: java.lang.Throwable -> L58
            int r1 = r1.getMode()     // Catch: java.lang.Throwable -> L58
            if (r1 != r3) goto L2c
        L2a:
            r1 = r4
            goto L45
        L2c:
            r1 = r2
            goto L45
        L2e:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L58
            java.lang.String r5 = "phone"
            java.lang.Object r1 = r1.getSystemService(r5)     // Catch: java.lang.Throwable -> L58
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Throwable -> L58
            int r5 = r1.getCallState()     // Catch: java.lang.Throwable -> L58
            if (r3 == r5) goto L2a
            int r1 = r1.getCallState()     // Catch: java.lang.Throwable -> L58
            if (r4 != r1) goto L2c
            goto L2a
        L45:
            java.lang.String r3 = "isCallingSync, isCalling:%b"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L53
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L53
            r4[r2] = r5     // Catch: java.lang.Throwable -> L53
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r4)     // Catch: java.lang.Throwable -> L53
            goto L67
        L53:
            r2 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto L59
        L58:
            r1 = move-exception
        L59:
            java.lang.Throwable r1 = r1.fillInStackTrace()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "iscalling sync checking failed %s,"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r1)
            r1 = r2
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.p5.fa():boolean");
    }

    public void aa(l5 l5Var) {
        da(a3.f181960a);
        synchronized (this.f182423d) {
            ((ArrayList) this.f182423d).add(l5Var);
        }
    }

    public final void da(Context context) {
        TelephonyManager[] telephonyManagerArr = f182422e;
        if (telephonyManagerArr[0] != null) {
            return;
        }
        synchronized (telephonyManagerArr) {
            if (telephonyManagerArr[0] != null) {
                return;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            try {
                if (eo.h.a(31)) {
                    m5 m5Var = new m5(this, null);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(32);
                    arrayList.add(m5Var);
                    Collections.reverse(arrayList);
                    ie0.a.d(telephonyManager, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/PhoneStatusWatcher", "initialize", "(Landroid/content/Context;)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                    telephonyManager.listen((PhoneStateListener) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.f(telephonyManager, "com/tencent/mm/sdk/platformtools/PhoneStatusWatcher", "initialize", "(Landroid/content/Context;)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                } else {
                    ((AudioManager) a3.f181960a.getSystemService("audio")).addOnModeChangedListener(((rd5.t0) rd5.t0.f344539d).o("phone_status_watcher_task"), new o5(this, null));
                }
                telephonyManagerArr[0] = telephonyManager;
            } catch (Throwable th6) {
                m2.n("MicroMsg.PhoneStatusWatcher", th6, "Failure, read_phone_state permission: %s", Boolean.valueOf(u3.j.a(context, "android.permission.READ_PHONE_STATE") != 0));
            }
        }
    }

    public void ga(l5 l5Var) {
        synchronized (this.f182423d) {
            ((ArrayList) this.f182423d).remove(l5Var);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        try {
            da(context);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PhoneStatusWatcher", th6, "Fail to do initialization.", new Object[0]);
        }
    }
}
