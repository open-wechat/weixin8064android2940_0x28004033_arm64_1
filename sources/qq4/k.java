package qq4;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f339123d;

    /* renamed from: e */
    public final /* synthetic */ l f339124e;

    public k(l lVar, Bitmap bitmap) {
        this.f339124e = lVar;
        this.f339123d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f339124e;
        lVar.f339125d.b(this.f339123d, lVar.f339126e);
    }
}
