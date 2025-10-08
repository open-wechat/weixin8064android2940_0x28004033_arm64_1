package lu2;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f300606d;

    /* renamed from: e */
    public final /* synthetic */ b f300607e;

    public a(b bVar, Bitmap bitmap) {
        this.f300607e = bVar;
        this.f300606d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f300606d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        b bVar = this.f300607e;
        bVar.f300611b.Z.setTag(bVar.f300610a.bg_pic_url);
        bVar.f300611b.Z.setImageBitmap(bitmap);
    }
}
