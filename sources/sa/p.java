package sa;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes11.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f354178a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f354179b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f354180c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f354181d;

    public p(Context context) {
        boolean zIsEmpty;
        g0 g0Var = new g0();
        this.f354181d = new t0.b();
        this.f354179b = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f354178a = sharedPreferences;
        this.f354180c = g0Var;
        Object obj = u3.j.f369215a;
        File file = new File(u3.e.c(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                c();
                FirebaseInstanceId.b().n();
            }
        } catch (IOException e16) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e16.getMessage());
                if (strValueOf.length() != 0) {
                    "Error creating file in no backup dir: ".concat(strValueOf);
                }
            }
        }
    }

    public static String a(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb6.append(str);
        sb6.append("|T|");
        sb6.append(str2);
        sb6.append("|");
        sb6.append(str3);
        return sb6.toString();
    }

    public static String d(String str, String str2) {
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb6.append(str);
        sb6.append("|S|");
        sb6.append(str2);
        return sb6.toString();
    }

    public final synchronized String b() {
        String string = this.f354178a.getString("topic_operaion_queue", null);
        if (string != null) {
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length > 1 && !TextUtils.isEmpty(strArrSplit[1])) {
                return strArrSplit[1];
            }
        }
        return null;
    }

    public final synchronized void c() {
        ((t0.n) this.f354181d).clear();
        Context context = this.f354179b;
        Object obj = u3.j.f369215a;
        File fileC = u3.e.c(context);
        if (fileC == null || !fileC.isDirectory()) {
            fileC = context.getFilesDir();
        }
        for (File file : fileC.listFiles()) {
            if (file.getName().startsWith("com.google.InstanceId")) {
                file.delete();
            }
        }
        this.f354178a.edit().clear().commit();
    }
}
