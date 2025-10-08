package sa;

import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.zzi;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class m {

    /* renamed from: g */
    public static int f354161g;

    /* renamed from: h */
    public static PendingIntent f354162h;

    /* renamed from: b */
    public final Context f354164b;

    /* renamed from: c */
    public final f f354165c;

    /* renamed from: e */
    public Messenger f354167e;

    /* renamed from: f */
    public zzi f354168f;

    /* renamed from: a */
    public final t0.n f354163a = new t0.n();

    /* renamed from: d */
    public final Messenger f354166d = new Messenger(new n(this, Looper.getMainLooper()));

    public m(Context context, f fVar) {
        this.f354164b = context;
        this.f354165c = fVar;
    }

    public final void a(String str, Bundle bundle) {
        synchronized (this.f354163a) {
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f354163a.remove(str);
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(bundle);
                return;
            }
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Missing callback for ".concat(strValueOf);
            }
        }
    }

    public final Bundle b(Bundle bundle) throws RemoteException, IOException {
        int i16;
        j0 j0Var;
        int i17;
        PackageInfo packageInfoC;
        f fVar = this.f354165c;
        synchronized (fVar) {
            if (fVar.f354138d == 0 && (packageInfoC = fVar.c("com.google.android.gms")) != null) {
                fVar.f354138d = packageInfoC.versionCode;
            }
            i16 = fVar.f354138d;
        }
        if (i16 < 12000000) {
            Bundle bundleC = c(bundle);
            if (bundleC == null || !bundleC.containsKey("google.messenger")) {
                return bundleC;
            }
            Bundle bundleC2 = c(bundle);
            if (bundleC2 == null || !bundleC2.containsKey("google.messenger")) {
                return bundleC2;
            }
            return null;
        }
        Context context = this.f354164b;
        synchronized (j0.class) {
            if (j0.f354146e == null) {
                j0.f354146e = new j0(context, Executors.newSingleThreadScheduledExecutor());
            }
            j0Var = j0.f354146e;
        }
        synchronized (j0Var) {
            i17 = j0Var.f354150d;
            j0Var.f354150d = i17 + 1;
        }
        try {
            return (Bundle) Tasks.await(j0Var.a(new e(i17, 1, bundle)));
        } catch (InterruptedException | ExecutionException e16) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                new StringBuilder(String.valueOf(e16).length() + 22);
            }
            if (!(e16.getCause() instanceof d) || ((d) e16.getCause()).f354130d != 4) {
                return null;
            }
            Bundle bundleC3 = c(bundle);
            if (bundleC3 == null || !bundleC3.containsKey("google.messenger")) {
                return bundleC3;
            }
            Bundle bundleC4 = c(bundle);
            if (bundleC4 == null || !bundleC4.containsKey("google.messenger")) {
                return bundleC4;
            }
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:101|(1:103)(1:104)|105|46|112|(1:114)|115|(5:(7:117|(0)(2:126|(1:128)(1:129))|167|130|131|f7|135)|167|130|131|f7)|119|168|120|(1:122)(1:123)) */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00cf, code lost:
    
        android.util.Log.isLoggable("FirebaseInstanceId", 3);
        r0 = r0;
        r2 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.tasks.TaskCompletionSource, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.TimeUnit] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Intent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x00dc -> B:167:0x00e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x00e2 -> B:167:0x00e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle c(android.os.Bundle r8) throws android.os.RemoteException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sa.m.c(android.os.Bundle):android.os.Bundle");
    }
}
