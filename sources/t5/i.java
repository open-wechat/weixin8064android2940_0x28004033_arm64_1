package t5;

import androidx.work.CoroutineWorker;
import kotlinx.coroutines.o2;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CoroutineWorker f361487d;

    public i(CoroutineWorker coroutineWorker) {
        this.f361487d = coroutineWorker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f361487d.f8138m.f218953d instanceof e6.c) {
            o2.a(this.f361487d.f8137i, null, 1, null);
        }
    }
}
