package eo;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.File;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class i {
    /* JADX WARN: Removed duplicated region for block: B:62:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0068 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(long r11) {
        /*
            java.lang.String r0 = "MicroMsg.CUtil"
            r1 = 0
            r3 = 0
            android.os.StatFs r4 = new android.os.StatFs     // Catch: java.lang.Exception -> L22
            java.io.File r5 = eo.m.a()     // Catch: java.lang.Exception -> L22
            java.lang.String r5 = r5.getAbsolutePath()     // Catch: java.lang.Exception -> L22
            r4.<init>(r5)     // Catch: java.lang.Exception -> L22
            int r5 = r4.getBlockCount()     // Catch: java.lang.Exception -> L1f
            long r5 = (long) r5
            int r7 = r4.getAvailableBlocks()     // Catch: java.lang.Exception -> L1d
            long r7 = (long) r7
            goto L33
        L1d:
            r7 = move-exception
            goto L25
        L1f:
            r7 = move-exception
            r5 = r1
            goto L25
        L22:
            r7 = move-exception
            r5 = r1
            r4 = r3
        L25:
            java.lang.String r7 = r7.getMessage()
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "isDataDirHaveEnoughSpace, exception: %s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r8, r7)
            r7 = r1
        L33:
            r9 = 0
            if (r4 != 0) goto L37
            return r9
        L37:
            int r10 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r10 > 0) goto L3c
            return r9
        L3c:
            long r5 = r5 - r7
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 >= 0) goto L42
            return r9
        L42:
            int r1 = r4.getBlockSize()
            long r1 = (long) r1
            int r4 = r4.getFreeBlocks()
            long r4 = (long) r4
            long r1 = r1 * r4
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 >= 0) goto L68
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isDataDirHaveEnoughSpace needSize: "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = " not enough and ret false"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r3)
            return r9
        L68:
            r11 = 1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: eo.i.a(long):boolean");
    }

    public static boolean b() {
        String str;
        boolean z16;
        String str2;
        boolean z17;
        try {
            File file = new File(vj0.b.f0());
            if (file.canWrite()) {
                str2 = "";
                z17 = true;
            } else {
                str2 = "canWrite false: re-check=" + file.canWrite();
                z17 = false;
            }
            z16 = z17;
            str = str2;
            e = null;
        } catch (Exception e16) {
            e = e16;
            m2.n("MicroMsg.CUtil", e, "summer isSDCardAvail 1 e: " + e.getMessage() + " SDCARD_ROOT: " + vj0.b.f0(), new Object[0]);
            str = "io exception";
            z16 = false;
        }
        if (Boolean.valueOf(z16).booleanValue()) {
            return true;
        }
        Map mapB = wn.a.b(a3.f181960a, "File_SdCanWrite", new File(vj0.b.D()), e);
        mapB.put("can_write_exception", e != null ? e.getMessage() : null);
        String path = vj0.b.D();
        kotlin.jvm.internal.o.g(path, "path");
        oh5.o oVarA = wn.a.a(path, false);
        Throwable th6 = (Throwable) oVarA.f319917f;
        mapB.put("test_write_result", oVarA.f319915d);
        mapB.put("test_write_reason", oVarA.f319916e);
        mapB.put("test_write_exception", th6 != null ? th6.getMessage() : null);
        if (e == null) {
            e = th6 != null ? th6 : new Throwable();
        }
        zn.a.a(CodecError.CONFIG_SURFACE_NULL, "SdcardCompat", e, mapB, "SdCanWrite", str);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x003a A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(long r11) {
        /*
            boolean r0 = b()
            java.lang.String r1 = "MicroMsg.CUtil"
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L11
            java.lang.String r11 = "summer isSDCardHaveEnoughSpace sdcard not avail and ret false"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            return r3
        L11:
            r4 = 0
            android.os.StatFs r0 = new android.os.StatFs     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = vj0.b.f0()     // Catch: java.lang.Exception -> L2b
            r0.<init>(r6)     // Catch: java.lang.Exception -> L2b
            int r6 = r0.getBlockCount()     // Catch: java.lang.Exception -> L29
            long r6 = (long) r6
            int r8 = r0.getAvailableBlocks()     // Catch: java.lang.Exception -> L27
            long r8 = (long) r8
            goto L38
        L27:
            r8 = move-exception
            goto L2e
        L29:
            r8 = move-exception
            goto L2d
        L2b:
            r8 = move-exception
            r0 = r2
        L2d:
            r6 = r4
        L2e:
            java.lang.String r9 = "isSDCardHaveEnoughSpace"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r8)
            r8 = r4
        L38:
            if (r0 != 0) goto L3b
            return r3
        L3b:
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 > 0) goto L40
            return r3
        L40:
            long r6 = r6 - r8
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 >= 0) goto L46
            return r3
        L46:
            int r4 = r0.getBlockSize()
            long r4 = (long) r4
            int r0 = r0.getFreeBlocks()
            long r6 = (long) r0
            long r4 = r4 * r6
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 >= 0) goto L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "summer isSDCardHaveEnoughSpace needSize: "
            r0.<init>(r4)
            r0.append(r11)
            java.lang.String r11 = " not enough and ret false"
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            return r3
        L6d:
            r11 = 1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: eo.i.c(long):boolean");
    }
}
