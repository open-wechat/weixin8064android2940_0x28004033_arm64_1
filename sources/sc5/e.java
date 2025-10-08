package sc5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.stubs.logger.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;
import tc5.k;
import tc5.l;
import tc5.m;
import tc5.n;
import tc5.o;
import tc5.p;

/* loaded from: classes8.dex */
public abstract class e {

    /* renamed from: a */
    public static final Map f354792a;

    /* renamed from: b */
    public static final f[] f354793b;

    /* renamed from: c */
    public static final boolean[] f354794c;

    /* renamed from: d */
    public static final String f354795d;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f354792a = concurrentHashMap;
        f354793b = new f[]{null};
        f354794c = new boolean[]{false};
        concurrentHashMap.put("FF5E66B", new d(new o()));
        concurrentHashMap.put("C1AAFC7", new d(new tc5.g()));
        concurrentHashMap.put("B2F39F1", new d(new tc5.d()));
        concurrentHashMap.put("E389A21", new d(new tc5.i()));
        concurrentHashMap.put("750379B", new d(new tc5.i()));
        concurrentHashMap.put("C892BA2", new d(new l()));
        concurrentHashMap.put("7CD3AF2", new d(new l()));
        concurrentHashMap.put("C1F2239", new d(new tc5.a()));
        concurrentHashMap.put("B09207F", new d(new n()));
        concurrentHashMap.put("43780D5", new d(new l()));
        concurrentHashMap.put("22C4185", new d(new tc5.j()));
        concurrentHashMap.put("FE54627", new d(new m()));
        concurrentHashMap.put("22792AF", new d(new k()));
        concurrentHashMap.put("7675ECA", new d(new p()));
        concurrentHashMap.put("58749C2", new d(new tc5.b()));
        concurrentHashMap.put("750BD40", new d(new tc5.b()));
        concurrentHashMap.put("14BB28A", new d(new tc5.b()));
        f354795d = "";
        try {
            f354795d = uc5.a.a(Build.MANUFACTURER.toLowerCase().getBytes()).substring(0, 7);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void a(Context context) {
        boolean z16;
        Log.i("MicroMsg.MsaIdManager", "[+] asyncInit called.");
        boolean[] zArr = f354794c;
        synchronized (zArr) {
            z16 = zArr[0];
        }
        if (z16) {
            boolean z17 = x8.f182599a;
            Log.w("MicroMsg.MsaIdManager", "[!] Initializing before, ignore this invocation. call_stack: %s", new c4());
            return;
        }
        synchronized (zArr) {
            zArr[0] = true;
        }
        d dVar = (d) ((ConcurrentHashMap) f354792a).get(b(context));
        if (dVar != null) {
            ((t0) t0.f344539d).i(new c(dVar, context), "sn-msa-init-waiter");
            return;
        }
        Log.e("MicroMsg.MsaIdManager", "[-] asyncInit, Unsupport device.");
        f[] fVarArr = f354793b;
        synchronized (fVarArr) {
            fVarArr[0] = f.a(-10);
        }
        d();
    }

    public static String b(Context context) {
        boolean z16;
        boolean z17 = false;
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            z16 = !packageManager.queryIntentServices(intent, 0).isEmpty();
        } catch (Exception unused) {
            z16 = false;
        }
        if (z16) {
            return "B2F39F1";
        }
        Map map = f354792a;
        String str = f354795d;
        if (!((ConcurrentHashMap) map).containsKey(str)) {
            String[] strArr = {"com.huawei.hwid", "com.huawei.hms", "com.huawei.hwid.tv"};
            PackageManager packageManager2 = context.getPackageManager();
            int i16 = 0;
            while (true) {
                if (i16 >= 3) {
                    break;
                }
                if (packageManager2.getPackageInfo(strArr[i16], 0) != null) {
                    z17 = true;
                    break;
                }
                i16++;
            }
            if (z17 && ((ConcurrentHashMap) map).containsKey("C1AAFC7")) {
                return "C1AAFC7";
            }
        }
        return tc5.c.b() ? "58749C2" : str;
    }

    public static synchronized f c(Context context) {
        boolean z16;
        f fVar;
        f fVar2;
        f fVarA;
        f fVarA2;
        int i16;
        f[] fVarArr = f354793b;
        synchronized (fVarArr) {
            f fVar3 = fVarArr[0];
            if (fVar3 != null && (i16 = fVar3.f354797b) != -12) {
                Log.i("MicroMsg.MsaIdManager", "[+] getOAID, hit cache, errcode: %s, oaid: %s", Integer.valueOf(i16), fVarArr[0].f354796a);
                return fVarArr[0];
            }
            boolean[] zArr = f354794c;
            synchronized (zArr) {
                z16 = zArr[0];
            }
            if (z16) {
                Log.w("MicroMsg.MsaIdManager", "[!] still initializing, skip rest logic.");
                synchronized (fVarArr) {
                    fVarA2 = f.a(-12);
                    fVarArr[0] = fVarA2;
                }
                return fVarA2;
            }
            d dVar = (d) ((ConcurrentHashMap) f354792a).get(b(context));
            if (dVar == null) {
                synchronized (fVarArr) {
                    fVarArr[0] = f.a(-10);
                    Log.w("MicroMsg.MsaIdManager", "[!] getOAID, unsupported device.");
                    fVar = fVarArr[0];
                }
                return fVar;
            }
            int i17 = dVar.f354791b;
            if (i17 > 5) {
                synchronized (fVarArr) {
                    fVarArr[0] = f.a(-13);
                    Log.w("MicroMsg.MsaIdManager", "[!] getOAID, too many attempts.");
                    fVar2 = fVarArr[0];
                }
                return fVar2;
            }
            dVar.f354791b = i17 + 1;
            Log.w("MicroMsg.MsaIdManager", "[!] getOAID, no cached res, trigger async init now.");
            a(context);
            synchronized (fVarArr) {
                fVarA = f.a(-12);
                fVarArr[0] = fVarA;
            }
            return fVarA;
        }
    }

    public static void d() {
        boolean[] zArr = f354794c;
        synchronized (zArr) {
            zArr[0] = false;
        }
    }
}
