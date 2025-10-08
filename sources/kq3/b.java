package kq3;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f293628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f293629e;

    public b(d dVar, Bitmap bitmap) {
        this.f293629e = dVar;
        this.f293628d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f293629e.f293636g.setImageBitmap(this.f293628d);
    }
}
