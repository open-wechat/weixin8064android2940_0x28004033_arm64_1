package k65;

import android.graphics.Bitmap;
import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f286659d;

    /* renamed from: e */
    public final /* synthetic */ h f286660e;

    public g(h hVar, Bitmap bitmap) {
        this.f286660e = hVar;
        this.f286659d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        h hVar = this.f286660e;
        if (hVar.f286664r != -1 || (bitmap = this.f286659d) == null || bitmap.isRecycled()) {
            return;
        }
        GLES20.glActiveTexture(33987);
        hVar.f286664r = k.b(bitmap, -1, false);
    }
}
