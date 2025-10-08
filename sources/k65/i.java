package k65;

import android.graphics.Bitmap;
import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f286666d;

    /* renamed from: e */
    public final /* synthetic */ j f286667e;

    public i(j jVar, Bitmap bitmap) {
        this.f286667e = jVar;
        this.f286666d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        j jVar = this.f286667e;
        if (jVar.f286670m != -1 || (bitmap = this.f286666d) == null || bitmap.isRecycled()) {
            return;
        }
        GLES20.glActiveTexture(33986);
        jVar.f286670m = k.b(bitmap, -1, false);
    }
}
