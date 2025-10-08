package hm5;

import em5.b;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends b {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f263377g = 0;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f263378e;

    /* renamed from: f, reason: collision with root package name */
    public final Inflater f263379f;

    public a(InputStream inputStream) {
        Inflater inflater = new Inflater(false);
        this.f263379f = inflater;
        this.f263378e = new InflaterInputStream(new g(inputStream), inflater);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f263378e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Inflater inflater = this.f263379f;
        try {
            this.f263378e.close();
        } finally {
            inflater.end();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i16 = this.f263378e.read();
        a(i16 == -1 ? 0 : 1);
        return i16;
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return h.b(this.f263378e, j16);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        int i18 = this.f263378e.read(bArr, i16, i17);
        a(i18);
        return i18;
    }
}
