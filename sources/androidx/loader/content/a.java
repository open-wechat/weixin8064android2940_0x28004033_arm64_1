package androidx.loader.content;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public final class a extends m implements Runnable {

    /* renamed from: n */
    public final CountDownLatch f7348n = new CountDownLatch(1);

    /* renamed from: o */
    public boolean f7349o;

    /* renamed from: p */
    public final /* synthetic */ b f7350p;

    public a(b bVar) {
        this.f7350p = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7349o = false;
        this.f7350p.executePendingTask();
    }
}
