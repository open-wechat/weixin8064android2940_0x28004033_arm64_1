package qg0;

import com.tencent.mm.sdk.platformtools.m2;
import eo.v;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.Deflater;

/* loaded from: classes11.dex */
public abstract class b {
    public static byte[] a(byte[] bArr) throws IOException {
        v vVar = new v();
        vVar.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            try {
                byte[] bArr2 = new byte[1024];
                while (!vVar.finished()) {
                    byteArrayOutputStream.write(bArr2, 0, vVar.inflate(bArr2));
                }
            } catch (Exception e16) {
                m2.n("Kara.ZipUtil", e16, "", new Object[0]);
            }
            vVar.end();
            return byteArrayOutputStream.toByteArray();
        } finally {
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] b(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Deflater deflater = new Deflater();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            deflater.setLevel(9);
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[1024];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            try {
                byteArrayOutputStream.close();
            } catch (IOException e16) {
                m2.n("Kara.ZipUtil", e16, "", new Object[0]);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream2 = byteArrayOutputStream;
            deflater.end();
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e17) {
                    m2.n("Kara.ZipUtil", e17, "", new Object[0]);
                }
            }
            throw th;
        }
    }
}
