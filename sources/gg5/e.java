package gg5;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static String f246906a;

    /* renamed from: b, reason: collision with root package name */
    public static String f246907b;

    /* renamed from: c, reason: collision with root package name */
    public static String f246908c;

    /* renamed from: d, reason: collision with root package name */
    public static String f246909d;

    public static String a() {
        String string;
        if (TextUtils.isEmpty(f246907b)) {
            Bundle bundle = XWalkEnvironment.f321780n;
            synchronized (bundle) {
                string = bundle.getString("deviceModel", null);
            }
            if (string != null) {
                f246907b = string;
                w3.f("CachedSystemBuildInfo", "device model from init args:" + f246907b);
            } else {
                f246907b = Build.MODEL;
                w3.g("CachedSystemBuildInfo", "device model, not available in init args, use Build.MODEL:" + f246907b);
            }
        }
        return f246907b;
    }
}
