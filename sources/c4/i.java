package c4;

import android.content.res.Configuration;
import android.os.LocaleList;

/* loaded from: classes11.dex */
public abstract class i {
    public static LocaleList a(Configuration configuration) {
        return configuration.getLocales();
    }

    public static void b(Configuration configuration, n nVar) {
        configuration.setLocales((LocaleList) nVar.f19477a.a());
    }
}
