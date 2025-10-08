package ma3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import yt0.f;

/* loaded from: classes8.dex */
public class b implements IDataSource {

    /* renamed from: d, reason: collision with root package name */
    public final f f303705d;

    public b(f fVar) {
        this.f303705d = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Logger.i("MicroMsg.Audio.InputStreamDataSource", "close");
        f fVar = this.f303705d;
        if (fVar != null) {
            fVar.close();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        f fVar = this.f303705d;
        if (fVar == null) {
            Logger.e("MicroMsg.Audio.InputStreamDataSource", "[getAudioType] unsupport");
            return AudioFormat.AudioType.UNSUPPORT;
        }
        Logger.i("MicroMsg.Audio.InputStreamDataSource", "getAudioType:" + ((x91.c) fVar).a());
        int iA = ((x91.c) fVar).a();
        if (iA == 0) {
            return AudioFormat.AudioType.UNSUPPORT;
        }
        if (iA == 1) {
            return AudioFormat.AudioType.AAC;
        }
        if (iA == 2) {
            return AudioFormat.AudioType.MP3;
        }
        if (iA == 3) {
            return AudioFormat.AudioType.WAV;
        }
        if (iA == 4) {
            return AudioFormat.AudioType.OGG;
        }
        Logger.e("MicroMsg.Audio.InputStreamDataSource", "[getAudioType] unsupport");
        return AudioFormat.AudioType.UNSUPPORT;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        f fVar = this.f303705d;
        if (fVar != null) {
            return fVar.getSize();
        }
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        Logger.i("MicroMsg.Audio.InputStreamDataSource", "open");
        f fVar = this.f303705d;
        if (fVar != null) {
            x91.c cVar = (x91.c) fVar;
            cVar.getClass();
            m2.j("MicroMsg.WxaAudioDataSource", "open", null);
            if (cVar.f421577f == null) {
                cVar.f421577f = cVar.b(cVar.f421575d, cVar.f421576e);
            }
            cVar.f421578g = 0L;
            ue.a aVar = cVar.f421577f;
            if (aVar != null) {
                aVar.b(0);
            }
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        f fVar = this.f303705d;
        if (fVar != null) {
            return fVar.readAt(j16, bArr, i16, i17);
        }
        Logger.e("MicroMsg.Audio.InputStreamDataSource", "[readAt]audioDataSource is null");
        return -1;
    }
}
