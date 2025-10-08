package ok;

import android.media.MediaDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import java.io.IOException;

/* loaded from: classes13.dex */
public class k extends MediaDataSource {

    /* renamed from: d, reason: collision with root package name */
    public IDataSource f320314d;

    public k(IDataSource iDataSource) {
        this.f320314d = iDataSource;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IDataSource iDataSource = this.f320314d;
        if (iDataSource != null) {
            iDataSource.close();
            this.f320314d = null;
        }
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        IDataSource iDataSource = this.f320314d;
        if (iDataSource != null) {
            return iDataSource.getSize();
        }
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        IDataSource iDataSource = this.f320314d;
        if (iDataSource != null) {
            return iDataSource.readAt(j16, bArr, i16, i17);
        }
        return -1;
    }
}
