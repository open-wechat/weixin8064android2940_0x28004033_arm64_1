package wt0;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f417047d;

    /* renamed from: e */
    public final /* synthetic */ c0 f417048e;

    public x(c0 c0Var, Bitmap bitmap) {
        this.f417048e = c0Var;
        this.f417047d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f417048e.g(this.f417047d);
    }
}
