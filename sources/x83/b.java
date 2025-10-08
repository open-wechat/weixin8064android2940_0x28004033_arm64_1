package x83;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f421478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f421479e;

    public b(o oVar, Bitmap bitmap) {
        this.f421478d = oVar;
        this.f421479e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c93.d dVar = this.f421478d.f421524e;
        if (dVar != null) {
            dVar.c(this.f421479e, 3);
        }
    }
}
