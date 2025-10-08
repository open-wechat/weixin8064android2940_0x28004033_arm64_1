package w3;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes11.dex */
public abstract class p {
    public final void a(final int i16, Handler handler) {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new Runnable() { // from class: w3.p$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f388724d.c(i16);
            }
        });
    }

    public final void b(final Typeface typeface, Handler handler) {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new Runnable() { // from class: w3.p$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f388722d.d(typeface);
            }
        });
    }

    public abstract void c(int i16);

    public abstract void d(Typeface typeface);
}
