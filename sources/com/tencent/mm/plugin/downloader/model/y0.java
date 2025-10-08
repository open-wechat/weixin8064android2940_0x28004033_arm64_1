package com.tencent.mm.plugin.downloader.model;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public final class y0 extends z0 {

    /* renamed from: c, reason: collision with root package name */
    public final DownloadManager f91838c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f91839d;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f91840e;

    /* renamed from: f, reason: collision with root package name */
    public final e4 f91841f;

    public y0(l0 l0Var) {
        super(l0Var);
        this.f91841f = new e4(new w0(this), false);
        Context context = a3.f181960a;
        this.f91839d = context;
        this.f91838c = (DownloadManager) context.getSystemService("download");
        this.f91840e = new CopyOnWriteArraySet();
    }

    public static void g(y0 y0Var, Long l16) {
        CopyOnWriteArraySet copyOnWriteArraySet = y0Var.f91840e;
        os1.a aVarC = m0.c(l16.longValue());
        if (aVarC == null) {
            return;
        }
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(aVarC.field_sysDownloadId);
        try {
            Cursor cursorQuery = y0Var.f91838c.query(query);
            if (cursorQuery == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "query download status failed: cursor is null", null);
                copyOnWriteArraySet.remove(l16);
                aVarC.field_status = 4;
                m0.k(aVarC);
                return;
            }
            if (cursorQuery.moveToFirst()) {
                int columnIndex = cursorQuery.getColumnIndex("status");
                int columnIndex2 = cursorQuery.getColumnIndex("local_uri");
                int columnIndex3 = cursorQuery.getColumnIndex("bytes_so_far");
                int columnIndex4 = cursorQuery.getColumnIndex("total_size");
                if (columnIndex != -1) {
                    try {
                        int i16 = cursorQuery.getInt(columnIndex);
                        if (i16 == 1 || i16 == 2) {
                            if (columnIndex3 != -1) {
                                aVarC.field_downloadedSize = cursorQuery.getLong(columnIndex3);
                            }
                            if (columnIndex4 != -1) {
                                aVarC.field_totalSize = cursorQuery.getLong(columnIndex4);
                            }
                            aVarC.field_status = 1;
                            m0.k(aVarC);
                            y0Var.f91849a.f(l16.longValue(), "", 0L, 0L);
                        } else {
                            l0 l0Var = y0Var.f91849a;
                            if (i16 == 4) {
                                copyOnWriteArraySet.remove(l16);
                                aVarC.field_status = 2;
                                m0.k(aVarC);
                                l0Var.e(l16.longValue());
                            } else if (i16 == 8) {
                                copyOnWriteArraySet.remove(l16);
                                if (columnIndex2 != -1) {
                                    if (!x8.K0(aVarC.field_filePath) && w6.k(aVarC.field_filePath)) {
                                        Intent intent = new Intent();
                                        intent.setClass(a3.f181960a, FileDownloadService.class);
                                        intent.putExtra(FileDownloadService.f91595m, aVarC.field_downloadId);
                                        intent.putExtra(FileDownloadService.f91596n, 1);
                                        oq4.l.A(intent);
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "path not exists, path = %s", aVarC.field_filePath);
                                    aVarC.field_status = 4;
                                    m0.k(aVarC);
                                    return;
                                }
                            } else if (i16 == 16) {
                                copyOnWriteArraySet.remove(l16);
                                aVarC.field_status = 4;
                                m0.k(aVarC);
                                l0Var.c(l16.longValue(), 901, false);
                            }
                        }
                    } catch (Exception e16) {
                        copyOnWriteArraySet.remove(l16);
                        aVarC.field_status = 4;
                        m0.k(aVarC);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "query download info failed: [%s]", e16.toString());
                    }
                }
            }
            cursorQuery.close();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "query downloadinfo from downloadmanager failed:%s, sysDownloadId:%d", e17.toString(), l16);
            copyOnWriteArraySet.remove(l16);
            aVarC.field_status = 4;
            m0.k(aVarC);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean a(long j16) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "resumeDownloadTask: %d, record not found", Long.valueOf(j16));
            return false;
        }
        if (aVarC.field_downloaderType != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "resumeDownloadTask: %d, downloader not matched", Long.valueOf(j16));
            w6.h(aVarC.field_filePath);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "resumeDownloadTask, delete file: %s", aVarC.field_filePath);
            m0.h(j16);
            return false;
        }
        if (aVarC.field_status == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "resumeDownloadTask: %d, not in paused status", Long.valueOf(j16));
            return false;
        }
        this.f91838c.remove(aVarC.field_sysDownloadId);
        long jH = h(aVarC);
        if (jH <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "resumeDownloadTask: %d, restart failed", null);
            return false;
        }
        this.f91840e.add(Long.valueOf(aVarC.field_downloadId));
        e4 e4Var = this.f91841f;
        if (e4Var.e()) {
            e4Var.c(100L, 100L);
        }
        aVarC.field_sysDownloadId = jH;
        aVarC.field_status = 1;
        m0.k(aVarC);
        return true;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long b(t0 t0Var) {
        String str;
        if (t0Var == null || x8.K0(t0Var.f91787a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "Invalid Request", null);
            return -1L;
        }
        if (t0Var.f91797k) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "autoDownloadTask not use system downloader, appid = %s", t0Var.f91793g);
            return -1L;
        }
        String str2 = t0Var.f91787a;
        os1.a aVarE = m0.e(str2);
        if (aVarE != null) {
            FileDownloadTaskInfo fileDownloadTaskInfoI = i(aVarE.field_sysDownloadId);
            if (fileDownloadTaskInfoI.f91602f == 1) {
                return fileDownloadTaskInfoI.f91600d;
            }
            str = aVarE.field_filePath;
            this.f91838c.remove(aVarE.field_sysDownloadId);
        } else {
            str = "";
        }
        String str3 = Environment.DIRECTORY_DOWNLOADS;
        vn.o oVar = vn.v1.f384945m;
        String absolutePath = (x8.K0(oVar.A) ? Environment.getExternalStoragePublicDirectory(str3) : new File(oVar.A)).getAbsolutePath();
        if (!x8.K0(absolutePath)) {
            z7 z7VarA = z7.a(absolutePath);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "download folder not exist, make new one : [%b]", Boolean.valueOf(!z2VarO2.a() ? false : z2VarO2.f199952a.t(z2VarO2.f199953b)));
            }
        }
        if (!x8.K0(str)) {
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImplBase", "Delete previous file result: %b", Boolean.valueOf(r6Var.l()));
            }
        }
        m0.j(str2);
        m0.i(t0Var.f91793g);
        os1.a aVarB = u0.b(t0Var);
        aVarB.field_downloadId = System.currentTimeMillis();
        aVarB.field_userSessionId = com.tencent.mm.plugin.game.commlib.util.i.e();
        aVarB.field_status = 0;
        aVarB.field_downloaderType = 1;
        String strF = z0.f(str2);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((x8.K0(oVar.A) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : new File(oVar.A)).getAbsolutePath());
        sb6.append("/");
        sb6.append(strF);
        aVarB.field_filePath = sb6.toString();
        aVarB.field_startTime = System.currentTimeMillis();
        m0.a(aVarB);
        rg0.j1.e().j(new v0(this, t0Var, aVarB));
        return aVarB.field_downloadId;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean c(long j16) {
        FileDownloadTaskInfo fileDownloadTaskInfoD = d(j16);
        this.f91840e.remove(Long.valueOf(j16));
        if (fileDownloadTaskInfoD.f91602f != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "pauseDownloadTask: %d, Task is not running", Long.valueOf(j16));
            return true;
        }
        int iRemoveDownloadTask = removeDownloadTask(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "pauseDownloadTask: %d, Task removed: %d", Long.valueOf(j16), Integer.valueOf(iRemoveDownloadTask));
        return iRemoveDownloadTask > 0;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public FileDownloadTaskInfo d(long j16) {
        if (r0.i().m(j16)) {
            r0.i().getClass();
            Long l16 = (Long) ((HashMap) r0.f91760h).get(Long.valueOf(j16));
            FileDownloadTaskInfo fileDownloadTaskInfoI = i(l16 == null ? -1L : l16.longValue());
            fileDownloadTaskInfoI.f91600d = j16;
            fileDownloadTaskInfoI.f91609p = 1;
            return fileDownloadTaskInfoI;
        }
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return new FileDownloadTaskInfo();
        }
        int i16 = aVarC.field_status;
        if (i16 == 4 || i16 == 2 || i16 == 5 || i16 == 3) {
            this.f91840e.remove(Long.valueOf(j16));
        }
        FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
        fileDownloadTaskInfo.f91600d = aVarC.field_downloadId;
        fileDownloadTaskInfo.f91601e = aVarC.field_downloadUrl;
        fileDownloadTaskInfo.f91602f = aVarC.field_status;
        fileDownloadTaskInfo.f91603g = aVarC.field_filePath;
        fileDownloadTaskInfo.f91604h = aVarC.field_md5;
        fileDownloadTaskInfo.f91608o = aVarC.field_autoDownload;
        fileDownloadTaskInfo.f91609p = aVarC.field_downloaderType;
        fileDownloadTaskInfo.f91606m = aVarC.field_downloadedSize;
        fileDownloadTaskInfo.f91607n = aVarC.field_totalSize;
        fileDownloadTaskInfo.f91612s = aVarC.field_userSessionId;
        return fileDownloadTaskInfo;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long e(os1.a aVar) {
        return aVar.field_downloadId;
    }

    public final long h(os1.a aVar) {
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(aVar.field_downloadUrl));
            request.setAllowedNetworkTypes(3);
            request.setShowRunningNotification(aVar.field_showNotification);
            request.setVisibleInDownloadsUi(aVar.field_showNotification);
            if (!x8.K0(aVar.field_fileName)) {
                request.setTitle(aVar.field_fileName);
            }
            request.setDestinationUri(com.tencent.mm.sdk.platformtools.i1.b(this.f91839d, new r6(w6.i(aVar.field_filePath, true))));
            long jEnqueue = this.f91838c.enqueue(request);
            if (jEnqueue > 0) {
                return jEnqueue;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "addToSysDownloadManager Failed: Invalid downloadId", null);
            return -1L;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "Add download task failed: %s, url: %s", e16.toString(), aVar.field_downloadUrl);
            return -1L;
        }
    }

    public final FileDownloadTaskInfo i(long j16) {
        FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(j16);
        try {
            Cursor cursorQuery = this.f91838c.query(query);
            if (cursorQuery == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "query download status failed: cursor is null", null);
                return fileDownloadTaskInfo;
            }
            if (cursorQuery.moveToFirst()) {
                int columnIndex = cursorQuery.getColumnIndex("status");
                int columnIndex2 = cursorQuery.getColumnIndex("uri");
                int columnIndex3 = cursorQuery.getColumnIndex("local_uri");
                int columnIndex4 = cursorQuery.getColumnIndex("bytes_so_far");
                int columnIndex5 = cursorQuery.getColumnIndex("total_size");
                int columnIndex6 = cursorQuery.getColumnIndex("userSessionId");
                if (columnIndex != -1) {
                    try {
                        int i16 = cursorQuery.getInt(columnIndex);
                        if (i16 == 1 || i16 == 2) {
                            fileDownloadTaskInfo.f91602f = 1;
                        } else if (i16 == 4) {
                            fileDownloadTaskInfo.f91602f = 2;
                        } else if (i16 == 8) {
                            fileDownloadTaskInfo.f91602f = 3;
                        } else if (i16 == 16) {
                            fileDownloadTaskInfo.f91602f = 4;
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "query download info failed: [%s]", e16.toString());
                        fileDownloadTaskInfo.f91602f = 4;
                    }
                }
                if (columnIndex2 != -1) {
                    fileDownloadTaskInfo.f91601e = cursorQuery.getString(columnIndex2);
                }
                if (columnIndex3 != -1) {
                    String string = cursorQuery.getString(columnIndex3);
                    if (x8.K0(string)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "get download uri failed", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "get download uri: [%s]", string);
                        String path = Uri.parse(string).getPath();
                        fileDownloadTaskInfo.f91603g = path;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "get download path: [%s]", path);
                    }
                }
                if (columnIndex4 != -1) {
                    fileDownloadTaskInfo.f91606m = cursorQuery.getLong(columnIndex4);
                }
                if (columnIndex5 != -1) {
                    fileDownloadTaskInfo.f91607n = cursorQuery.getLong(columnIndex5);
                }
                if (columnIndex6 != -1) {
                    fileDownloadTaskInfo.f91612s = cursorQuery.getString(columnIndex6);
                }
            }
            cursorQuery.close();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "querySysDownloadManager: id: %d, status: %d, url: %s, path: %s", Long.valueOf(j16), Integer.valueOf(fileDownloadTaskInfo.f91602f), fileDownloadTaskInfo.f91601e, fileDownloadTaskInfo.f91603g);
            return fileDownloadTaskInfo;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "query downloadinfo from downloadmanager failed:%s, sysDownloadId:%d", e17.toString(), Long.valueOf(j16));
            return fileDownloadTaskInfo;
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public int removeDownloadTask(long j16) {
        Exception e16;
        int iRemove;
        boolean zM = r0.i().m(j16);
        DownloadManager downloadManager = this.f91838c;
        int i16 = 0;
        if (zM) {
            r0.i().getClass();
            Long l16 = (Long) ((HashMap) r0.f91760h).get(Long.valueOf(j16));
            return downloadManager.remove(l16 == null ? -1L : l16.longValue());
        }
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "Invalid id", null);
            return 0;
        }
        try {
            iRemove = downloadManager.remove(aVarC.field_sysDownloadId);
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "removeDownloadTask: id: %d", Long.valueOf(j16));
            } catch (Exception e17) {
                e16 = e17;
                i16 = iRemove;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "remove task error:[%d], [%s]", Long.valueOf(j16), e16.toString());
                iRemove = i16;
                w6.h(aVarC.field_filePath);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "removeDownloadTask: path: %s", aVarC.field_filePath);
                aVarC.field_status = 5;
                m0.k(aVarC);
                this.f91849a.g(j16);
                this.f91840e.remove(Long.valueOf(j16));
                return iRemove;
            }
        } catch (Exception e18) {
            e16 = e18;
        }
        w6.h(aVarC.field_filePath);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "removeDownloadTask: path: %s", aVarC.field_filePath);
        aVarC.field_status = 5;
        m0.k(aVarC);
        this.f91849a.g(j16);
        this.f91840e.remove(Long.valueOf(j16));
        return iRemove;
    }
}
