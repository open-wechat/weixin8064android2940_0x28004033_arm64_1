package aw2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f10120d;

    /* renamed from: e */
    public final /* synthetic */ q f10121e;

    public p(q qVar, Bitmap bitmap) {
        this.f10121e = qVar;
        this.f10120d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView = this.f10121e.f10124c;
        if (imageView != null) {
            imageView.setImageBitmap(this.f10120d);
        }
    }
}
