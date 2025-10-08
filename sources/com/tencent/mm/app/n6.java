package com.tencent.mm.app;

import android.content.SharedPreferences;
import android.os.Build;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes9.dex */
public abstract class n6 {
    public static boolean a(StackTraceElement[] stackTraceElementArr) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (className != null && (className.contains("de.robv.android.xposed.XposedBridge") || className.contains("com.zte.heartyservice.SCC.FrameworkBridge"))) {
                return true;
            }
        }
        return false;
    }

    public static void b() {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("patch_server_config", 0);
            if (sharedPreferences.getLong("fetch_patch_last_check", 0L) != -1) {
                sharedPreferences.edit().putLong("fetch_patch_last_check", 0L).commit();
            }
        }
    }

    public static void c(Throwable th6) throws IOException {
        ApplicationLike applicationLike = z.f51270a;
        if (applicationLike == null || applicationLike.getApplication() == null) {
            ShareTinkerLog.v("TinkerCrashProtect", "applicationlike is null", new Object[0]);
            return;
        }
        if (!af5.c.c(applicationLike)) {
            ShareTinkerLog.v("TinkerCrashProtect", "tinker is not loaded", new Object[0]);
            return;
        }
        String str = Build.MODEL;
        boolean z16 = str.contains("ZUK") || str.contains("zuk");
        boolean zA = false;
        while (th6 != null) {
            if (!zA) {
                zA = a(th6.getStackTrace());
            }
            if (zA) {
                if ((th6 instanceof IllegalAccessError) && th6.getMessage().contains("Class ref in pre-verified class resolved to unexpected implementation")) {
                    ShareTinkerLog.v("TinkerCrashProtect", "have xposed: just clean tinker", new Object[0]);
                    ShareTinkerInternals.killAllOtherProcess(applicationLike.getApplication());
                    af5.c.a(applicationLike);
                    ShareTinkerInternals.setTinkerDisableWithSharedPreferences(applicationLike.getApplication());
                    return;
                }
            }
            if (z16) {
                ShareTinkerLog.v("TinkerCrashProtect", "it is zuk model here, crash:" + th6.getMessage(), new Object[0]);
                if ((th6 instanceof XmlPullParserException) && th6.getMessage().contains("tag requires a 'drawable' attribute or child tag defining a drawable")) {
                    ShareTinkerLog.v("TinkerCrashProtect", "have zuk parse error: just clean tinker", new Object[0]);
                    ShareTinkerInternals.killAllOtherProcess(applicationLike.getApplication());
                    af5.c.a(applicationLike);
                    ShareTinkerInternals.setTinkerDisableWithSharedPreferences(applicationLike.getApplication());
                    return;
                }
            }
            th6 = th6.getCause();
        }
    }
}
