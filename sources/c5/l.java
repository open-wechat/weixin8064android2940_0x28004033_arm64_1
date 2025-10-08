package c5;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes8.dex */
public abstract class l {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
