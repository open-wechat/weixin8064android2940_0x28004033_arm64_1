package fn5;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dn5.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a */
    public static Context f232243a;

    public static void a(String str) {
        boolean z16;
        boolean z17 = false;
        try {
            f232243a = ((Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext();
        } catch (Exception unused) {
        }
        Context context = f232243a;
        if (TextUtils.isEmpty(str)) {
            z16 = false;
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "org/extra/tools/a", "a", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                ie0.a.f(obj, "org/extra/tools/a", "a", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                z16 = true;
            } catch (Throwable th6) {
                th6.getMessage();
            }
        }
        if (z16) {
            return;
        }
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                CsoLoader.g((context.getApplicationInfo().dataDir + "/lib") + File.separator + ShareConstants.SO_PATH + str + ".so");
                z17 = true;
            } catch (Throwable th7) {
                th7.getMessage();
            }
        }
        if (z17 || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new f().b(context, str, null, null);
        } catch (Throwable unused2) {
        }
    }
}
