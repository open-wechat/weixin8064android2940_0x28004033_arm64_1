package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;

/* loaded from: classes6.dex */
public class h3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        synchronized (com.tencent.xweb.t1.class) {
            w3.f("XWebChildProcessMonitor", "resetCrashCount");
            SharedPreferences sharedPreferencesD = x3.d();
            if (sharedPreferencesD != null) {
                sharedPreferencesD.edit().remove(com.tencent.xweb.t1.e()).apply();
                sharedPreferencesD.edit().remove("SP_KEY_LAST_DISABLE_START_TIME").apply();
                sharedPreferencesD.edit().remove("SP_KEY_CHILD_PROCESS_CRASH_KEY").apply();
            }
        }
        return wf5.a.b();
    }
}
