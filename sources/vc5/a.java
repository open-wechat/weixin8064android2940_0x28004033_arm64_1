package vc5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DeflaterOutputStream;

/* loaded from: classes11.dex */
public abstract class a {
    public static byte[] a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        try {
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.finish();
                return byteArrayOutputStream.toByteArray();
            } finally {
                try {
                    byteArrayOutputStream.close();
                    deflaterOutputStream.close();
                } catch (IOException unused) {
                }
            }
        } catch (Exception e16) {
            g.d("CompressUtil", "deflater(), exception: " + e16);
            try {
                byteArrayOutputStream.close();
                deflaterOutputStream.close();
                return null;
            } catch (IOException unused2) {
                return null;
            }
        }
    }
}
