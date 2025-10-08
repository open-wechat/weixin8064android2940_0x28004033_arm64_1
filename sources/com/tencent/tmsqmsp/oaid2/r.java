package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.tencent.tmsqmsp.oaid2.u;

/* loaded from: classes8.dex */
public class r {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f202259a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f202260b;

        public a(String str, boolean z16) {
            this.f202259a = str;
            this.f202260b = z16;
        }

        public final String a() {
            return this.f202259a;
        }

        public final boolean b() {
            return this.f202260b;
        }
    }

    private static boolean a(Context context, String str) {
        return b(context, str) != null;
    }

    private static String b(Context context) {
        if (!a(context, "com.huawei.hwid")) {
            if (a(context, "com.huawei.hms")) {
                return "com.huawei.hms";
            }
            if (a(context, "com.huawei.hwid.tv")) {
                return "com.huawei.hwid.tv";
            }
        }
        return "com.huawei.hwid";
    }

    public static a a(Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            t0.a("Cannot be called from the main thread");
            return null;
        }
        try {
            String strB = b(context);
            if (context.getPackageManager().getPackageInfo(strB, 128) == null) {
                return null;
            }
            s sVar = new s();
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(strB);
            if (!context.bindService(intent, sVar, 1)) {
                t0.a("bind failed");
                return null;
            }
            t0.b("bind ok");
            try {
                try {
                    try {
                        if (sVar.f202269a) {
                            try {
                                context.unbindService(sVar);
                            } catch (Throwable unused) {
                            }
                            return null;
                        }
                        sVar.f202269a = true;
                        u uVarA = u.a.a(sVar.f202270b.take());
                        a aVar = new a(uVarA.m(), uVarA.h());
                        try {
                            context.unbindService(sVar);
                        } catch (Throwable unused2) {
                        }
                        return aVar;
                    } catch (RemoteException unused3) {
                        t0.a("bind hms service RemoteException");
                        try {
                            return null;
                        } catch (Throwable unused4) {
                            return null;
                        }
                    }
                } catch (Throwable unused5) {
                    t0.a("bind hms service InterruptedException");
                    return null;
                }
            } finally {
                try {
                    context.unbindService(sVar);
                } catch (Throwable unused6) {
                }
            }
        } catch (Throwable unused7) {
            t0.a("pkg not found");
            return null;
        }
    }

    private static PackageInfo b(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    return null;
                }
                return packageManager.getPackageInfo(str, 128);
            } catch (PackageManager.NameNotFoundException unused) {
                t0.a("getPackageInfo NameNotFoundException");
            } catch (Throwable unused2) {
                t0.a("getPackageInfo Exception");
                return null;
            }
        }
        return null;
    }
}
