package u3;

import android.content.Context;
import java.io.File;

/* loaded from: classes11.dex */
public abstract class g {
    public static Context a(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static File b(Context context) {
        return context.getDataDir();
    }

    public static boolean c(Context context) {
        return context.isDeviceProtectedStorage();
    }
}
