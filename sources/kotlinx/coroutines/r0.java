package kotlinx.coroutines;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.android.AndroidExceptionPreHandler;

/* loaded from: classes11.dex */
public abstract /* synthetic */ class r0 {
    public static /* synthetic */ Iterator a() {
        try {
            return Arrays.asList(new AndroidExceptionPreHandler()).iterator();
        } catch (Throwable th6) {
            throw new ServiceConfigurationError(th6.getMessage(), th6);
        }
    }
}
