package dg1;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import rj.p;
import rj.u;

/* loaded from: classes11.dex */
public abstract class f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static void a(byte[] bArr, int i16, short s16, PByteArray pByteArray, int i17) throws Throwable {
        ?? r16 = 0;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byteArrayOutputStream2.write("GSMW".getBytes());
                        byteArrayOutputStream2.write(u.d(i16));
                        byteArrayOutputStream2.write(new byte[]{0, 1});
                        byte[] bArr2 = {(byte) ((s16 >> 8) & 255), (byte) (s16 & 255)};
                        byteArrayOutputStream2.write(bArr2);
                        if (s16 != 1 && s16 != 2) {
                            bArr = p.c(bArr, zf1.f.f444531h);
                        }
                        byteArrayOutputStream2.write(u.d(bArr.length + 20));
                        byteArrayOutputStream2.write(u.d(0));
                        byteArrayOutputStream2.write(bArr);
                        pByteArray.value = byteArrayOutputStream2.toByteArray();
                        if (i17 == 1) {
                            CRC32 crc32 = new CRC32();
                            crc32.update(pByteArray.value);
                            System.arraycopy(u.d((int) crc32.getValue()), 0, pByteArray.value, 16, 4);
                        }
                        byteArrayOutputStream2.reset();
                        byteArrayOutputStream2.close();
                        r16 = bArr2;
                    } catch (IOException e16) {
                        e = e16;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        m2.n("MicroMsg.BackupPacker", e, "BackupPacker pack err.", new Object[0]);
                        r16 = byteArrayOutputStream;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.reset();
                            byteArrayOutputStream.close();
                            r16 = byteArrayOutputStream;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r16 = byteArrayOutputStream2;
                        if (r16 != 0) {
                            try {
                                r16.reset();
                                r16.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e17) {
                    e = e17;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException unused2) {
        }
    }
}
