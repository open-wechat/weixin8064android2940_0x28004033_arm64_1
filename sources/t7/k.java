package t7;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class k implements IBitmap {
    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public void decodeInputStream(InputStream inputStream, ImageDecodeConfig imageDecodeConfig, v7.c cVar) throws IOException {
        if (inputStream == null) {
            throw new IOException("Null input stream");
        }
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public long getDecodeTime() {
        return 0L;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public BitmapType getType() {
        return BitmapType.Native;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public /* bridge */ /* synthetic */ Object provide() {
        return null;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public void recycle() {
    }
}
