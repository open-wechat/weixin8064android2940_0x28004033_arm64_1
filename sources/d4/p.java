package d4;

import android.os.Process;

/* loaded from: classes11.dex */
public class p extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final int f208054d;

    public p(Runnable runnable, String str, int i16) {
        super(runnable, str);
        this.f208054d = i16;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(this.f208054d);
        super.run();
    }
}
