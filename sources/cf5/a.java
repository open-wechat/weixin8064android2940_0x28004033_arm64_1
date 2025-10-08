package cf5;

import com.tencent.mapsdk.internal.rv;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

/* loaded from: classes11.dex */
public class a extends DeflaterOutputStream {

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f23484v = new byte[0];

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f23485w = {0};

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f23486d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f23487e;

    /* renamed from: f, reason: collision with root package name */
    public final int f23488f;

    /* renamed from: g, reason: collision with root package name */
    public final int f23489g;

    /* renamed from: h, reason: collision with root package name */
    public ByteArrayOutputStream f23490h;

    /* renamed from: i, reason: collision with root package name */
    public ZipEntry f23491i;

    /* renamed from: m, reason: collision with root package name */
    public final CRC32 f23492m;

    /* renamed from: n, reason: collision with root package name */
    public long f23493n;

    /* renamed from: o, reason: collision with root package name */
    public int f23494o;

    /* renamed from: p, reason: collision with root package name */
    public int f23495p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f23496q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f23497r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f23498s;

    /* renamed from: t, reason: collision with root package name */
    public final int f23499t;

    /* renamed from: u, reason: collision with root package name */
    public int f23500u;

    public a(OutputStream outputStream) {
        super(outputStream, new Deflater(-1, true));
        this.f23486d = f23484v;
        this.f23487e = new HashSet();
        this.f23488f = 8;
        this.f23489g = -1;
        this.f23490h = new ByteArrayOutputStream();
        this.f23492m = new CRC32();
        this.f23493n = 0L;
        this.f23494o = 0;
        this.f23497r = false;
        this.f23498s = false;
        this.f23500u = 0;
        this.f23499t = 4;
    }

    public void a() throws IOException {
        int i16;
        int i17;
        if (this.f23498s) {
            throw new IOException("Stream is closed");
        }
        ZipEntry zipEntry = this.f23491i;
        if (zipEntry == null) {
            return;
        }
        if (zipEntry.getMethod() == 8) {
            super.finish();
        }
        int method = this.f23491i.getMethod();
        CRC32 crc32 = this.f23492m;
        if (method == 0) {
            if (crc32.getValue() != this.f23491i.getCrc()) {
                throw new ZipException("CRC mismatch");
            }
            if (this.f23491i.getSize() != this.f23493n) {
                throw new ZipException("Size mismatch");
            }
        }
        if (this.f23491i.getMethod() != 0) {
            c(((DeflaterOutputStream) this).out, 134695760L);
            this.f23491i.setCrc(crc32.getValue());
            c(((DeflaterOutputStream) this).out, this.f23491i.getCrc());
            this.f23491i.setCompressedSize(((DeflaterOutputStream) this).def.getTotalOut());
            c(((DeflaterOutputStream) this).out, this.f23491i.getCompressedSize());
            this.f23491i.setSize(((DeflaterOutputStream) this).def.getTotalIn());
            c(((DeflaterOutputStream) this).out, this.f23491i.getSize());
            i16 = 46;
        } else {
            i16 = 30;
        }
        int i18 = this.f23491i.getMethod() == 0 ? 0 : 8;
        c(this.f23490h, 33639248L);
        f(this.f23490h, 20);
        f(this.f23490h, 20);
        f(this.f23490h, i18 | 2048);
        f(this.f23490h, this.f23491i.getMethod());
        f(this.f23490h, 0);
        f(this.f23490h, 33);
        c(this.f23490h, crc32.getValue());
        if (this.f23491i.getMethod() == 8) {
            ByteArrayOutputStream byteArrayOutputStream = this.f23490h;
            long totalOut = ((DeflaterOutputStream) this).def.getTotalOut();
            c(byteArrayOutputStream, totalOut);
            i17 = (int) (i16 + totalOut);
            c(this.f23490h, ((DeflaterOutputStream) this).def.getTotalIn());
        } else {
            ByteArrayOutputStream byteArrayOutputStream2 = this.f23490h;
            long j16 = this.f23493n;
            c(byteArrayOutputStream2, j16);
            i17 = (int) (i16 + j16);
            c(this.f23490h, this.f23493n);
        }
        ByteArrayOutputStream byteArrayOutputStream3 = this.f23490h;
        int i19 = this.f23495p;
        f(byteArrayOutputStream3, i19);
        int i26 = i17 + i19;
        if (this.f23491i.getExtra() != null) {
            ByteArrayOutputStream byteArrayOutputStream4 = this.f23490h;
            int length = this.f23491i.getExtra().length;
            f(byteArrayOutputStream4, length);
            i26 += length;
        } else {
            f(this.f23490h, 0);
        }
        String comment = this.f23491i.getComment();
        byte[] bytes = f23484v;
        if (comment != null) {
            bytes = comment.getBytes(Charset.forName(rv.f32703b));
        }
        f(this.f23490h, bytes.length);
        f(this.f23490h, 0);
        f(this.f23490h, 0);
        c(this.f23490h, 0L);
        c(this.f23490h, this.f23494o);
        this.f23490h.write(this.f23496q);
        this.f23496q = null;
        if (this.f23491i.getExtra() != null) {
            this.f23490h.write(this.f23491i.getExtra());
        }
        this.f23494o += i26 + this.f23500u;
        this.f23500u = 0;
        if (bytes.length > 0) {
            this.f23490h.write(bytes);
        }
        this.f23491i = null;
        crc32.reset();
        this.f23493n = 0L;
        ((DeflaterOutputStream) this).def.reset();
    }

    public void b(ZipEntry zipEntry) throws IOException {
        int i16;
        if (this.f23491i != null) {
            a();
        }
        int method = zipEntry.getMethod();
        if (method == -1) {
            method = this.f23488f;
        }
        if (method == 0) {
            if (zipEntry.getCompressedSize() == -1) {
                zipEntry.setCompressedSize(zipEntry.getSize());
            } else if (zipEntry.getSize() == -1) {
                zipEntry.setSize(zipEntry.getCompressedSize());
            }
            if (zipEntry.getCrc() == -1) {
                throw new ZipException("STORED entry missing CRC");
            }
            if (zipEntry.getSize() == -1) {
                throw new ZipException("STORED entry missing size");
            }
            if (zipEntry.getSize() != zipEntry.getCompressedSize()) {
                throw new ZipException("STORED entry size/compressed size mismatch");
            }
        }
        if (this.f23498s) {
            throw new IOException("Stream is closed");
        }
        HashSet hashSet = this.f23487e;
        if (hashSet.contains(zipEntry.getName())) {
            throw new ZipException("Entry already exists: " + zipEntry.getName());
        }
        if (hashSet.size() == 65535) {
            throw new ZipException("Too many entries for the zip file format's 16-bit entry count");
        }
        byte[] bytes = zipEntry.getName().getBytes(Charset.forName(rv.f32703b));
        this.f23496q = bytes;
        int length = bytes.length;
        this.f23495p = length;
        if (length > 65535) {
            throw new IllegalArgumentException("Name too long: " + this.f23495p + " UTF-8 bytes");
        }
        ((DeflaterOutputStream) this).def.setLevel(this.f23489g);
        zipEntry.setMethod(method);
        this.f23491i = zipEntry;
        hashSet.add(zipEntry.getName());
        int i17 = method == 0 ? 0 : 8;
        c(((DeflaterOutputStream) this).out, 67324752L);
        f(((DeflaterOutputStream) this).out, 20);
        f(((DeflaterOutputStream) this).out, i17 | 2048);
        f(((DeflaterOutputStream) this).out, method);
        if (this.f23491i.getTime() == -1) {
            this.f23491i.setTime(System.currentTimeMillis());
        }
        f(((DeflaterOutputStream) this).out, 0);
        f(((DeflaterOutputStream) this).out, 33);
        if (method == 0) {
            c(((DeflaterOutputStream) this).out, this.f23491i.getCrc());
            c(((DeflaterOutputStream) this).out, this.f23491i.getSize());
            c(((DeflaterOutputStream) this).out, this.f23491i.getSize());
        } else {
            c(((DeflaterOutputStream) this).out, 0L);
            c(((DeflaterOutputStream) this).out, 0L);
            c(((DeflaterOutputStream) this).out, 0L);
        }
        f(((DeflaterOutputStream) this).out, this.f23495p);
        this.f23500u = (this.f23491i.getMethod() != 0 || (i16 = this.f23499t) == 0) ? 0 : (i16 - ((((this.f23494o + 30) + this.f23495p) + (this.f23491i.getExtra() != null ? this.f23491i.getExtra().length : 0)) % i16)) % i16;
        if (this.f23491i.getExtra() != null) {
            f(((DeflaterOutputStream) this).out, this.f23491i.getExtra().length + this.f23500u);
        } else {
            f(((DeflaterOutputStream) this).out, this.f23500u);
        }
        ((DeflaterOutputStream) this).out.write(this.f23496q);
        if (this.f23491i.getExtra() != null) {
            ((DeflaterOutputStream) this).out.write(this.f23491i.getExtra());
        }
        OutputStream outputStream = ((DeflaterOutputStream) this).out;
        int i18 = this.f23500u;
        if (i18 <= 0) {
            return;
        }
        while (true) {
            int i19 = i18 - 1;
            if (i18 <= 0) {
                return;
            }
            outputStream.write(0);
            i18 = i19;
        }
    }

    public final long c(OutputStream outputStream, long j16) throws IOException {
        outputStream.write((int) (255 & j16));
        outputStream.write(((int) (j16 >> 8)) & 255);
        outputStream.write(((int) (j16 >> 16)) & 255);
        outputStream.write(((int) (j16 >> 24)) & 255);
        return j16;
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f23498s) {
            return;
        }
        finish();
        ((DeflaterOutputStream) this).def.end();
        ((DeflaterOutputStream) this).out.close();
        ((DeflaterOutputStream) this).out = null;
        this.f23498s = true;
    }

    public final int f(OutputStream outputStream, int i16) throws IOException {
        if (i16 <= 65535) {
            outputStream.write(i16 & 255);
            outputStream.write((i16 >> 8) & 255);
            return i16;
        }
        throw new IllegalArgumentException("value " + i16 + " is too large for type 'short'.");
    }

    @Override // java.util.zip.DeflaterOutputStream
    public void finish() throws IOException {
        if (this.f23498s) {
            throw new IOException("Stream is closed");
        }
        if (this.f23497r) {
            return;
        }
        HashSet hashSet = this.f23487e;
        if (hashSet.isEmpty()) {
            throw new ZipException("No entries");
        }
        if (this.f23491i != null) {
            a();
        }
        int size = this.f23490h.size();
        c(this.f23490h, 101010256L);
        f(this.f23490h, 0);
        f(this.f23490h, 0);
        f(this.f23490h, hashSet.size());
        f(this.f23490h, hashSet.size());
        c(this.f23490h, size);
        c(this.f23490h, this.f23494o + this.f23500u);
        ByteArrayOutputStream byteArrayOutputStream = this.f23490h;
        byte[] bArr = this.f23486d;
        f(byteArrayOutputStream, bArr.length);
        if (bArr.length > 0) {
            this.f23490h.write(bArr);
        }
        this.f23490h.writeTo(((DeflaterOutputStream) this).out);
        this.f23490h = null;
        this.f23497r = true;
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i16) throws IOException {
        byte[] bArr = f23485w;
        bArr[0] = (byte) (i16 & 255);
        write(bArr, 0, 1);
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        int length = bArr.length;
        if ((i16 | i17) >= 0 && i16 <= length && length - i16 >= i17) {
            ZipEntry zipEntry = this.f23491i;
            if (zipEntry != null) {
                if (zipEntry.getMethod() == 0) {
                    ((DeflaterOutputStream) this).out.write(bArr, i16, i17);
                } else {
                    super.write(bArr, i16, i17);
                }
                this.f23492m.update(bArr, i16, i17);
                this.f23493n += i17;
                return;
            }
            throw new ZipException("No active entry");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + length + "; regionStart=" + i16 + "; regionLength=" + i17);
    }
}
