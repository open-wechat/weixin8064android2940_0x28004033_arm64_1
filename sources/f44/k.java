package f44;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g44.b f225886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f225887e;

    public k(g44.b bVar, Bitmap bitmap) {
        this.f225886d = bVar;
        this.f225887e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f225886d.f236045e.setImageBitmap(this.f225887e);
    }
}
