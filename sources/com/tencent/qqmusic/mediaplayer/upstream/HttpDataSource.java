package com.tencent.qqmusic.mediaplayer.upstream;

import android.net.Uri;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.formatdetector.FormatDetector;
import com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection;
import com.tencent.qqmusic.mediaplayer.network.IMediaHTTPService;
import java.net.URL;
import java.util.Map;

/* loaded from: classes13.dex */
public class HttpDataSource implements IDataSource {
    private final Map<String, String> headers;
    private IMediaHTTPConnection mediaHTTPConnection;
    private final IMediaHTTPService service;
    private final Uri uri;

    public HttpDataSource(Uri uri, Map<String, String> map, IMediaHTTPService iMediaHTTPService) {
        this.uri = uri;
        this.headers = map;
        this.service = iMediaHTTPService;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IMediaHTTPConnection iMediaHTTPConnection = this.mediaHTTPConnection;
        if (iMediaHTTPConnection != null) {
            iMediaHTTPConnection.disconnect();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        return FormatDetector.getAudioFormat((IDataSource) this, false);
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        return this.mediaHTTPConnection.getSize();
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        IMediaHTTPConnection iMediaHTTPConnectionMakeHTTPConnection = this.service.makeHTTPConnection();
        this.mediaHTTPConnection = iMediaHTTPConnectionMakeHTTPConnection;
        iMediaHTTPConnectionMakeHTTPConnection.connect(new URL(this.uri.toString()), this.headers);
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        int i18 = 0;
        do {
            int i19 = i16 + i18;
            int at5 = this.mediaHTTPConnection.readAt(i18 + j16, bArr, i19, i17 - i19);
            if (at5 < 0) {
                return at5;
            }
            if (at5 == 0) {
                break;
            }
            i18 += at5;
        } while (i18 < i17);
        return i18;
    }
}
