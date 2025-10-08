package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class f1 extends z0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String f91668f = q7.b("HotPatchDownload");

    /* renamed from: c, reason: collision with root package name */
    public final Context f91669c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f91670d;

    /* renamed from: e, reason: collision with root package name */
    public final dm.j f91671e;

    public f1(l0 l0Var) {
        super(l0Var);
        this.f91671e = new e1(this);
        this.f91669c = a3.f181960a;
        this.f91670d = new HashMap();
    }

    public static void g(f1 f1Var, String str, int i16, int i17, String str2) {
        f1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "updateDownloadState, url = %s, state = %d, errCode= %d, errMsg = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "updateDownloadState, info is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "updateDownloadState, url = %s, state = %d, errCode = %d, errMsg = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            aVarE.field_errCode = Math.abs(i17);
            aVarE.field_status = 4;
            m0.k(aVarE);
            f1Var.f91849a.c(aVarE.field_downloadId, Math.abs(i17), false);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(FileDownloadService.f91596n, 1);
        intent.setClass(f1Var.f91669c, FileDownloadService.class);
        intent.putExtra(FileDownloadService.f91595m, aVarE.field_downloadId);
        try {
            oq4.l.A(intent);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileWebNetDownloader", e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean a(long j16) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || aVarC.field_status != 2) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new d1(this, aVarC, j16));
        return true;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long b(t0 t0Var) {
        if (t0Var == null || x8.K0(t0Var.f91787a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileWebNetDownloader", "Invalid Request", null);
            return -1L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "addDownloadTask: %s", t0Var.f91787a);
        String str = t0Var.f91787a;
        os1.a aVarE = m0.e(str);
        if (aVarE != null) {
            FileDownloadTaskInfo fileDownloadTaskInfoD = d(aVarE.field_downloadId);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "addDownloadTask, status = " + fileDownloadTaskInfoD.f91602f, null);
            if (fileDownloadTaskInfoD.f91602f == 1) {
                return fileDownloadTaskInfoD.f91600d;
            }
        }
        m0.j(str);
        m0.i(t0Var.f91793g);
        os1.a aVarB = u0.b(t0Var);
        aVarB.field_downloadId = System.currentTimeMillis();
        aVarB.field_downloaderType = 4;
        String strF = z0.f(str);
        StringBuilder sb6 = new StringBuilder();
        String str2 = f91668f;
        sb6.append(str2);
        sb6.append("/");
        sb6.append(strF);
        String string = sb6.toString();
        aVarB.field_filePath = string;
        if (aVarE != null) {
            String str3 = aVarE.field_filePath;
            if (string != null && str3 != null && !string.equals(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "removeLastFile, new File = %s, oldFile = %s", string, str3);
                r6 r6Var = new r6(z7.a(str3));
                if (r6Var.m()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "Delete previous file result: %b", Boolean.valueOf(r6Var.l()));
                }
            }
        }
        aVarB.field_startTime = System.currentTimeMillis();
        r6 r6Var2 = new r6(str2);
        if (!r6Var2.m()) {
            if (r6Var2.r().m()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "Make download dir result: %b", Boolean.valueOf(r6Var2.H()));
            } else {
                r6 r6VarR = r6Var2.r();
                r6 r6Var3 = new r6(r6VarR.o() + System.currentTimeMillis());
                if (r6Var3.H()) {
                    r6Var3.I(r6VarR);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "Make download dir result: %b", Boolean.valueOf(r6Var2.H()));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileWebNetDownloader", "mkdir parent error, %s", r6VarR.o());
                }
            }
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_FileWebNetDownloader";
        String str4 = t0Var.f91787a;
        lVar.f214975z = str4;
        lVar.field_mediaId = str4;
        lVar.Z = t0Var.C;
        int i16 = t0Var.f91792f;
        if (i16 == 2) {
            lVar.field_fileType = CdnLogic.PCDNAppID.kGame;
            lVar.M = t0Var.B;
            lVar.A = 20;
            if (t0Var.f91811y) {
                lVar.B = 900;
            } else {
                lVar.B = 90;
            }
        } else if (i16 == 4) {
            lVar.field_fileType = 30007;
            lVar.M = t0Var.B;
            lVar.A = 240;
            if (t0Var.f91811y) {
                lVar.B = 900;
            } else {
                lVar.B = 120;
            }
            lVar.f214972x0 = 1;
            lVar.f214974y0 = 7;
        }
        lVar.field_fullpath = aVarB.field_filePath;
        lVar.f214949f = this.f91671e;
        boolean zAa = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "addDownloadTask: " + zAa, null);
        l0 l0Var = this.f91849a;
        if (zAa) {
            aVarB.field_status = 1;
            m0.a(aVarB);
            l0Var.i(aVarB.field_downloadId, aVarB.field_filePath);
        } else {
            aVarB.field_status = 4;
            aVarB.field_errCode = 201;
            m0.a(aVarB);
            l0Var.c(aVarB.field_downloadId, aVarB.field_errCode, false);
        }
        return aVarB.field_downloadId;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean c(long j16) {
        ((rd5.t0) rd5.t0.f344539d).p(new c1(this, j16));
        return true;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public FileDownloadTaskInfo d(long j16) {
        int i16;
        FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
        os1.a aVarC = m0.c(j16);
        if (aVarC != null) {
            CdnLogic.CdnTaskStateInfo cdnTaskStateInfoHttpMultiSocketDownloadTaskState = CdnLogic.httpMultiSocketDownloadTaskState(aVarC.field_downloadUrl);
            int i17 = aVarC.field_status;
            if (i17 != 1 || (cdnTaskStateInfoHttpMultiSocketDownloadTaskState != null && ((i16 = cdnTaskStateInfoHttpMultiSocketDownloadTaskState.taskState) == 100 || i16 == 101))) {
                fileDownloadTaskInfo.f91602f = i17;
            } else {
                fileDownloadTaskInfo.f91602f = 0;
            }
            fileDownloadTaskInfo.f91606m = aVarC.field_downloadedSize;
            fileDownloadTaskInfo.f91607n = aVarC.field_totalSize;
            fileDownloadTaskInfo.f91600d = j16;
            fileDownloadTaskInfo.f91609p = aVarC.field_downloaderType;
            fileDownloadTaskInfo.f91608o = aVarC.field_autoDownload;
            fileDownloadTaskInfo.f91603g = aVarC.field_filePath;
            fileDownloadTaskInfo.f91601e = aVarC.field_downloadUrl;
            fileDownloadTaskInfo.f91604h = aVarC.field_md5;
            fileDownloadTaskInfo.f91612s = aVarC.field_userSessionId;
        }
        return fileDownloadTaskInfo;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long e(os1.a aVar) {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public int removeDownloadTask(long j16) {
        ((rd5.t0) rd5.t0.f344539d).p(new b1(this, j16));
        return 1;
    }
}
