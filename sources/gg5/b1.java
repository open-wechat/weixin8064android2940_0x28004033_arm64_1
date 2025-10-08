package gg5;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class b1 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f246899a;

    public static void a() {
        if (!(Looper.getMainLooper().getThread() == Thread.currentThread())) {
            throw new IllegalStateException("This operation must be performed on the UI thread.");
        }
    }

    public static void b(Context context, String str, String str2) {
        ClipboardManager clipboardManager;
        if (TextUtils.isEmpty(str2) || (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) == null) {
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
    }

    public static boolean c() {
        return XWalkEnvironment.l().equalsIgnoreCase(XWalkEnvironment.getProcessName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public static String d(Context context, String str) throws Throwable {
        BufferedReader bufferedReader;
        ?? r06 = 0;
        try {
            try {
                StringBuilder sb6 = new StringBuilder();
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
                boolean z16 = true;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb6.toString();
                            v.l(bufferedReader);
                            return string;
                        }
                        if (z16) {
                            z16 = false;
                        } else {
                            sb6.append('\n');
                        }
                        sb6.append(line);
                    } catch (IOException e16) {
                        e = e16;
                        w3.d("XWebChoreHandler", "loadAssetTextAsString, error:", e);
                        v.l(bufferedReader);
                        return null;
                    }
                }
            } catch (IOException e17) {
                e = e17;
                bufferedReader = null;
            } catch (Throwable th6) {
                th = th6;
                v.l(r06);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            r06 = str;
            v.l(r06);
            throw th;
        }
    }

    public static Object e(Callable callable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return callable.call();
        }
        FutureTask futureTask = new FutureTask(callable);
        new Handler(Looper.getMainLooper()).post(futureTask);
        return futureTask.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, blocks: (B:27:0x0059, B:29:0x007d), top: B:83:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.b1.f():void");
    }

    public static void g(Context context, String str, boolean z16) {
        w3.f("XWebChoreHandler", "showAlert, shouldAlert:" + z16 + ", message:" + str);
        try {
            if (z16) {
                new AlertDialog.Builder(context).setTitle("\u63d0\u793a").setMessage(str).setPositiveButton("\u786e\u5b9a", new a1()).show();
            } else {
                Toast.makeText(context, str, 0).show();
            }
        } catch (Exception e16) {
            w3.d("XWebChoreHandler", "showAlert, error:", e16);
        }
    }
}
