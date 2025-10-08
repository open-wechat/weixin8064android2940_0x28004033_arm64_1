package x3;

import android.graphics.Path;

/* loaded from: classes12.dex */
public abstract class f {
    public static float[] a(float[] fArr, int i16, int i17) {
        if (i16 > i17) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i16 < 0 || i16 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i18 = i17 - i16;
        int iMin = Math.min(i18, length - i16);
        float[] fArr2 = new float[i18];
        System.arraycopy(fArr, i16, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        if (r16 == 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f A[PHI: r13
  0x008f: PHI (r13v3 int) = (r13v1 int), (r13v1 int), (r13v6 int) binds: [B:32:0x0078, B:35:0x007e, B:41:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095 A[Catch: NumberFormatException -> 0x00b6, LOOP:3: B:29:0x006c->B:47:0x0095, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00b6, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:47:0x0095, B:49:0x009b, B:52:0x00ab, B:54:0x00b0), top: B:69:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b A[Catch: NumberFormatException -> 0x00b6, TryCatch #0 {NumberFormatException -> 0x00b6, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:47:0x0095, B:49:0x009b, B:52:0x00ab, B:54:0x00b0), top: B:69:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab A[Catch: NumberFormatException -> 0x00b6, TryCatch #0 {NumberFormatException -> 0x00b6, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:47:0x0095, B:49:0x009b, B:52:0x00ab, B:54:0x00b0), top: B:69:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0094 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static x3.e[] b(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.f.b(java.lang.String):x3.e[]");
    }

    public static Path c(String str) {
        Path path = new Path();
        e[] eVarArrB = b(str);
        if (eVarArrB == null) {
            return null;
        }
        try {
            e.b(eVarArrB, path);
            return path;
        } catch (RuntimeException e16) {
            throw new RuntimeException("Error in parsing " + str, e16);
        }
    }
}
