package androidx.exifinterface.media;

import android.media.MediaDataSource;
import java.io.IOException;

/* loaded from: classes11.dex */
public class a extends MediaDataSource {

    /* renamed from: d, reason: collision with root package name */
    public long f6850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f6851e;

    public a(ExifInterface exifInterface, f fVar) {
        this.f6851e = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        if (i17 == 0) {
            return 0;
        }
        if (j16 < 0) {
            return -1;
        }
        try {
            long j17 = this.f6850d;
            f fVar = this.f6851e;
            if (j17 != j16) {
                if (j17 >= 0 && j16 >= j17 + fVar.available()) {
                    return -1;
                }
                fVar.b(j16);
                this.f6850d = j16;
            }
            if (i17 > fVar.available()) {
                i17 = fVar.available();
            }
            int i18 = fVar.read(bArr, i16, i17);
            if (i18 >= 0) {
                this.f6850d += i18;
                return i18;
            }
        } catch (IOException unused) {
        }
        this.f6850d = -1L;
        return -1;
    }
}
