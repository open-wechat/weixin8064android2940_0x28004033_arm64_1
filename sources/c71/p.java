package c71;

import android.graphics.Bitmap;

/* loaded from: classes14.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f19961d;

    /* renamed from: e */
    public final /* synthetic */ q f19962e;

    public p(q qVar, Bitmap bitmap) {
        this.f19962e = qVar;
        this.f19961d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f19961d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f19962e.f19964e.f78629t.setImageBitmap(bitmap);
    }
}
