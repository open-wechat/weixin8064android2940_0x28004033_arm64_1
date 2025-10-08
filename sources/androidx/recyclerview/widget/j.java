package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class j implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f7780d = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f7780d.post(runnable);
    }
}
