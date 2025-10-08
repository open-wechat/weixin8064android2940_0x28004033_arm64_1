package fe5;

import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public interface a {
    Future a(Runnable runnable);

    Future b(Runnable runnable, String str);

    Future c(Runnable runnable, long j16);

    Future execute(Runnable runnable);
}
