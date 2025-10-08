package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.android.AndroidDispatcherFactory;

/* loaded from: classes11.dex */
public abstract /* synthetic */ class a0 {
    public static /* synthetic */ Iterator a() {
        try {
            return Arrays.asList(new AndroidDispatcherFactory()).iterator();
        } catch (Throwable th6) {
            throw new ServiceConfigurationError(th6.getMessage(), th6);
        }
    }
}
