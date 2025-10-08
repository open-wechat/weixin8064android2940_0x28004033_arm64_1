package t7;

import android.graphics.Bitmap;
import com.github.henryye.nativeiv.LegacyBitmap;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class g implements v7.b {
    public g(i iVar) {
    }

    @Override // v7.b
    public boolean a(InputStream inputStream, Bitmap.Config config, v7.c cVar) {
        return true;
    }

    @Override // v7.b
    public IBitmap b() {
        return new LegacyBitmap();
    }

    @Override // v7.b
    public void destroy() {
    }
}
