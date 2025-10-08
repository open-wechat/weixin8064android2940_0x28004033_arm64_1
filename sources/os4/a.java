package os4;

import android.app.Application;
import android.os.Build;
import android.util.Log;
import com.tencent.matrix.lifecycle.g0;
import com.tencent.mm.app.h5;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a */
    public final long f322173a = System.currentTimeMillis();

    /* renamed from: b */
    public vg0.c f322174b = null;

    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:70|54)|72|58|61|65|66) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x008b, code lost:
    
        r4 = java.lang.Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new java.lang.Class[0]);
        r4.setAccessible(true);
        r4 = r4.invoke(null, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b8, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b9, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BaseStartupRoutine", r13, "[-] Fail to inject app instance into ActivityThread.", new java.lang.Object[0]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.app.Application r13) {
        /*
            r12 = this;
            java.lang.String r0 = "[+] injectAppInstanceForEarlyFetching() costs %s ms."
            java.lang.String r1 = "MicroMsg.BaseStartupRoutine"
            long r2 = java.lang.System.currentTimeMillis()
            boolean r4 = r13 instanceof com.tencent.mm.app.Application
            if (r4 == 0) goto L14
            r4 = r13
            com.tencent.mm.app.Application r4 = (com.tencent.mm.app.Application) r4
            android.content.Context r4 = r4._doNotCallThisMethodUnlessYouNeedToGetBaseContextForHacking()
            goto L24
        L14:
            boolean r4 = r13 instanceof com.tencent.mm.app.GPApplication
            if (r4 == 0) goto L20
            r4 = r13
            com.tencent.mm.app.GPApplication r4 = (com.tencent.mm.app.GPApplication) r4
            android.content.Context r4 = r4._doNotCallThisMethodUnlessYouNeedToGetBaseContextForHacking()
            goto L24
        L20:
            android.content.Context r4 = r13.getBaseContext()
        L24:
            boolean r5 = r4 instanceof android.content.ContextWrapper
            if (r5 == 0) goto L33
            r5 = r4
            android.content.ContextWrapper r5 = (android.content.ContextWrapper) r5
            android.content.Context r5 = r5.getBaseContext()
            if (r5 == 0) goto L33
            r4 = r5
            goto L24
        L33:
            r5 = 0
            r6 = 0
            r7 = 1
            java.lang.Class r8 = r4.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r9 = "mPackageInfo"
            java.lang.reflect.Field r8 = r8.getDeclaredField(r9)     // Catch: java.lang.Throwable -> L71
            r8.setAccessible(r7)     // Catch: java.lang.Throwable -> L71
            java.lang.Object r8 = r8.get(r4)     // Catch: java.lang.Throwable -> L71
            java.lang.Class r9 = r8.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r10 = "getResources"
            java.lang.Class[] r11 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L71
            java.lang.reflect.Method r9 = r9.getDeclaredMethod(r10, r11)     // Catch: java.lang.Throwable -> L71
            r9.setAccessible(r7)     // Catch: java.lang.Throwable -> L71
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L71
            r9.invoke(r8, r10)     // Catch: java.lang.Throwable -> L71
            java.lang.Class r9 = r8.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r10 = "mApplication"
            java.lang.reflect.Field r9 = r9.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L71
            r9.setAccessible(r7)     // Catch: java.lang.Throwable -> L71
            r9.set(r8, r13)     // Catch: java.lang.Throwable -> L71
            java.lang.String r8 = "[+] Inject app instance into LoadedApk done."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r5)     // Catch: java.lang.Throwable -> L71
            goto L79
        L71:
            r8 = move-exception
            java.lang.String r9 = "[-] Fail to inject app instance into LoadedApk."
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> Ld1
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r9, r10)     // Catch: java.lang.Throwable -> Ld1
        L79:
            java.lang.Class r8 = r4.getClass()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r9 = "mMainThread"
            java.lang.reflect.Field r8 = r8.getDeclaredField(r9)     // Catch: java.lang.Throwable -> L8b
            r8.setAccessible(r7)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r4 = r8.get(r4)     // Catch: java.lang.Throwable -> L8b
            goto La2
        L8b:
            java.lang.String r4 = "android.app.ActivityThread"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r8 = "currentActivityThread"
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> Lb8
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r8, r9)     // Catch: java.lang.Throwable -> Lb8
            r4.setAccessible(r7)     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object r4 = r4.invoke(r5, r8)     // Catch: java.lang.Throwable -> Lb8
        La2:
            java.lang.Class r8 = r4.getClass()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r9 = "mInitialApplication"
            java.lang.reflect.Field r8 = r8.getDeclaredField(r9)     // Catch: java.lang.Throwable -> Lb8
            r8.setAccessible(r7)     // Catch: java.lang.Throwable -> Lb8
            r8.set(r4, r13)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r13 = "[+] Inject app instance into ActivityThread done."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r5)     // Catch: java.lang.Throwable -> Lb8
            goto Lc0
        Lb8:
            r13 = move-exception
            java.lang.String r4 = "[-] Fail to inject app instance into ActivityThread."
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> Ld1
            com.tencent.mm.sdk.platformtools.m2.n(r1, r13, r4, r5)     // Catch: java.lang.Throwable -> Ld1
        Lc0:
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            java.lang.Long r13 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r13)
            return
        Ld1:
            r13 = move-exception
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: os4.a.a(android.app.Application):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x020b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.tinker.entry.ApplicationLike r17) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: os4.a.b(com.tencent.tinker.entry.ApplicationLike):void");
    }

    public void c(ApplicationLike applicationLike) {
        Application application = applicationLike.getApplication();
        if (h5.a(application).f50854f) {
            if (Build.MANUFACTURER.equals("samsung") && Build.VERSION.SDK_INT <= 24) {
                application.registerActivityLifecycleCallbacks(new fh0.d(application));
            }
            a3.f181960a.getSystemService("audio");
        }
        boolean z16 = com.tencent.mm.matrix.l.f64714a;
        m2.j("MicroMsg.MatrixDelegate", "onAppCreate", null);
        try {
            g0.a(application, ll0.f.f298676a);
        } catch (Throwable th6) {
            m2.n("MicroMsg.MatrixDelegate", th6, "init Matrix-lifecycle failed", new Object[0]);
            ((ArrayList) com.tencent.mm.matrix.l.f64715b).add(new com.tencent.mm.matrix.n(24556, 110, z.f51272c + " - " + Log.getStackTraceString(th6)));
        }
    }

    public abstract void d(ApplicationLike applicationLike);

    /* JADX WARN: Removed duplicated region for block: B:487:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0861 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList e(com.tencent.tinker.entry.ApplicationLike r20) {
        /*
            Method dump skipped, instructions count: 2387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: os4.a.e(com.tencent.tinker.entry.ApplicationLike):java.util.ArrayList");
    }

    public void f(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((de5.c) it.next()).get();
            } catch (InterruptedException | ExecutionException e16) {
                int i16 = uk.b.f373543a;
                m2.n("MicroMsg.BaseStartupRoutine", e16, "", new Object[0]);
            }
        }
    }
}
