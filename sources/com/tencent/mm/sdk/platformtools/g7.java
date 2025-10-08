package com.tencent.mm.sdk.platformtools;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public abstract class g7 {

    /* renamed from: a, reason: collision with root package name */
    public static AtomicBoolean f182098a;

    public static String a(Context context) {
        List<ComponentName> activeAdmins;
        try {
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy");
            if (devicePolicyManager == null || (activeAdmins = devicePolicyManager.getActiveAdmins()) == null) {
                return "host";
            }
            Iterator<ComponentName> it = activeAdmins.iterator();
            while (it.hasNext()) {
                if (devicePolicyManager.isProfileOwnerApp(it.next().getPackageName())) {
                    return "work";
                }
            }
            return "host";
        } catch (Exception unused) {
            return "host";
        }
    }

    public static int b() {
        return Process.myUserHandle().hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static String c(Context context) {
        int iB = b();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(iB));
        int iIsSystemUser = -1;
        iIsSystemUser = -1;
        try {
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null) {
                for (UserHandle userHandle : userManager.getUserProfiles()) {
                    if (!arrayList.contains(Integer.valueOf(userHandle.hashCode()))) {
                        arrayList.add(Integer.valueOf(userHandle.hashCode()));
                    }
                }
                iIsSystemUser = userManager.isSystemUser();
            }
        } catch (Throwable unused) {
        }
        Iterator it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (!TextUtils.isEmpty(str)) {
                str = str + "|";
            }
            str = str + num;
        }
        return str + " sys(" + iIsSystemUser + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(android.content.Context r4) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = com.tencent.mm.sdk.platformtools.g7.f182098a
            if (r0 != 0) goto L54
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            int r1 = b()
            if (r1 == 0) goto L4e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "user"
            java.lang.Object r2 = r4.getSystemService(r2)     // Catch: java.lang.Throwable -> L3c
            android.os.UserManager r2 = (android.os.UserManager) r2     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3c
            java.util.List r2 = r2.getUserProfiles()     // Catch: java.lang.Throwable -> L3c
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L3c
        L24:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L3c
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L3c
            android.os.UserHandle r3 = (android.os.UserHandle) r3     // Catch: java.lang.Throwable -> L3c
            int r3 = r3.hashCode()     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L3c
            r1.add(r3)     // Catch: java.lang.Throwable -> L3c
            goto L24
        L3c:
            int r1 = r1.size()
            r2 = 1
            if (r1 <= r2) goto L4e
            java.lang.String r4 = a(r4)
            java.lang.String r1 = "host"
            boolean r4 = r1.equals(r4)
            goto L4f
        L4e:
            r4 = 0
        L4f:
            r0.<init>(r4)
            com.tencent.mm.sdk.platformtools.g7.f182098a = r0
        L54:
            java.util.concurrent.atomic.AtomicBoolean r4 = com.tencent.mm.sdk.platformtools.g7.f182098a
            boolean r4 = r4.get()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.g7.d(android.content.Context):boolean");
    }
}
