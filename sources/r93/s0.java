package r93;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c93.d f343626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f343627e;

    public s0(c93.d dVar, Bitmap bitmap) {
        this.f343626d = dVar;
        this.f343627e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c93.d dVar = this.f343626d;
        if (dVar != null) {
            c93.d.d(dVar, this.f343627e, false, 0, 6, null);
        }
    }
}
