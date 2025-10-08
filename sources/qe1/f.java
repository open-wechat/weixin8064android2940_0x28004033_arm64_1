package qe1;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f336026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f336027e;

    public f(t tVar, ImageView imageView, Bitmap bitmap) {
        this.f336026d = imageView;
        this.f336027e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f336026d.setImageBitmap(this.f336027e);
    }
}
