package gk;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f247746d;

    public d(b bVar) {
        this.f247746d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f247746d;
        Bitmap bitmap = bVar.f247727g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.BaseArtist" + bVar.m(), "[recycleCacheBitmap]", null);
        bVar.f247727g.recycle();
    }
}
