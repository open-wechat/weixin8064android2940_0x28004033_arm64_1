package ua;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: f, reason: collision with root package name */
    public static c f371622f;

    /* renamed from: a, reason: collision with root package name */
    public final Context f371623a;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f371624b;

    /* renamed from: c, reason: collision with root package name */
    public Method f371625c;

    /* renamed from: d, reason: collision with root package name */
    public Method f371626d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f371627e = new AtomicInteger((int) SystemClock.elapsedRealtime());

    public c(Context context) {
        this.f371623a = context.getApplicationContext();
    }

    public static String a(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    public static void b(Intent intent, Bundle bundle) {
        for (String str : bundle.keySet()) {
            if (str.startsWith("google.c.a.") || str.equals("from")) {
                intent.putExtra(str, bundle.getString(str));
            }
        }
    }

    public final Bundle c() throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f371623a;
        Bundle bundle2 = this.f371624b;
        if (bundle2 != null) {
            return bundle2;
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
            return Bundle.EMPTY;
        }
        this.f371624b = bundle;
        return bundle;
    }

    public final boolean d(int i16) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            return !(this.f371623a.getResources().getDrawable(i16, null) instanceof AdaptiveIconDrawable);
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    public final String e(Bundle bundle, String str) {
        Object[] objArr;
        String strA = a(bundle, str);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = a(bundle, String.valueOf(str).concat("_loc_key"));
        if (TextUtils.isEmpty(strA2)) {
            return null;
        }
        Context context = this.f371623a;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(strA2, "string", context.getPackageName());
        if (identifier == 0) {
            String strValueOf = String.valueOf(str);
            new StringBuilder(String.valueOf(("_loc_key".length() != 0 ? strValueOf.concat("_loc_key") : new String(strValueOf)).substring(6)).length() + 49 + String.valueOf(strA2).length());
            return null;
        }
        String strA3 = a(bundle, String.valueOf(str).concat("_loc_args"));
        if (TextUtils.isEmpty(strA3)) {
            objArr = null;
        } else {
            try {
                JSONArray jSONArray = new JSONArray(strA3);
                int length = jSONArray.length();
                objArr = new String[length];
                for (int i16 = 0; i16 < length; i16++) {
                    objArr[i16] = jSONArray.opt(i16);
                }
            } catch (JSONException unused) {
                new StringBuilder(String.valueOf(String.valueOf(str).concat("_loc_args").substring(6)).length() + 41 + String.valueOf(strA3).length());
            }
        }
        if (objArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArr);
        } catch (MissingFormatArgumentException unused2) {
            new StringBuilder(String.valueOf(strA2).length() + 58 + String.valueOf(Arrays.toString(objArr)).length());
            return null;
        }
    }
}
