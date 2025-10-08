package hp2;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f264275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264276e;

    public v(y yVar, Bitmap bitmap) {
        this.f264275d = yVar;
        this.f264276e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f264275d.n().setImageBitmap(this.f264276e);
    }
}
