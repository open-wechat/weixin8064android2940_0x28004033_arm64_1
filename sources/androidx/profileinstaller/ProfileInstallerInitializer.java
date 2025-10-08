package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import c5.k;
import c5.m;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k5.b;

/* loaded from: classes8.dex */
public class ProfileInstallerInitializer implements b {
    @Override // k5.b
    public Object c0(Context context) {
        final Context applicationContext = context.getApplicationContext();
        k.a(new Runnable() { // from class: c5.j$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f19587d.getClass();
                Handler handlerA = Build.VERSION.SDK_INT >= 28 ? l.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
                int iNextInt = new Random().nextInt(Math.max(1000, 1));
                final Context context2 = applicationContext;
                handlerA.postDelayed(new Runnable() { // from class: c5.j$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                        final Context context3 = context2;
                        threadPoolExecutor.execute(new Runnable() { // from class: c5.j$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                i.b(context3, new e$$a(), i.f19586a, false);
                            }
                        });
                    }
                }, iNextInt + 5000);
            }
        });
        return new m();
    }

    @Override // k5.b
    public List dependencies() {
        return Collections.emptyList();
    }
}
