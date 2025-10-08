package s3;

import android.app.LocaleManager;
import android.os.LocaleList;

/* loaded from: classes11.dex */
public abstract class z {
    public static LocaleList a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static LocaleList b(Object obj) {
        return ((LocaleManager) obj).getSystemLocales();
    }
}
