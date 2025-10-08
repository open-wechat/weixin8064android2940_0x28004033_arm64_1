package gq1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f255354d;

    public a(d dVar, Runnable runnable) {
        this.f255354d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m2.j("MicroMsg.INotificationManagerInvocationHandler", "run on my runnable", null);
            this.f255354d.run();
        } catch (Exception unused) {
            m2.j("MicroMsg.INotificationManagerInvocationHandler", "protect succ", null);
        }
    }
}
