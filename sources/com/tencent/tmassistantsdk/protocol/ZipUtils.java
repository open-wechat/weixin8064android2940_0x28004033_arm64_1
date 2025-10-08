package com.tencent.tmassistantsdk.protocol;

import com.tencent.mm.sdk.platformtools.m2;
import eo.v;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;

/* loaded from: classes11.dex */
public class ZipUtils {
    private static final String TAG = "ZipUtils";

    public static byte[] unzip(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        v vVar = new v();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
                try {
                    byte[] bArr2 = new byte[1024];
                    vVar.setInput(bArr);
                    while (!vVar.finished()) {
                        byteArrayOutputStream.write(bArr2, 0, vVar.inflate(bArr2));
                    }
                    vVar.end();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused) {
                    }
                } catch (DataFormatException e16) {
                    e = e16;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    m2.n(TAG, e, "", new Object[0]);
                    vVar.end();
                    if (byteArrayOutputStream2 != null) {
                        try {
                            byteArrayOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    byteArrayOutputStream = byteArrayOutputStream2;
                    return byteArrayOutputStream.toByteArray();
                } catch (Throwable th6) {
                    th = th6;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    vVar.end();
                    if (byteArrayOutputStream2 != null) {
                        try {
                            byteArrayOutputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (DataFormatException e17) {
            e = e17;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] zip(byte[] bArr) throws Throwable {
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
                m2.n(TAG, e16, "", new Object[0]);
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
                    m2.n(TAG, e17, "", new Object[0]);
                }
            }
            throw th;
        }
    }
}
