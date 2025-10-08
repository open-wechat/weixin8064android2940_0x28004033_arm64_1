package fo;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.ParcelFileDescriptor;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.stubs.logger.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final MediaExtractor f232252a = new MediaExtractor();

    public boolean a() {
        return this.f232252a.advance();
    }

    public long b() {
        return this.f232252a.getSampleTime();
    }

    public int c() {
        return this.f232252a.getSampleTrackIndex();
    }

    public final int d() {
        return this.f232252a.getTrackCount();
    }

    public MediaFormat e(int i16) {
        return this.f232252a.getTrackFormat(i16);
    }

    public int f(ByteBuffer byteBuffer, int i16) {
        return this.f232252a.readSampleData(byteBuffer, i16);
    }

    public final void g() {
        this.f232252a.release();
    }

    public void h(long j16, int i16) {
        this.f232252a.seekTo(j16, i16);
    }

    public void i(int i16) {
        this.f232252a.selectTrack(i16);
    }

    public final void j(FileDescriptor fileDescriptor, long j16, long j17) throws IOException {
        this.f232252a.setDataSource(fileDescriptor, j16, j17);
    }

    public final void k(String str) throws IOException {
        String strI = w6.i(str, false);
        MediaExtractor mediaExtractor = this.f232252a;
        if (strI != null) {
            try {
                mediaExtractor.setDataSource(str, null);
                return;
            } catch (IOException e16) {
                Log.w("MicroMsg.VFSMediaExtractor", "Cannot open by path: " + str + ", " + e16.getMessage());
            }
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorA = w6.A(z7.a(str), null, "r");
            try {
                mediaExtractor.setDataSource(parcelFileDescriptorA.getFileDescriptor());
                parcelFileDescriptorA.close();
            } finally {
            }
        } catch (IOException e17) {
            Log.w("MicroMsg.VFSMediaExtractor", "Cannot open by fd: " + str + ", " + e17.getMessage());
            mediaExtractor.setDataSource(str, null);
        }
    }
}
