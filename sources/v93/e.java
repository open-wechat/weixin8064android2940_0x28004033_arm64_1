package v93;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class e extends tk.b {

    /* renamed from: a, reason: collision with root package name */
    public final IMediaHTTPConnection f380385a;

    /* renamed from: b, reason: collision with root package name */
    public final yt0.b f380386b;

    public e(IMediaHTTPConnection iMediaHTTPConnection, yt0.b bVar) {
        this.f380385a = iMediaHTTPConnection;
        this.f380386b = bVar;
    }

    @Override // tk.c
    public yt0.b a() {
        return this.f380386b;
    }

    @Override // tk.c
    public String b() {
        IMediaHTTPConnection iMediaHTTPConnection = this.f380385a;
        if (iMediaHTTPConnection != null) {
            return iMediaHTTPConnection.getMIMEType();
        }
        return null;
    }

    @Override // tk.c
    public void connect() {
        URL url;
        IMediaHTTPConnection iMediaHTTPConnection = this.f380385a;
        if (iMediaHTTPConnection != null) {
            try {
                url = new URL(this.f380386b.f439314b);
            } catch (Exception e16) {
                m2.n("MicroMsg.Audio.AudioHttpDownloadSource", e16, "connect", new Object[0]);
                url = null;
            }
            iMediaHTTPConnection.connect(url, new HashMap());
        }
    }

    @Override // tk.c
    public void disconnect() {
        IMediaHTTPConnection iMediaHTTPConnection = this.f380385a;
        if (iMediaHTTPConnection != null) {
            iMediaHTTPConnection.disconnect();
        }
    }

    @Override // tk.c
    public long getSize() {
        IMediaHTTPConnection iMediaHTTPConnection = this.f380385a;
        if (iMediaHTTPConnection != null) {
            return iMediaHTTPConnection.getSize();
        }
        return -1L;
    }

    @Override // tk.c
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        IMediaHTTPConnection iMediaHTTPConnection = this.f380385a;
        if (iMediaHTTPConnection != null) {
            return iMediaHTTPConnection.readAt(j16, bArr, i16, i17);
        }
        return -1;
    }
}
