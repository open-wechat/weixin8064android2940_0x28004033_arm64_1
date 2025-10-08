package na3;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Map;
import y93.h;
import y93.i;

/* loaded from: classes9.dex */
public class a implements IMediaHTTPConnection {

    /* renamed from: a, reason: collision with root package name */
    public y93.a f309554a;

    /* renamed from: b, reason: collision with root package name */
    public long f309555b = -1;

    /* renamed from: c, reason: collision with root package name */
    public URL f309556c = null;

    /* renamed from: d, reason: collision with root package name */
    public URL f309557d = null;

    /* renamed from: e, reason: collision with root package name */
    public Map f309558e = null;

    /* renamed from: f, reason: collision with root package name */
    public HttpURLConnection f309559f = null;

    /* renamed from: g, reason: collision with root package name */
    public long f309560g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f309561h = "";

    /* renamed from: i, reason: collision with root package name */
    public InputStream f309562i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f309563j = true;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f309564k = new byte[1];

    /* renamed from: l, reason: collision with root package name */
    public final Map f309565l;

    public a(Map map) {
        this.f309565l = map;
    }

    public String a() {
        return this.f309557d.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na3.a.b(long):void");
    }

    public final void c() throws IOException {
        InputStream inputStream = this.f309562i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e16) {
                m2.n("MicroMsg.Music.MMMediaHTTPConnection", e16, "teardownConnection", new Object[0]);
            }
            this.f309562i = null;
        }
        HttpURLConnection httpURLConnection = this.f309559f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e17) {
                m2.e("MicroMsg.Music.MMMediaHTTPConnection", e17.getMessage(), null);
            }
            this.f309559f.disconnect();
            this.f309559f = null;
            this.f309555b = -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    @Override // com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean connect(java.net.URL r20, java.util.Map r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na3.a.connect(java.net.URL, java.util.Map):boolean");
    }

    @Override // com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection
    public void disconnect() throws IOException {
        Logger.i("MicroMsg.Music.MMMediaHTTPConnection", "disconnect");
        c();
        this.f309558e = null;
        this.f309556c = null;
        y93.a aVar = this.f309554a;
        if (aVar != null) {
            aVar.b();
            aVar.f433231b.d();
            i iVar = aVar.f433232c;
            synchronized (iVar) {
                Logger.i("MicroMsg.Music.PieceFileCache", "close");
                RandomAccessFile randomAccessFile = iVar.f433260a;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e16) {
                        Logger.e("MicroMsg.Music.PieceFileCache", "close RandomAccessFile error ", "" + e16.getMessage());
                    }
                }
            }
            aVar.f433230a = null;
            m2.j("MicroMsg.Music.FileBytesCacheMgr", "detach()", null);
            this.f309554a = null;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection
    public String getMIMEType() {
        String contentType;
        if (!TextUtils.isEmpty(this.f309561h)) {
            Logger.i("MicroMsg.Music.MMMediaHTTPConnection", "getMIMEType mimeType:" + this.f309561h);
            return this.f309561h;
        }
        String strA = a();
        u2 u2Var = h.f433256f;
        String str = u2Var.k(strA) ? (String) u2Var.get(strA) : null;
        if (!TextUtils.isEmpty(str)) {
            this.f309561h = str;
            return str;
        }
        if (this.f309559f == null) {
            try {
                System.currentTimeMillis();
                b(0L);
                contentType = this.f309559f.getContentType();
                System.currentTimeMillis();
            } catch (IOException e16) {
                Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "getMIMEType exception:%s", "" + e16);
                contentType = "";
            }
        } else {
            System.currentTimeMillis();
            contentType = this.f309559f.getContentType();
            Logger.i("MicroMsg.Music.MMMediaHTTPConnection", "getMIMEType mimeType:" + contentType);
            System.currentTimeMillis();
        }
        this.f309561h = contentType;
        if (!TextUtils.isEmpty(contentType)) {
            return contentType;
        }
        String strC = h.c(a());
        this.f309561h = strC;
        return !TextUtils.isEmpty(strC) ? strC : "application/octet-stream";
    }

    @Override // com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection
    public long getSize() {
        long j16 = this.f309560g;
        if (j16 > 0) {
            return j16;
        }
        String strA = a();
        u2 u2Var = h.f433255e;
        if ((u2Var.k(strA) ? ((Long) u2Var.get(strA)).longValue() : -1L) > 0) {
            String strA2 = a();
            long jLongValue = u2Var.k(strA2) ? ((Long) u2Var.get(strA2)).longValue() : -1L;
            this.f309560g = jLongValue;
            return jLongValue;
        }
        if (this.f309559f == null) {
            try {
                System.currentTimeMillis();
                b(0L);
                System.currentTimeMillis();
            } catch (IOException e16) {
                Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "getSize exception:%s", "" + e16);
                this.f309560g = -1L;
            }
        }
        long j17 = this.f309560g;
        if (j17 > 0) {
            return j17;
        }
        if (i.c(a()) <= 0) {
            return -1L;
        }
        long jC = i.c(a());
        this.f309560g = jC;
        return jC;
    }

    @Override // com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection
    public String getUri() {
        return this.f309556c.toString();
    }

    @Override // com.tencent.qqmusic.mediaplayer.network.IMediaHTTPConnection
    public int readAt(long j16, byte[] bArr, int i16, int i17) throws IOException {
        y93.a aVar;
        int iF;
        if (i17 > this.f309564k.length) {
            this.f309564k = new byte[i17];
        }
        byte[] bArr2 = this.f309564k;
        int i18 = 0;
        Arrays.fill(bArr2, 0, bArr2.length, (byte) 0);
        try {
            if (!h.d(this.f309557d.toString()) && (aVar = this.f309554a) != null && (iF = aVar.f(this.f309564k, (int) j16, i17)) > 0) {
                if (iF != i17) {
                    Logger.i("MicroMsg.Music.MMMediaHTTPConnection", "read from cache, n%d, size %d " + iF + "," + i17);
                }
                System.arraycopy(this.f309564k, 0, bArr, i16, iF);
                return iF;
            }
            long j17 = this.f309560g;
            if (j17 > 0 && j16 >= j17 && i17 > 0) {
                m2.e("MicroMsg.Music.MMMediaHTTPConnection", "offset is illegal, mTotalSize:%d, offset:%d, size:%d", Long.valueOf(j17), Long.valueOf(j16), Integer.valueOf(i17));
                return 0;
            }
            Logger.d("MicroMsg.Music.MMMediaHTTPConnection", "read from network");
            if (j16 != this.f309555b) {
                b(j16);
            }
            int i19 = this.f309562i.read(this.f309564k, 0, i17);
            if (i19 != -1) {
                System.arraycopy(this.f309564k, 0, bArr, i16, i19);
                i18 = i19;
            }
            this.f309555b += i18;
            y93.a aVar2 = this.f309554a;
            if (aVar2 != null) {
                aVar2.h(this.f309564k, (int) j16, i18);
            }
            return i18;
        } catch (NoRouteToHostException e16) {
            Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "readAt " + j16 + " / " + i17 + " => " + e16);
            h.e(this.f309557d.toString(), 751);
            c();
            return -1010;
        } catch (ProtocolException e17) {
            Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "readAt " + j16 + " / " + i17 + " => " + e17);
            h.e(this.f309557d.toString(), 750);
            c();
            return -1010;
        } catch (UnknownServiceException e18) {
            Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "readAt " + j16 + " / " + i17 + " => " + e18);
            h.e(this.f309557d.toString(), 752);
            c();
            return -1010;
        } catch (IOException e19) {
            Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "readAt " + j16 + " / " + i17 + " => -1 " + e19);
            h.e(this.f309557d.toString(), 753);
            c();
            return -1;
        } catch (Exception e26) {
            Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "unknown exception " + e26);
            Logger.e("MicroMsg.Music.MMMediaHTTPConnection", "readAt " + j16 + " / " + i17 + " => -1");
            h.e(this.f309557d.toString(), s0.CTRL_INDEX);
            c();
            return -1;
        }
    }
}
