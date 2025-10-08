package j9;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public final class c0 implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f278577d;

    public c0(String str) {
        this.f278577d = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f278577d);
    }
}
