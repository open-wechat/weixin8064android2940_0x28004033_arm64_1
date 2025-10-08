package pz4;

import android.os.Bundle;
import android.text.TextUtils;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f332002a = new m0(null);

    /* renamed from: b, reason: collision with root package name */
    public static String f332003b;

    public static final String a(long j16, Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("service_notify_session_id");
            if (!TextUtils.isEmpty(string)) {
                f332003b = string;
                return string;
            }
        }
        String str = j1.b().j() + '_' + j16;
        f332003b = str;
        return str;
    }
}
