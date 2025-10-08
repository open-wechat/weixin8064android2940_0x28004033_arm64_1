package com.tencent.mm.vfs;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class o extends m0 {

    /* renamed from: e */
    public final q2 f199783e;

    /* renamed from: f */
    public final List f199784f;

    /* renamed from: g */
    public final /* synthetic */ AttachmentGCFileSystem f199785g;

    public o(AttachmentGCFileSystem attachmentGCFileSystem, q2 q2Var) {
        this.f199785g = attachmentGCFileSystem;
        this.f199783e = q2Var;
        this.f199784f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199784f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199783e;
    }

    public final boolean L(x1 x1Var) {
        if (!AttachmentGCFileSystem.f199380f || System.currentTimeMillis() - x1Var.f199921e <= 86400000) {
            return false;
        }
        boolean zB = x1Var.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "deleteFile, fe = " + x1Var.f199917a + ", ret = " + zB + ", modifiedTime = " + x1Var.f199921e, null);
        return zB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) throws IOException {
        String str;
        long j16;
        q2[] q2VarArr;
        String str2;
        long j17;
        Iterator it;
        q2[] q2VarArr2;
        Cursor cursorT;
        long j18;
        String str3 = "attachment-clean";
        long jR = e8.r("attachment-clean");
        Object[] objArr = null;
        if (rg0.j1.u().k()) {
            ql3.f.INSTANCE.kvStat(22046, "attachment-hasCorruptedDB");
            com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "hasCorruptedDB, skip cleanup.", null);
        } else if (rg0.j1.u().a()) {
            ql3.f.INSTANCE.kvStat(22046, "attachment-C2CToBeRescued");
            com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "c2cErrorToBeRescued, skip cleanup.", null);
        } else {
            boolean z16 = false;
            if ((vs4.c.a() || !"0".equals(qy1.d.g().j("clicfg_wild_file_attachment_scan", "0", false, true))) != true) {
                com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "X Switch disabled, skip cleanup.", null);
            } else if (jR < 950400000) {
                com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "Image cleanup interval not match, skip cleanup. %d / %d", Long.valueOf(jR), 950400000L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "doMaintenance", null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                q2[] q2VarArr3 = {new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/attachment").b(a3.f199467a.c()), this};
                AttachmentGCFileSystem.f199380f = vs4.c.a() || !"0".equals(qy1.d.g().j("clicfg_wild_file_attachment_clean", "0", false, true));
                com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "isCleanExpt = " + AttachmentGCFileSystem.f199380f, null);
                cancellationSignal.throwIfCanceled();
                xu4.f fVar = rg0.j1.u().f345459f.f427745b;
                o oVar = this;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                long j19 = 0;
                long j26 = 0;
                for (int i26 = 2; i17 < i26; i26 = 2) {
                    Iterable iterableN = e8.n(q2VarArr3[i17], "");
                    if (iterableN == null) {
                        iterableN = Collections.emptyList();
                    }
                    Iterator it5 = iterableN.iterator();
                    int i27 = i16;
                    o oVar2 = oVar;
                    while (true) {
                        if (!it5.hasNext()) {
                            str = str3;
                            j16 = jCurrentTimeMillis;
                            q2VarArr = q2VarArr3;
                            break;
                        }
                        x1 x1Var = (x1) it5.next();
                        if (cancellationSignal.isCanceled()) {
                            com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "cs.isCanceled break", objArr);
                            str = str3;
                            j16 = jCurrentTimeMillis;
                            q2VarArr = q2VarArr3;
                            i19 = 1;
                            break;
                        }
                        if (!x1Var.f199917a.startsWith(".ref")) {
                            if (x1Var.f199922f) {
                                str2 = str3;
                                j17 = jCurrentTimeMillis;
                                it = it5;
                                q2VarArr2 = q2VarArr3;
                            } else {
                                try {
                                    String str4 = x1Var.f199918b;
                                    cursorT = fVar.t(str4.endsWith("_tmp") ? "SELECT msgInfoId FROM appattach WHERE (status=199 AND fileFullPath LIKE '%/" + str4 + "') OR (status!=199 AND fileFullPath LIKE '%/" + str4.substring(z16 ? 1 : 0, str4.length() - 4) + "')" : "SELECT msgInfoId FROM appattach WHERE fileFullPath LIKE '%/" + str4 + "'", null, z16 ? 1 : 0, z16);
                                    cursorT.moveToFirst();
                                    long count = cursorT.getCount();
                                    String str5 = x1Var.f199917a;
                                    str2 = str3;
                                    j17 = jCurrentTimeMillis;
                                    long j27 = x1Var.f199920d;
                                    if (count == 0) {
                                        try {
                                            com.tencent.mm.sdk.platformtools.m2.e("VFS.AttachmentGCFileSystem", "downloadAttachmentWildFile 0 wildFile = " + str5 + ", diskspace = " + j27, null);
                                            i18++;
                                            j19 += j27;
                                            if (oVar2.L(x1Var)) {
                                                i27++;
                                                j26 += j27;
                                            }
                                            it = it5;
                                            q2VarArr2 = q2VarArr3;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            it = it5;
                                            q2VarArr2 = q2VarArr3;
                                            com.tencent.mm.sdk.platformtools.m2.e("VFS.AttachmentGCFileSystem", "db error e = " + th.getMessage(), null);
                                            str3 = str2;
                                            jCurrentTimeMillis = j17;
                                            q2VarArr3 = q2VarArr2;
                                            it5 = it;
                                            objArr = null;
                                            z16 = false;
                                        }
                                    } else {
                                        q2VarArr2 = q2VarArr3;
                                        try {
                                            j18 = cursorT.getLong(0);
                                            it = it5;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            it = it5;
                                        }
                                        try {
                                            Cursor cursorT2 = fVar.t("SELECT msgId FROM message WHERE msgId=" + j18, null, 0, false);
                                            if (cursorT2.getCount() == 0) {
                                                com.tencent.mm.sdk.platformtools.m2.e("VFS.AttachmentGCFileSystem", "downloadAttachmentWildFile 1 wildFile = " + str5 + ", diskspace = " + j27 + ", msgId = " + j18, null);
                                                i18++;
                                                j19 += j27;
                                                if (L(x1Var)) {
                                                    i27++;
                                                    j26 += j27;
                                                }
                                            }
                                            cursorT2.close();
                                            oVar2 = this;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            oVar2 = this;
                                            com.tencent.mm.sdk.platformtools.m2.e("VFS.AttachmentGCFileSystem", "db error e = " + th.getMessage(), null);
                                            str3 = str2;
                                            jCurrentTimeMillis = j17;
                                            q2VarArr3 = q2VarArr2;
                                            it5 = it;
                                            objArr = null;
                                            z16 = false;
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    str2 = str3;
                                    j17 = jCurrentTimeMillis;
                                }
                                try {
                                    cursorT.close();
                                } catch (Throwable th10) {
                                    th = th10;
                                    com.tencent.mm.sdk.platformtools.m2.e("VFS.AttachmentGCFileSystem", "db error e = " + th.getMessage(), null);
                                    str3 = str2;
                                    jCurrentTimeMillis = j17;
                                    q2VarArr3 = q2VarArr2;
                                    it5 = it;
                                    objArr = null;
                                    z16 = false;
                                }
                            }
                            str3 = str2;
                            jCurrentTimeMillis = j17;
                            q2VarArr3 = q2VarArr2;
                            it5 = it;
                            objArr = null;
                            z16 = false;
                        }
                    }
                    i17++;
                    oVar = oVar2;
                    i16 = i27;
                    str3 = str;
                    jCurrentTimeMillis = j16;
                    q2VarArr3 = q2VarArr;
                    objArr = null;
                    z16 = false;
                }
                String str6 = str3;
                long j28 = jCurrentTimeMillis;
                long j29 = com.tencent.mm.sdk.platformtools.r4.G().getLong("extreme_storage_wechat_total", -1L);
                long j36 = j19;
                int i28 = j29 != -1 ? (int) ((j36 / j29) * 100.0f) : -1;
                com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", " > deletedFiles: %d, deletedSize: %d\n > keptFiles: %d, keptSize: %d\n > illegalFiles: %d, illegalSize: %d\n > wildFiles: %d, wildSize: %d\n > tempFiles: %d, tempSize: %d\n > noMediaFiles: %d, noMediaSize: %d > totalWildFile: %d, totalWildSize: %d", Integer.valueOf(i16), Long.valueOf(j26), 0, 0L, 0, 0L, 0, 0L, 0, 0L, 0, 0L, Integer.valueOf(i18), Long.valueOf(j36));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j28;
                com.tencent.mm.sdk.platformtools.m2.j("VFS.AttachmentGCFileSystem", "duration = " + jCurrentTimeMillis2, null);
                ql3.f.INSTANCE.c(22046, "attachment-v3", Integer.valueOf(i16), Long.valueOf(j26), 0, 0L, 0, 0L, 0, 0L, 0, 0L, 0, 0L, Integer.valueOf(i18), Long.valueOf(j36), Integer.valueOf(i19), Integer.valueOf(i28), Long.valueOf(jCurrentTimeMillis2));
                if (i19 == 0) {
                    com.tencent.mm.sdk.platformtools.r4.G().putLong("recent_attachment_wild_file_size", j36);
                    e8.s(str6);
                    if (j36 > 209715200) {
                        com.tencent.mm.sdk.platformtools.r4.G().putLong("extreme_storage_attachment_wild_file_size", j36);
                    } else {
                        com.tencent.mm.sdk.platformtools.r4.G().putLong("extreme_storage_attachment_wild_file_size", -1L);
                    }
                }
            }
        }
        cancellationSignal.throwIfCanceled();
        super.r(cancellationSignal);
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "attchmentGC <- " + this.f199783e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199785g;
    }
}
