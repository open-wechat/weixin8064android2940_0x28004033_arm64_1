package com.tencent.mm.vfs;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class h8 extends m0 {

    /* renamed from: e */
    public final q2 f199669e;

    /* renamed from: f */
    public final List f199670f;

    /* renamed from: g */
    public final /* synthetic */ VideoGCFileSystem f199671g;

    public h8(VideoGCFileSystem videoGCFileSystem, q2 q2Var) {
        this.f199671g = videoGCFileSystem;
        this.f199669e = q2Var;
        this.f199670f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199670f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199669e;
    }

    public final boolean L(x1 x1Var) {
        if (!VideoGCFileSystem.f199444f || System.currentTimeMillis() - x1Var.f199921e <= 86400000) {
            return false;
        }
        boolean zB = x1Var.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "deleteFile, fe = " + x1Var.f199917a + ", ret = " + zB + ", modifiedTime = " + x1Var.f199921e, null);
        return zB;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) throws IOException {
        String str;
        long j16;
        String str2;
        long j17;
        int i16;
        String str3 = "video-clean";
        long jR = e8.r("video-clean");
        Object[] objArr = null;
        if (rg0.j1.u().k()) {
            ql3.f.INSTANCE.kvStat(22046, "video-hasCorruptedDB");
            com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "hasCorruptedDB, skip cleanup.", null);
        } else if (rg0.j1.u().a()) {
            ql3.f.INSTANCE.kvStat(22046, "video-C2CToBeRescued");
            com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "c2cErrorToBeRescued, skip cleanup.", null);
        } else if (!(vs4.c.a() || !"0".equals(qy1.d.g().j("clicfg_wild_file_video_scan", "0", false, true)))) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "X Switch disabled, skip cleanup.", null);
        } else if (jR < 864000000) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "Image cleanup interval not match, skip cleanup. %d / %d", Long.valueOf(jR), 864000000L);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            q2[] q2VarArr = {new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/video").b(a3.f199467a.c()), this};
            VideoGCFileSystem.f199444f = vs4.c.a() || !"0".equals(qy1.d.g().j("clicfg_wild_file_video_clean", "0", false, true));
            com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "isCleanExpt = " + VideoGCFileSystem.f199444f, null);
            cancellationSignal.throwIfCanceled();
            xu4.f fVar = rg0.j1.u().f345459f.f427745b;
            ArrayList arrayList = new ArrayList();
            try {
                xu4.f.p();
                Cursor cursorT = fVar.t("SELECT imgPath FROM message WHERE type=43", null, 0, false);
                while (cursorT.moveToNext()) {
                    arrayList.add(cursorT.getString(0));
                }
                cursorT.close();
                xu4.f.u();
                com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "videoPathList size = " + arrayList.size(), null);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i26 = 0;
                int i27 = 0;
                long j18 = 0;
                long j19 = 0;
                long j26 = 0;
                for (int i28 = 2; i18 < i28; i28 = 2) {
                    Iterable iterableN = e8.n(q2VarArr[i18], "");
                    if (iterableN == null) {
                        iterableN = Collections.emptyList();
                    }
                    Iterator it = iterableN.iterator();
                    int i29 = i17;
                    while (true) {
                        if (!it.hasNext()) {
                            str = str3;
                            j16 = jCurrentTimeMillis;
                            break;
                        }
                        x1 x1Var = (x1) it.next();
                        if (cancellationSignal.isCanceled()) {
                            com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "cs.isCanceled break", objArr);
                            str = str3;
                            j16 = jCurrentTimeMillis;
                            i27 = 1;
                            break;
                        }
                        if (!x1Var.f199917a.startsWith(".ref")) {
                            if (x1Var.f199922f) {
                                str2 = str3;
                                j17 = jCurrentTimeMillis;
                            } else {
                                String str4 = x1Var.f199918b;
                                boolean zContains = str4.contains(".");
                                String str5 = x1Var.f199917a;
                                str2 = str3;
                                j17 = jCurrentTimeMillis;
                                long j27 = x1Var.f199920d;
                                if (zContains) {
                                    String strSubstring = str4.substring(0, str4.lastIndexOf("."));
                                    if (strSubstring.startsWith("send")) {
                                        strSubstring = strSubstring.substring(4);
                                    }
                                    if (strSubstring.endsWith(oa.b.ORIGIN)) {
                                        i16 = 0;
                                        strSubstring = strSubstring.substring(0, strSubstring.length() - 6);
                                    } else {
                                        i16 = 0;
                                    }
                                    if (strSubstring.endsWith("_hd")) {
                                        strSubstring = strSubstring.substring(i16, strSubstring.length() - 3);
                                        i19++;
                                        j26 += j27;
                                    }
                                    try {
                                        if (!arrayList.contains(strSubstring)) {
                                            Cursor cursorT2 = fVar.t("SELECT filename FROM massendinfo WHERE filename=?", new String[]{strSubstring}, 0, false);
                                            cursorT2.moveToFirst();
                                            long count = cursorT2.getCount();
                                            cursorT2.close();
                                            if (!(count != 0)) {
                                                i26++;
                                                j18 += j27;
                                                if (L(x1Var)) {
                                                    i29++;
                                                    j19 += j27;
                                                }
                                                com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "videoDataWildFile1 path = " + str5 + ", diskSpace = " + j27 + ", fe.modifiedTime = " + x1Var.f199921e, null);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        com.tencent.mm.sdk.platformtools.m2.e("VFS.VideoGCFileSystem", "db error e = " + th6.getMessage(), null);
                                    }
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "videoDataWildFile0 path = " + str5 + ", diskSpace = " + j27, null);
                                    i26++;
                                    j18 += j27;
                                    if (L(x1Var)) {
                                        i29++;
                                        j19 += j27;
                                    }
                                }
                            }
                            str3 = str2;
                            jCurrentTimeMillis = j17;
                            objArr = null;
                        }
                    }
                    i18++;
                    i17 = i29;
                    str3 = str;
                    jCurrentTimeMillis = j16;
                    objArr = null;
                }
                String str6 = str3;
                long j28 = jCurrentTimeMillis;
                arrayList.clear();
                long j29 = com.tencent.mm.sdk.platformtools.r4.G().getLong("extreme_storage_wechat_total", -1L);
                long j36 = j18;
                int i36 = j29 != -1 ? (int) ((j36 / j29) * 100.0f) : -1;
                com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", " > deletedFiles: %d, deletedSize: %d\n > keptFiles: %d, keptSize: %d\n > illegalFiles: %d, illegalSize: %d\n > wildFiles: %d, wildSize: %d\n > tempFiles: %d, tempSize: %d\n > noMediaFilesws: %d, noMediaSize: %d > totalWildFile: %d, totalWildSize: %d", Integer.valueOf(i17), Long.valueOf(j19), 0, 0L, Integer.valueOf(i19), Long.valueOf(j26), 0, 0L, 0, 0L, 0, 0L, Integer.valueOf(i26), Long.valueOf(j36));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j28;
                com.tencent.mm.sdk.platformtools.m2.j("VFS.VideoGCFileSystem", "duration = " + jCurrentTimeMillis2, null);
                ql3.f.INSTANCE.c(22046, "video-v3", Integer.valueOf(i17), Long.valueOf(j19), 0, 0L, Integer.valueOf(i19), Long.valueOf(j26), 0, 0L, 0, 0L, 0, 0L, Integer.valueOf(i26), Long.valueOf(j36), Integer.valueOf(i27), Integer.valueOf(i36), Long.valueOf(jCurrentTimeMillis2));
                if (i27 == 0) {
                    com.tencent.mm.sdk.platformtools.r4.G().putLong("recent_video_wild_file_size", j36);
                    e8.s(str6);
                    if (j36 > 209715200) {
                        com.tencent.mm.sdk.platformtools.r4.G().putLong("extreme_storage_video_wild_file_size", j36);
                    } else {
                        com.tencent.mm.sdk.platformtools.r4.G().putLong("extreme_storage_video_wild_file_size", -1L);
                    }
                }
            } catch (Throwable th7) {
                try {
                    e8.s("video-clean");
                    com.tencent.mm.sdk.platformtools.m2.e("VFS.VideoGCFileSystem", "fill videoPathList error : " + th7.getMessage(), null);
                } finally {
                    xu4.f.u();
                }
            }
        }
        cancellationSignal.throwIfCanceled();
        super.r(cancellationSignal);
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "videoGC <- " + this.f199669e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199671g;
    }
}
