package tm5;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ResourceBundle f365924a;

    static {
        try {
            final Locale locale = Locale.getDefault();
            final String str = "org.apache.commons.compress.harmony.archive.internal.nls.messages";
            ResourceBundle resourceBundle = null;
            try {
                final byte b16 = 0 == true ? 1 : 0;
                resourceBundle = (ResourceBundle) AccessController.doPrivileged(new PrivilegedAction(str, locale, b16) { // from class: tm5.a$$a

                    /* renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ String f365925a;

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Locale f365926b;

                    @Override // java.security.PrivilegedAction
                    public final Object run() {
                        return ResourceBundle.getBundle(this.f365925a, this.f365926b, ClassLoader.getSystemClassLoader());
                    }
                });
            } catch (MissingResourceException unused) {
            }
            f365924a = resourceBundle;
        } catch (Throwable unused2) {
        }
    }
}
