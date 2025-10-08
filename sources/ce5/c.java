package ce5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class c implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f23276d = new AtomicInteger(0);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f23277e;

    public c(f fVar) {
        this.f23277e = fVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        StringBuilder sb6 = new StringBuilder("ColdPool#");
        this.f23277e.getClass();
        sb6.append(this.f23276d.getAndIncrement());
        String string = sb6.toString();
        int i16 = wd5.h.f391267b;
        wd5.d dVar = new wd5.d(new wd5.c(runnable), "[GT]" + string);
        dVar.setPriority(5);
        return dVar;
    }
}
