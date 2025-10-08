package ql5;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public class d implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f338035e;

    public d(String str, boolean z16) {
        this.f338034d = str;
        this.f338035e = z16;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f338034d);
        thread.setDaemon(this.f338035e);
        return thread;
    }
}
