package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import java.lang.reflect.InvocationTargetException;
import p5.c;

/* loaded from: classes11.dex */
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(c cVar) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(cVar);
    }

    public static void write(RemoteActionCompat remoteActionCompat, c cVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, cVar);
    }
}
