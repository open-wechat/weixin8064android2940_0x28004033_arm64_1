package com.tencent.mm.memory;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class p extends o {
    @Override // com.tencent.mm.memory.o
    public Bitmap b(String str, BitmapFactory.Options options) throws Throwable {
        InputStream inputStreamF;
        InputStream inputStream = null;
        try {
            inputStreamF = w6.F(str);
        } catch (Exception e16) {
            e = e16;
            inputStreamF = null;
        } catch (Throwable th6) {
            th = th6;
            x8.v1(inputStream);
            throw th;
        }
        try {
            try {
                Bitmap bitmapH = h(inputStreamF, null, options);
                x8.v1(inputStreamF);
                return bitmapH;
            } catch (Throwable th7) {
                th = th7;
                inputStream = inputStreamF;
                x8.v1(inputStream);
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            m2.e("MicroMsg.PurgeableBitmapFactory", "decode error: %s", e.getMessage());
            x8.v1(inputStreamF);
            return null;
        }
    }

    @Override // com.tencent.mm.memory.o
    public void d(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                m2.j("MicroMsg.PurgeableBitmapFactory", "bitmap recycle %s", bitmap.toString());
                bitmap.recycle();
            } catch (Exception e16) {
                m2.e("MicroMsg.PurgeableBitmapFactory", "recycle error: %s", e16.getMessage());
            }
        }
    }

    @Override // com.tencent.mm.memory.o
    public Bitmap e(String str, Rect rect, BitmapFactory.Options options) throws Throwable {
        InputStream inputStreamF;
        InputStream inputStream = null;
        try {
            inputStreamF = w6.F(str);
        } catch (Exception e16) {
            e = e16;
            inputStreamF = null;
        } catch (Throwable th6) {
            th = th6;
            x8.v1(inputStream);
            throw th;
        }
        try {
            try {
                Bitmap bitmapH = h(inputStreamF, rect, options);
                x8.v1(inputStreamF);
                return bitmapH;
            } catch (Throwable th7) {
                th = th7;
                inputStream = inputStreamF;
                x8.v1(inputStream);
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            m2.e("MicroMsg.PurgeableBitmapFactory", "decode error: %s", e.getMessage());
            x8.v1(inputStreamF);
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0058: MOVE (r0 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:29:0x0058 */
    public final Bitmap g(InputStream inputStream, Rect rect, BitmapFactory.Options options) throws Throwable {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3 = null;
        if (inputStream != null) {
            int iAvailable = -1;
            try {
                try {
                    iAvailable = inputStream.available();
                    i iVar = i.f64955d;
                    bArr = (byte[]) iVar.l(Integer.valueOf(iAvailable));
                    if (bArr == null) {
                        try {
                            bArr = new byte[iAvailable];
                        } catch (Exception e16) {
                            e = e16;
                            m2.e("MicroMsg.PurgeableBitmapFactory", "decodeByByteArray error: %s", e.getMessage());
                            x8.v1(inputStream);
                            if (iAvailable > 0 && bArr != null) {
                                i.f64955d.n(bArr);
                            }
                            return null;
                        }
                    }
                    inputStream.read(bArr);
                    Bitmap bitmapH = com.tencent.mm.graphics.e.h(rect == null ? com.tencent.mm.graphics.e.b(bArr, 0, iAvailable, options) : com.tencent.mm.graphics.i.b(bArr, 0, iAvailable, rect, options));
                    x8.v1(inputStream);
                    if (iAvailable > 0) {
                        iVar.n(bArr);
                    }
                    return bitmapH;
                } catch (Exception e17) {
                    e = e17;
                    bArr = null;
                } catch (Throwable th6) {
                    th = th6;
                    x8.v1(inputStream);
                    if (iAvailable > 0) {
                        i.f64955d.n(bArr3);
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                bArr3 = bArr2;
                x8.v1(inputStream);
                if (iAvailable > 0 && bArr3 != null) {
                    i.f64955d.n(bArr3);
                }
                throw th;
            }
        } else {
            x8.v1(inputStream);
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0055: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:27:0x0055 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap h(java.io.InputStream r5, android.graphics.Rect r6, android.graphics.BitmapFactory.Options r7) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            com.tencent.mm.memory.k r1 = com.tencent.mm.memory.k.f64956d     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            java.lang.Object r2 = r1.a()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            android.graphics.BitmapFactory$Options r7 = r4.i(r5, r7, r2)     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            boolean r3 = com.tencent.mm.sdk.platformtools.x.f182570a     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            boolean r3 = r5.markSupported()     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            if (r3 == 0) goto L16
            goto L2a
        L16:
            boolean r3 = r5 instanceof java.io.FileInputStream     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            if (r3 == 0) goto L24
            com.tencent.mm.sdk.platformtools.j1 r3 = new com.tencent.mm.sdk.platformtools.j1     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            r3.<init>(r5)     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            goto L29
        L22:
            r5 = move-exception
            goto L3b
        L24:
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            r3.<init>(r5)     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
        L29:
            r5 = r3
        L2a:
            r4.f(r5)     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            android.graphics.Bitmap r5 = r4.g(r5, r6, r7)     // Catch: java.lang.Exception -> L22 java.lang.Throwable -> L54
            if (r2 == 0) goto L36
            r1.b(r2)
        L36:
            return r5
        L37:
            r5 = move-exception
            goto L56
        L39:
            r5 = move-exception
            r2 = r0
        L3b:
            java.lang.String r6 = "MicroMsg.PurgeableBitmapFactory"
            java.lang.String r7 = "error decode bitmap %s"
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L54
            r3 = 0
            r1[r3] = r5     // Catch: java.lang.Throwable -> L54
            com.tencent.mm.sdk.platformtools.m2.e(r6, r7, r1)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L53
            com.tencent.mm.memory.k r5 = com.tencent.mm.memory.k.f64956d
            r5.b(r2)
        L53:
            return r0
        L54:
            r5 = move-exception
            r0 = r2
        L56:
            if (r0 == 0) goto L5d
            com.tencent.mm.memory.k r6 = com.tencent.mm.memory.k.f64956d
            r6.b(r0)
        L5d:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.memory.p.h(java.io.InputStream, android.graphics.Rect, android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    public final BitmapFactory.Options i(InputStream inputStream, BitmapFactory.Options options, ByteBuffer byteBuffer) {
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        if (byteBuffer != null) {
            options.inTempStorage = byteBuffer.array();
        }
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.g(inputStream, null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException("cannot get the bitmap size!");
        }
        m2.j("MicroMsg.PurgeableBitmapFactory", "mimetype: %s", options.outMimeType);
        options.inDither = true;
        options.inMutable = true;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inJustDecodeBounds = false;
        return options;
    }
}
