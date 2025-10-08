package n71;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import h9.k;
import h9.m;
import h9.n;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final k f309196d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f309197e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f309198f;

    /* renamed from: g, reason: collision with root package name */
    public long f309199g;

    /* renamed from: h, reason: collision with root package name */
    public long f309200h;

    /* renamed from: i, reason: collision with root package name */
    public InputStream f309201i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f309202m;

    public b(k dataSource, Uri uri) {
        o.g(dataSource, "dataSource");
        o.g(uri, "uri");
        this.f309196d = dataSource;
        this.f309197e = uri;
        this.f309198f = new byte[1];
    }

    public final InputStream a() {
        InputStream inputStream = this.f309201i;
        long j16 = this.f309199g;
        long j17 = this.f309200h;
        if (inputStream != null) {
            return inputStream;
        }
        if (32768 <= j16) {
            m2.j("MicroMsg.AppBrand.RealInferContentTypeInputStream", "requireInputStream, reach max read length", null);
            return null;
        }
        if (j16 < j17) {
            m2.j("MicroMsg.AppBrand.RealInferContentTypeInputStream", "requireInputStream, end of file", null);
            return null;
        }
        this.f309200h = j16;
        m mVar = new m(this.f309196d, new n(this.f309197e, j16, 1024L, null));
        this.f309201i = mVar;
        this.f309200h += 1024;
        return mVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f309202m) {
            return;
        }
        InputStream inputStream = this.f309201i;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f309201i = null;
        this.f309199g = 0L;
        this.f309202m = true;
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f309198f;
        if (-1 == read(bArr)) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        j9.a.d(!this.f309202m);
        InputStream inputStreamA = a();
        if (inputStreamA == null) {
            return -1;
        }
        try {
            int i16 = inputStreamA.read(bArr);
            if (-1 == i16) {
                InputStream inputStream = this.f309201i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f309201i = null;
                return read(bArr);
            }
            this.f309199g += i16;
            return i16;
        } catch (IOException e16) {
            m2.j("MicroMsg.AppBrand.RealInferContentTypeInputStream", "read([B), fail since " + e16, null);
            throw e16;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        j9.a.d(!this.f309202m);
        InputStream inputStreamA = a();
        if (inputStreamA == null) {
            return -1;
        }
        try {
            int i18 = inputStreamA.read(bArr, i16, i17);
            if (-1 == i18) {
                InputStream inputStream = this.f309201i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f309201i = null;
                return read(bArr, i16, i17);
            }
            this.f309199g += i18;
            return i18;
        } catch (IOException e16) {
            m2.n("MicroMsg.AppBrand.RealInferContentTypeInputStream", e16, "read([BII), fail", new Object[0]);
            throw e16;
        }
    }
}
