package fo;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.Closeable;
import java.io.InputStream;

/* loaded from: classes10.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static String a(Context context, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Closeable closeable;
        ?? r06 = 0;
        r06 = 0;
        if (uri == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        String type = contentResolver.getType(uri);
        m2.j("MicroMsg.GetVideoMetadata", "copyFileFromUri typeStr:" + type, null);
        if (TextUtils.isEmpty(type)) {
            return null;
        }
        String[] strArrSplit = type.split("/");
        String strReplaceAll = uri.getHost().replaceAll("\\.", "_");
        String strReplaceAll2 = uri.getPath().replaceAll("/", "_");
        String str = "." + strArrSplit[1];
        String str2 = "share_file_" + strReplaceAll + "_" + strArrSplit[0] + "_" + strReplaceAll2;
        if (!str2.endsWith(str)) {
            str2 = str2 + str;
        }
        m2.j("MicroMsg.GetVideoMetadata", "copyFileFromUri path:" + str2, null);
        r6 r6Var = new r6(vj0.b.G(), str2);
        if (!r6Var.r().m()) {
            r6Var.r().H();
        }
        ?? M = r6Var.m();
        if (M != 0) {
            r6Var.l();
        }
        try {
            try {
                r6Var.k();
                M = w6.I(r6Var);
                try {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    closeable = M;
                    if (inputStreamOpenInputStream != null) {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i16 = inputStreamOpenInputStream.read(bArr);
                                if (i16 <= 0) {
                                    String strO = r6Var.o();
                                    x8.v1(inputStreamOpenInputStream);
                                    x8.v1(M);
                                    return strO;
                                }
                                M.write(bArr, 0, i16);
                            }
                        } catch (Exception e16) {
                            e = e16;
                            m2.n("MicroMsg.GetVideoMetadata", e, "copy fail", new Object[0]);
                            closeable = M;
                            x8.v1(inputStreamOpenInputStream);
                            x8.v1(closeable);
                            return null;
                        }
                    }
                } catch (Exception e17) {
                    e = e17;
                    inputStreamOpenInputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    x8.v1(r06);
                    x8.v1(M);
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                inputStreamOpenInputStream = null;
                M = 0;
            } catch (Throwable th7) {
                th = th7;
                M = 0;
            }
            x8.v1(inputStreamOpenInputStream);
            x8.v1(closeable);
            return null;
        } catch (Throwable th8) {
            th = th8;
            r06 = contentResolver;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01fd A[PHI: r11
  0x01fd: PHI (r11v18 sn.g) = (r11v17 sn.g), (r11v20 sn.g) binds: [B:239:0x01fb, B:234:0x01eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x021d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0440 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0441 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static fo.a b(android.content.Context r32, android.content.Intent r33, int r34) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fo.b.b(android.content.Context, android.content.Intent, int):fo.a");
    }
}
