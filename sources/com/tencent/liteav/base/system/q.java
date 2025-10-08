package com.tencent.liteav.base.system;

import com.tencent.liteav.base.Log;
import com.tencent.mapsdk.internal.rv;
import java.security.MessageDigest;

/* loaded from: classes8.dex */
final class q {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f27947a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x01d8: MOVE (r3 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:86:0x01d8 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd A[LOOP:0: B:47:0x00b7->B:49:0x00bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec A[LOOP:1: B:51:0x00ea->B:52:0x00ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0167 A[Catch: all -> 0x019d, Exception -> 0x01a0, TryCatch #13 {Exception -> 0x01a0, all -> 0x019d, blocks: (B:57:0x0147, B:59:0x0167, B:60:0x016a, B:62:0x0188, B:63:0x018b), top: B:95:0x0147 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0188 A[Catch: all -> 0x019d, Exception -> 0x01a0, TryCatch #13 {Exception -> 0x01a0, all -> 0x019d, blocks: (B:57:0x0147, B:59:0x0167, B:60:0x016a, B:62:0x0188, B:63:0x018b), top: B:95:0x0147 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.base.system.q.a(java.lang.String):java.lang.String");
    }

    private static String b(String str) {
        if (str == null) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(rv.f32703b));
            char[] cArr = new char[bArrDigest.length << 1];
            int i16 = 0;
            for (byte b16 : bArrDigest) {
                int i17 = i16 + 1;
                char[] cArr2 = f27947a;
                cArr[i16] = cArr2[(b16 & 240) >>> 4];
                i16 = i17 + 1;
                cArr[i17] = cArr2[b16 & 15];
            }
            return new String(cArr);
        } catch (Exception e16) {
            Log.e("UUID", "stringToMd5 failed.", e16);
            return "";
        }
    }
}
