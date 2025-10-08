package iy0;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* loaded from: classes11.dex */
public class f implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final b f275069d;

    /* renamed from: e, reason: collision with root package name */
    public a f275070e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f275071f;

    public f(OutputStream outputStream, int i16) {
        new ArrayList();
        this.f275070e = new a(outputStream);
        b bVar = new b();
        this.f275069d = bVar;
        bVar.f275062c = true;
        this.f275071f = new byte[i16];
    }

    public long a(InputStream inputStream, e eVar) throws IOException {
        Inflater inflater;
        long j16 = this.f275070e.f275059d;
        if (eVar == e.COPY) {
            while (true) {
                int i16 = inputStream.read(this.f275071f);
                if (i16 < 0) {
                    break;
                }
                this.f275070e.write(this.f275071f, 0, i16);
            }
        } else if (eVar != e.UNCOPY) {
            boolean z16 = eVar == e.UNCOMPRESS_NOWRAP;
            b bVar = this.f275069d;
            if (z16 != bVar.f275060a) {
                Inflater inflater2 = bVar.f275061b;
                if (inflater2 != null) {
                    inflater2.end();
                    bVar.f275061b = null;
                }
                bVar.f275060a = z16;
            }
            a aVar = this.f275070e;
            Inflater inflater3 = bVar.f275061b;
            if (inflater3 == null) {
                inflater3 = new Inflater(bVar.f275060a);
                if (bVar.f275062c) {
                    bVar.f275061b = inflater3;
                }
            } else {
                inflater3.reset();
            }
            InflaterInputStream inflaterInputStream = new InflaterInputStream(inputStream, inflater3, 32768);
            byte[] bArr = new byte[32768];
            while (true) {
                int i17 = inflaterInputStream.read(bArr);
                if (i17 < 0) {
                    break;
                }
                aVar.write(bArr, 0, i17);
            }
            if (!bVar.f275062c && (inflater = bVar.f275061b) != null) {
                inflater.end();
                bVar.f275061b = null;
            }
        }
        this.f275070e.flush();
        return this.f275070e.f275059d - j16;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.f275069d;
        Inflater inflater = bVar.f275061b;
        if (inflater != null) {
            inflater.end();
            bVar.f275061b = null;
        }
        this.f275070e.close();
        this.f275071f = null;
        this.f275070e = null;
    }
}
