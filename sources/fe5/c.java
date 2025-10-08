package fe5;

import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public abstract class c {
    public static Future a(Runnable runnable) {
        return b.f228424a.execute(runnable);
    }

    public static Future b(Runnable runnable) {
        return b.f228424a.a(runnable);
    }
}
