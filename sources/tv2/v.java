package tv2;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yt2.l f367291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f367292e;

    public v(c0 c0Var, yt2.l lVar, b0 b0Var) {
        this.f367291d = lVar;
        this.f367292e = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f50.l lVar = (f50.l) bv4.n0.c(f50.l.class);
        String str = this.f367291d.f439445i;
        ((e50.i) lVar).getClass();
        Bitmap bitmapP = s63.d.p(str);
        if (bitmapP != null) {
            this.f367292e.f367225f.post(new u(this, bitmapP));
        }
    }
}
