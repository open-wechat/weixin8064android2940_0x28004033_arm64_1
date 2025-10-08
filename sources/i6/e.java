package i6;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class e implements Executor {

    /* renamed from: d */
    public final ThreadLocal f267146d = new ThreadLocal();

    public e(d dVar) {
    }

    public final int a() {
        ThreadLocal threadLocal = this.f267146d;
        Integer num = (Integer) threadLocal.get();
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() - 1;
        if (iIntValue == 0) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(iIntValue));
        }
        return iIntValue;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        ThreadLocal threadLocal = this.f267146d;
        Integer num = (Integer) threadLocal.get();
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        threadLocal.set(Integer.valueOf(iIntValue));
        try {
            if (iIntValue <= 15) {
                runnable.run();
            } else {
                f.f267147c.f267148a.execute(runnable);
            }
            a();
        } catch (Throwable th6) {
            a();
            throw th6;
        }
    }
}
