package x83;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c93.d f421511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f421512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f421513f;

    public l(c93.d dVar, Bitmap bitmap, int i16) {
        this.f421511d = dVar;
        this.f421512e = bitmap;
        this.f421513f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c93.d dVar = this.f421511d;
        if (dVar != null) {
            dVar.c(this.f421512e, this.f421513f);
        }
    }
}
