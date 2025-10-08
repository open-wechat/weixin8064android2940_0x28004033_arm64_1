package mf5;

import al4.g;
import android.graphics.Bitmap;
import ho3.j;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f304845a;

    /* renamed from: b, reason: collision with root package name */
    public static j f304846b;

    /* renamed from: c, reason: collision with root package name */
    public static g f304847c;

    public static byte[] a(Bitmap bitmap) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            byte[] bArr = new byte[(bArrArray.length / 4) * 3];
            for (int i16 = 0; i16 < bArrArray.length / 4; i16++) {
                int i17 = i16 * 3;
                int i18 = i16 * 4;
                bArr[i17] = bArrArray[i18];
                bArr[i17 + 1] = bArrArray[i18 + 1];
                bArr[i17 + 2] = bArrArray[i18 + 2];
            }
            return bArr;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
