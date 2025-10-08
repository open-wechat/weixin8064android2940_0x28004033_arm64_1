package vl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import rd5.t0;

/* loaded from: classes10.dex */
public final class m0 {

    /* renamed from: a */
    public static final m0 f384259a = new m0();

    /* renamed from: b */
    public static final xl1.i f384260b;

    static {
        xl1.i iVarL = x.f384279a.l();
        kotlin.jvm.internal.o.f(iVarL, "<get-wxFileIndexStorage>(...)");
        f384260b = iVarL;
    }

    public final void a() {
        try {
            f384260b.f424677d.r().execSQL("DELETE FROM WxFileIndexDownloadMigration WHERE status = ?", new Object[]{200});
        } catch (Throwable th6) {
            throw new RuntimeException("deleteOldLinkify failed : " + th6.getMessage());
        }
    }

    public final void b() {
        try {
            f384260b.f424677d.r().execSQL("DELETE FROM WxFileIndexLinkify WHERE status = ? OR status = ? OR status = ? OR status = ?", new Object[]{0, 10, 5, 13});
        } catch (Throwable th6) {
            throw new RuntimeException("deleteOldLinkify failed : " + th6.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            boolean r6 = com.tencent.mm.vfs.w6.k(r7)
            r0 = 0
            java.lang.String r1 = "MicroMsg.DuplicateFileLinkifyLogic"
            r2 = 0
            r3 = 1
            if (r6 == 0) goto L24
            boolean r6 = com.tencent.mm.vfs.w6.h(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r4 = "[LINKIFY_STATUS_COPY_LINK_DONE], deleteBackupFileRet = "
            r7.<init>(r4)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r0)
            if (r6 != 0) goto L24
            r6 = r2
            goto L25
        L24:
            r6 = r3
        L25:
            boolean r7 = com.tencent.mm.vfs.w6.k(r8)
            if (r7 == 0) goto L44
            boolean r7 = com.tencent.mm.vfs.w6.h(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r4 = "[LINKIFY_STATUS_COPY_LINK_DONE], deleteLinkFileRet = "
            r8.<init>(r4)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r0)
            if (r7 != 0) goto L44
            r7 = r2
            goto L45
        L44:
            r7 = r3
        L45:
            if (r6 == 0) goto L4a
            if (r7 == 0) goto L4a
            r2 = r3
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.m0.c(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public final String d(String str, String str2) {
        z7 z7VarA = z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        kotlin.jvm.internal.o.f(strSubstring, "getName(...)");
        char[] cArr = z2.f182641a;
        String strB = z2.b(strSubstring.getBytes());
        String strO = new r6(new r6(z7.a(str)).q(), strB + str2).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public final boolean e(String fullPath) {
        kotlin.jvm.internal.o.g(fullPath, "fullPath");
        return wk5.i0.w(fullPath, "/storage/emulated/0/tencent", false);
    }

    public final int f(String originalFilePath, String targetFilePath, boolean z16) {
        String strI;
        int i16;
        String strI2;
        kotlin.jvm.internal.o.g(originalFilePath, "originalFilePath");
        kotlin.jvm.internal.o.g(targetFilePath, "targetFilePath");
        x1 x1VarN = w6.n(targetFilePath);
        if (kotlin.jvm.internal.o.b(originalFilePath, targetFilePath)) {
            ql3.f.INSTANCE.c(26980, -1, 0, 0, originalFilePath, targetFilePath, 0);
            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "produceLinkFile originalFilePath == targetFilePath, return 0", null);
            return 1;
        }
        try {
            strI2 = w6.i(originalFilePath, true);
        } catch (Throwable th6) {
            m2.n("MicroMsg.VFSFileOpEx", th6, "exportExternalPath failed", new Object[0]);
        }
        String str = strI2 != null ? strI2 : originalFilePath;
        try {
            strI = w6.i(targetFilePath, true);
        } catch (Throwable th7) {
            m2.n("MicroMsg.VFSFileOpEx", th7, "exportExternalPath failed", new Object[0]);
        }
        if (strI == null) {
            strI = targetFilePath;
        }
        if (kotlin.jvm.internal.o.b(str, strI)) {
            return 2;
        }
        if (z16 && (!wk5.i0.w(str, "/data", false) || !wk5.i0.w(strI, "/data", false))) {
            return 3;
        }
        if (x1VarN == null) {
            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "fe is null, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath, null);
            ql3.f.INSTANCE.c(26980, -2, 0, 0, originalFilePath, targetFilePath, 0);
            return 4;
        }
        if (x1VarN.f199922f) {
            return 5;
        }
        String name = x1VarN.f199918b;
        kotlin.jvm.internal.o.f(name, "name");
        byte[] bytes = name.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        if (bytes.length >= 253) {
            ql3.f.INSTANCE.c(26980, -3, 0, 0, originalFilePath, targetFilePath, 0);
            return 6;
        }
        if (e(str) || e(strI)) {
            return 7;
        }
        r4.G().putBoolean("LinkifyError", true);
        boolean z17 = x1VarN instanceof k5;
        xl1.i iVar = f384260b;
        long j16 = x1VarN.f199919c;
        if (z17) {
            long jJ2 = iVar.J2(originalFilePath, targetFilePath, 10);
            if (jJ2 < 0) {
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "insertLinkify failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", id = " + jJ2, null);
                return -10;
            }
            String strD = d(targetFilePath, "_link");
            long jD = w6.d(originalFilePath, strD, true);
            if (jD < 0) {
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "copyBackup failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", copyBackupRet = " + jD, null);
                return -20;
            }
            iVar.P3(jJ2, 11);
            boolean zH = w6.h(targetFilePath);
            if (!zH) {
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "deleteTarget failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", deleteTargetRet = " + zH, null);
                return -40;
            }
            iVar.P3(jJ2, 12);
            boolean zY = w6.y(strD, targetFilePath, true);
            if (!zY) {
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "moveFile failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", moveFileRet = " + zY, null);
                return -5;
            }
            iVar.P3(jJ2, 13);
            r4.G().putBoolean("LinkifyError", false);
            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "Linkify link file succ, " + originalFilePath + " -> " + targetFilePath + ", size = " + j16, null);
            return 2000;
        }
        long jJ22 = iVar.J2(originalFilePath, targetFilePath, 0);
        if (jJ22 < 0) {
            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "insertLinkify failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", id = " + jJ22, null);
            i16 = -1;
        } else {
            String strD2 = d(targetFilePath, "_link");
            String strD3 = d(targetFilePath, "_backup");
            long jD2 = w6.d(targetFilePath, strD3, false);
            if (jD2 < 0) {
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "copyBackup failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", copyBackupRet = " + jD2, null);
                i16 = -2;
            } else {
                iVar.P3(jJ22, 1);
                long jD3 = w6.d(originalFilePath, strD2, true);
                if (jD3 < 0) {
                    m2.j("MicroMsg.DuplicateFileLinkifyLogic", "copyLink failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", copyLinkRet = " + jD3, null);
                    i16 = -3;
                } else {
                    iVar.P3(jJ22, 2);
                    boolean zH2 = w6.h(targetFilePath);
                    if (zH2) {
                        iVar.P3(jJ22, 3);
                        boolean zY2 = w6.y(strD2, targetFilePath, true);
                        if (zY2) {
                            iVar.P3(jJ22, 4);
                            boolean zH3 = w6.h(strD3);
                            if (zH3) {
                                iVar.P3(jJ22, 5);
                                r4.G().putBoolean("LinkifyError", false);
                                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "Linkify real file succ, " + originalFilePath + " -> " + targetFilePath + ", size = " + j16, null);
                                i16 = 200;
                            } else {
                                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "deleteBackup , originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", deleteBackupRet = " + zH3, null);
                                i16 = -6;
                            }
                        } else {
                            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "moveFile failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", moveFileRet = " + zY2, null);
                            i16 = -5;
                        }
                    } else {
                        m2.j("MicroMsg.DuplicateFileLinkifyLogic", "deleteTarget failed, originalFilePath = " + originalFilePath + ", targetFilePath = " + targetFilePath + ", deleteTargetRet = " + zH2, null);
                        i16 = -4;
                    }
                }
            }
        }
        return i16;
    }

    public final int g(long j16, long j17, String filePath, String newAttachmentName, String indexFileName) throws ExecutionException, InterruptedException {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(newAttachmentName, "newAttachmentName");
        kotlin.jvm.internal.o.g(indexFileName, "indexFileName");
        FutureTask futureTask = new FutureTask(new k0(j16, filePath, newAttachmentName, indexFileName, j17));
        ((t0) t0.f344539d).g(futureTask);
        Object obj = futureTask.get();
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020c A[Catch: all -> 0x026e, TryCatch #2 {all -> 0x026e, blocks: (B:86:0x0048, B:88:0x005d, B:89:0x0066, B:91:0x006c, B:93:0x00cf, B:94:0x00d8, B:133:0x0233, B:105:0x0121, B:109:0x012f, B:110:0x0135, B:113:0x0172, B:114:0x0178, B:115:0x017b, B:117:0x019c, B:120:0x01de, B:122:0x01ea, B:124:0x01f0, B:127:0x020c, B:129:0x0212, B:132:0x022e), top: B:148:0x0048 }] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.m0.h():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    public final boolean i() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        char c16;
        boolean zC;
        Object[] objArr = null;
        m2.j("MicroMsg.DuplicateFileLinkifyLogic", "rescueFileLinkFileFromError", null);
        int i16 = 0;
        ql3.f.INSTANCE.c(26980, -10, 0, 0, "", "", 0);
        Cursor cursorRawQuery = f384260b.f424677d.r().rawQuery("SELECT id,originalPath,targetPath,status from WxFileIndexLinkify WHERE status!=? and status!=?", new Object[]{5, 13});
        try {
            int count = cursorRawQuery.getCount();
            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "unFinishedLinkify count = " + count, null);
            if (count == 0) {
                r4.G().putBoolean("LinkifyError", false);
            }
            while (cursorRawQuery.moveToNext()) {
                long j16 = cursorRawQuery.getLong(i16);
                String string = cursorRawQuery.getString(1);
                String string2 = cursorRawQuery.getString(2);
                int i17 = cursorRawQuery.getInt(3);
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "saveFileLinkFileFromError, id = " + j16 + ", originalFilePath = " + string + ", targetFilePath = " + string2 + ", status = " + i17, objArr);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string2);
                sb6.append("_link");
                String string3 = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string2);
                sb7.append("_backup");
                String string4 = sb7.toString();
                boolean zK = w6.k(string3);
                m0 m0Var = f384259a;
                if (!zK) {
                    kotlin.jvm.internal.o.d(string2);
                    string3 = m0Var.d(string2, "_link");
                }
                if (!w6.k(string4)) {
                    kotlin.jvm.internal.o.d(string2);
                    string4 = m0Var.d(string2, "_backup");
                }
                ql3.f fVar = ql3.f.INSTANCE;
                Object[] objArr2 = new Object[6];
                objArr2[i16] = -11;
                objArr2[1] = Integer.valueOf(i16);
                objArr2[2] = Integer.valueOf(i16);
                objArr2[3] = string;
                objArr2[4] = string2;
                objArr2[5] = Integer.valueOf(i16);
                fVar.c(26980, objArr2);
                if (i17 == 0) {
                    c16 = '\r';
                    if (w6.k(string4)) {
                        boolean zH = w6.h(string4);
                        m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_FILE_STATUS_START, deleteBackupFileRet = " + zH, null);
                        if (zH) {
                            zC = true;
                        }
                    }
                    zC = false;
                } else if (i17 == 1) {
                    c16 = '\r';
                    kotlin.jvm.internal.o.d(string2);
                    zC = m0Var.c(string2, string4, string3);
                } else if (i17 != 2) {
                    if (i17 == 3) {
                        c16 = '\r';
                        if (!w6.k(string2)) {
                            w6.x(string3, string2);
                            f384260b.P3(j16, 4);
                        }
                        boolean zH2 = w6.h(string4);
                        m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_FILE_STATUS_DELETE_TARGET_DONE deleteBackupRet = " + zH2, null);
                        if (zH2) {
                            f384260b.P3(j16, 5);
                        }
                    } else if (i17 != 4) {
                        switch (i17) {
                            case 10:
                                c16 = '\r';
                                if (w6.k(string3)) {
                                    boolean zH3 = w6.h(string3);
                                    m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_LINK_STATUS_START deleteLinkFileRet = " + zH3, null);
                                    if (zH3) {
                                        zC = true;
                                        break;
                                    }
                                }
                                break;
                            case 11:
                                if (!w6.k(string2)) {
                                    boolean zY = w6.y(string3, string2, true);
                                    m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_LINK_STATUS_COPY_LINK_DONE moveFileRet = " + zY, null);
                                    if (zY) {
                                        c16 = '\r';
                                        f384260b.P3(j16, 13);
                                        break;
                                    }
                                } else {
                                    boolean zH4 = w6.h(string3);
                                    m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_LINK_STATUS_COPY_LINK_DONE deleteLinkFileRet = " + zH4, null);
                                    if (zH4) {
                                        zC = true;
                                        c16 = '\r';
                                        break;
                                    }
                                }
                                c16 = '\r';
                                break;
                            case 12:
                                if (!w6.k(string2)) {
                                    boolean zY2 = w6.y(string3, string2, true);
                                    m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_LINK_STATUS_DELETE_TARGET_DONE moveFileRet = " + zY2, null);
                                    if (zY2) {
                                        f384260b.P3(j16, 13);
                                    }
                                }
                                c16 = '\r';
                                break;
                            default:
                                c16 = '\r';
                                break;
                        }
                    } else {
                        c16 = '\r';
                        if (w6.k(string4)) {
                            boolean zH5 = w6.h(string4);
                            m2.j("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_FILE_STATUS_MOVE_FILE_DONE deleteBackupRet = " + zH5, null);
                            if (zH5) {
                                f384260b.P3(j16, 5);
                            }
                        } else {
                            f384260b.P3(j16, 5);
                        }
                    }
                    zC = false;
                } else {
                    c16 = '\r';
                    if (w6.k(string2)) {
                        kotlin.jvm.internal.o.d(string2);
                        zC = m0Var.c(string2, string4, string3);
                    } else {
                        if (w6.h(string2)) {
                            f384260b.P3(j16, 3);
                        }
                        boolean zY3 = w6.y(string3, string2, true);
                        m2.s("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_FILE_STATUS_COPY_LINK_DONE, SAVE from error, moveFileRet, ret = " + zY3, null);
                        if (zY3) {
                            xl1.i iVar = f384260b;
                            iVar.P3(j16, 4);
                            boolean zH6 = w6.h(string4);
                            m2.e("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_FILE_STATUS_COPY_LINK_DONE, deleteBackupRet = " + zH6, null);
                            if (zH6) {
                                iVar.P3(j16, 5);
                            }
                        } else {
                            m2.e("MicroMsg.DuplicateFileLinkifyLogic", "LINKIFY_FILE_STATUS_COPY_LINK_DONE, !!! maybe file was lost = " + zY3, null);
                        }
                        zC = false;
                    }
                }
                m2.j("MicroMsg.DuplicateFileLinkifyLogic", "deleteThisLinkify = " + zC, null);
                if (zC) {
                    ((t0) t0.f344539d).g(new FutureTask(new l0(j16)));
                }
                fVar.c(26980, -30, 0, 0, string, string2, 0);
                i16 = 0;
                objArr = null;
            }
            ai5.b.a(cursorRawQuery, objArr);
            return true;
        } finally {
        }
    }
}
