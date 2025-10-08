package cf5;

import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.zip.ZipException;

/* loaded from: classes11.dex */
public class h implements Closeable {

    /* renamed from: d */
    public final String f23521d;

    /* renamed from: e */
    public final LinkedHashMap f23522e = new LinkedHashMap();

    /* renamed from: f */
    public File f23523f;

    /* renamed from: g */
    public RandomAccessFile f23524g;

    /* renamed from: h */
    public String f23525h;

    public h(File file, int i16) throws IOException {
        String path = file.getPath();
        this.f23521d = path;
        if (i16 != 1 && i16 != 5) {
            throw new IllegalArgumentException("Bad mode: " + i16);
        }
        if ((i16 & 4) != 0) {
            this.f23523f = file;
            file.deleteOnExit();
        } else {
            this.f23523f = null;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
        this.f23524g = randomAccessFile;
        long length = randomAccessFile.length() - 22;
        if (length < 0) {
            throw new ZipException("File too short to be a zip file: " + this.f23524g.length());
        }
        this.f23524g.seek(0L);
        if (Integer.reverseBytes(this.f23524g.readInt()) != 67324752) {
            throw new ZipException("Not a zip archive");
        }
        long j16 = length - 65536;
        long j17 = j16 >= 0 ? j16 : 0L;
        do {
            this.f23524g.seek(length);
            if (Integer.reverseBytes(this.f23524g.readInt()) == 101010256) {
                byte[] bArr = new byte[18];
                this.f23524g.readFully(bArr);
                c cVar = new c(bArr, 0, 18, ByteOrder.LITTLE_ENDIAN);
                int iB = cVar.b() & 65535;
                int iB2 = cVar.b() & 65535;
                int iB3 = cVar.b() & 65535;
                int iB4 = cVar.b() & 65535;
                cVar.f23504d += 4;
                long jA = cVar.a() & KeyboardMap.kValueMask;
                int iB5 = 65535 & cVar.b();
                if (iB3 != iB4 || iB != 0 || iB2 != 0) {
                    throw new ZipException("Spanned archives not supported");
                }
                if (iB5 > 0) {
                    byte[] bArr2 = new byte[iB5];
                    this.f23524g.readFully(bArr2);
                    this.f23525h = new String(bArr2, 0, iB5, d.f23505a);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new g(this.f23524g, jA), 4096);
                byte[] bArr3 = new byte[46];
                for (int i17 = 0; i17 < iB3; i17++) {
                    f fVar = new f(bArr3, bufferedInputStream, d.f23505a, false);
                    if (fVar.f23516p >= jA) {
                        throw new ZipException("Local file header offset is after central directory");
                    }
                    LinkedHashMap linkedHashMap = this.f23522e;
                    String str = fVar.f23507d;
                    if (linkedHashMap.put(str, fVar) != null) {
                        throw new ZipException("Duplicate entry name: " + str);
                    }
                }
                return;
            }
            length--;
        } while (length >= j17);
        throw new ZipException("End Of Central Directory signature not found");
    }

    public static void f(String str, long j16, String str2, long j17, String str3, int i16) throws ZipException {
        throw new ZipException("file name:" + str + ", file size" + j16 + ", entry name:" + str2 + ", entry localHeaderRelOffset:" + j17 + ", " + str3 + " signature not found; was " + Integer.toHexString(i16));
    }

    public final void a() {
        if (this.f23524g == null) {
            throw new IllegalStateException("Zip file closed");
        }
    }

    public f b(String str) {
        a();
        if (str == null) {
            throw new NullPointerException("entryName == null");
        }
        LinkedHashMap linkedHashMap = this.f23522e;
        f fVar = (f) linkedHashMap.get(str);
        return fVar == null ? (f) linkedHashMap.get(str.concat("/")) : fVar;
    }

    public InputStream c(f fVar) {
        g gVar;
        f fVarB = b(fVar.f23507d);
        if (fVarB == null) {
            return null;
        }
        RandomAccessFile randomAccessFile = this.f23524g;
        synchronized (randomAccessFile) {
            gVar = new g(randomAccessFile, fVarB.f23516p);
            DataInputStream dataInputStream = new DataInputStream(gVar);
            int iReverseBytes = Integer.reverseBytes(dataInputStream.readInt());
            if (iReverseBytes != 67324752) {
                f(this.f23521d, randomAccessFile.length(), fVarB.f23507d, fVarB.f23516p, "Local File Header", iReverseBytes);
                throw null;
            }
            dataInputStream.skipBytes(2);
            int iReverseBytes2 = Short.reverseBytes(dataInputStream.readShort()) & 65535;
            if ((iReverseBytes2 & 1) != 0) {
                throw new ZipException("Invalid General Purpose Bit Flag: " + iReverseBytes2);
            }
            dataInputStream.skipBytes(18);
            int iReverseBytes3 = Short.reverseBytes(dataInputStream.readShort()) & 65535;
            int iReverseBytes4 = Short.reverseBytes(dataInputStream.readShort()) & 65535;
            dataInputStream.close();
            gVar.skip(iReverseBytes3 + iReverseBytes4);
            if (fVarB.f23512i == 0) {
                gVar.f23519e = gVar.f23520f + fVarB.f23511h;
            } else {
                gVar.f23519e = gVar.f23520f + fVarB.f23510g;
            }
        }
        return gVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        RandomAccessFile randomAccessFile = this.f23524g;
        if (randomAccessFile != null) {
            synchronized (randomAccessFile) {
                this.f23524g = null;
                randomAccessFile.close();
            }
            File file = this.f23523f;
            if (file != null) {
                file.delete();
                this.f23523f = null;
            }
        }
    }
}
