package com.tencent.mm.plugin.downloader.model;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskState;
import com.tencent.mm.plugin.downloader.ui.FileDownloadConfirmUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class b0 extends z0 {

    /* renamed from: j */
    public static final String f91619j = hx.e1.f265519a;

    /* renamed from: c */
    public final Context f91620c;

    /* renamed from: d */
    public final byte[] f91621d;

    /* renamed from: e */
    public final HashMap f91622e;

    /* renamed from: f */
    public final HashMap f91623f;

    /* renamed from: g */
    public final ConcurrentHashMap f91624g;

    /* renamed from: h */
    public final HashMap f91625h;

    /* renamed from: i */
    public final HashMap f91626i;

    public b0(l0 l0Var) {
        super(l0Var);
        this.f91621d = new byte[0];
        this.f91625h = new HashMap();
        this.f91626i = new HashMap();
        w wVar = new w(this);
        this.f91620c = a3.f181960a;
        this.f91622e = new HashMap();
        this.f91623f = new HashMap();
        this.f91624g = new ConcurrentHashMap();
        rn1.f.f().f347562h = wVar;
    }

    public static CDNTaskInfo g(b0 b0Var, os1.a aVar) throws JSONException {
        b0Var.getClass();
        CDNTaskInfo cDNTaskInfo = new CDNTaskInfo();
        cDNTaskInfo.f90117d = true;
        String str = aVar.field_downloadUrl;
        cDNTaskInfo.f90119f = str;
        cDNTaskInfo.f90118e = str;
        cDNTaskInfo.f90120g = aVar.field_filePath;
        cDNTaskInfo.f90121h = aVar.field_secondaryUrl;
        cDNTaskInfo.f90123m = 15;
        cDNTaskInfo.f90124n = 3600;
        cDNTaskInfo.f90125o = true;
        cDNTaskInfo.f90126p = aVar.field_downloadInWifi;
        cDNTaskInfo.f90128r = aVar.field_md5;
        cDNTaskInfo.f90129s = aVar.field_enableBrotli;
        JSONObject jSONObject = new JSONObject();
        try {
            long j16 = aVar.field_fileSize;
            if (j16 > 0) {
                jSONObject.put("Content-Length", j16);
            }
            cDNTaskInfo.f90122i = jSONObject.toString();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", "addVerifyHeaders: " + e16.getMessage(), null);
        }
        return cDNTaskInfo;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean a(long j16) {
        return i(j16, true);
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long b(t0 t0Var) {
        FileDownloadTaskInfo fileDownloadTaskInfoD;
        if (t0Var == null || x8.K0(t0Var.f91787a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", "Invalid Request", null);
            return -1L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "addDownloadTask, appId : %s", t0Var.f91793g);
        String str = t0Var.f91787a;
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            aVarE = m0.d(t0Var.f91793g);
        }
        if (aVarE != null) {
            fileDownloadTaskInfoD = d(aVarE.field_downloadId);
            if (fileDownloadTaskInfoD != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "addDownloadTask, status = " + fileDownloadTaskInfoD.f91602f, null);
                int i16 = fileDownloadTaskInfoD.f91602f;
                if (i16 == 1 || i16 == 6) {
                    return fileDownloadTaskInfoD.f91600d;
                }
                if (i16 == 3) {
                    if (aVarE.field_autoInstall) {
                        rs1.l.a(fileDownloadTaskInfoD.f91600d, false, null);
                    }
                    return fileDownloadTaskInfoD.f91600d;
                }
            }
        } else {
            fileDownloadTaskInfoD = null;
        }
        if (aVarE != null) {
            m0.h(aVarE.field_downloadId);
        }
        os1.a aVarB = u0.b(t0Var);
        if (!t0Var.f91799m || aVarE == null) {
            aVarB.field_downloadId = System.currentTimeMillis();
            aVarB.field_userSessionId = com.tencent.mm.plugin.game.commlib.util.i.e();
        } else {
            aVarB.field_downloadId = aVarE.field_downloadId;
        }
        aVarB.field_downloaderType = 3;
        if (x8.K0(t0Var.f91812z)) {
            aVarB.field_filePath = f91619j + z0.f(str);
        } else {
            aVarB.field_filePath = t0Var.f91812z;
        }
        String str2 = aVarB.field_filePath;
        r6 r6Var = new r6(str2.substring(0, str2.lastIndexOf("/") + 1));
        if (!r6Var.m()) {
            if (r6Var.r().m()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "Make download dir result: %b", Boolean.valueOf(r6Var.H()));
            } else {
                r6 r6VarR = r6Var.r();
                r6 r6Var2 = new r6(r6VarR.o());
                if (r6Var2.H()) {
                    r6Var2.I(r6VarR);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "Make download dir result: %b", Boolean.valueOf(r6Var.H()));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", "mkdir parent error, %s", r6VarR.o());
                }
            }
        }
        if (fileDownloadTaskInfoD != null) {
            String str3 = aVarB.field_filePath;
            String str4 = fileDownloadTaskInfoD.f91603g;
            if (str3 != null && str4 != null && !str3.equals(str4)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "removeLastFile, new File = %s, oldFile = %s", str3, str4);
                r6 r6Var3 = new r6(z7.a(str4));
                if (r6Var3.m()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "Delete previous file result: %b", Boolean.valueOf(r6Var3.l()));
                }
            }
            int i17 = fileDownloadTaskInfoD.f91602f;
            if (i17 == 2) {
                aVarB.field_startState = 1;
            } else if (i17 == 4) {
                aVarB.field_startState = 2;
            } else {
                aVarB.field_startState = 0;
            }
            aVarB.field_startSize = fileDownloadTaskInfoD.f91606m;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "addDownloadTask, startSize = " + fileDownloadTaskInfoD.f91606m, null);
        } else {
            aVarB.field_startState = 0;
        }
        if (!t0Var.f91800n || w4.y(a3.f181960a)) {
            if (w4.y(a3.f181960a)) {
                aVarB.field_downloadInWifi = true;
            }
            return e(aVarB);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "downloadInWifi, not in wifi", null);
        aVarB.field_status = 0;
        aVarB.field_downloadInWifi = true;
        m0.a(aVarB);
        return aVarB.field_downloadId;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean c(long j16) {
        ((rd5.t0) rd5.t0.f344539d).g(new z(this, j16));
        return true;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public FileDownloadTaskInfo d(long j16) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "queryDownloadTask, downloadid ; %d, appId : %s, status : %d", Long.valueOf(aVarC.field_downloadId), aVarC.field_appId, Integer.valueOf(aVarC.field_status));
        FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
        CDNTaskState cDNTaskStateG = Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId() ? rn1.f.f().g(aVarC.field_downloadUrl) : rn1.f.f().g(aVarC.field_downloadUrl);
        if (cDNTaskStateG != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "queryDownloadTask, cdntaskstate: %d", Integer.valueOf(cDNTaskStateG.f90130d));
            switch (cDNTaskStateG.f90130d) {
                case 100:
                    fileDownloadTaskInfo.f91602f = 1;
                    fileDownloadTaskInfo.f91606m = cDNTaskStateG.f90131e;
                    fileDownloadTaskInfo.f91607n = cDNTaskStateG.f90132f;
                    break;
                case 101:
                    fileDownloadTaskInfo.f91602f = 1;
                    fileDownloadTaskInfo.f91606m = aVarC.field_downloadedSize;
                    fileDownloadTaskInfo.f91607n = aVarC.field_totalSize;
                    break;
                case 102:
                    fileDownloadTaskInfo.f91602f = 2;
                    fileDownloadTaskInfo.f91606m = cDNTaskStateG.f90131e;
                    fileDownloadTaskInfo.f91607n = cDNTaskStateG.f90132f;
                    break;
                case 103:
                default:
                    int i16 = aVarC.field_status;
                    if (i16 == 1) {
                        fileDownloadTaskInfo.f91602f = 2;
                    } else {
                        fileDownloadTaskInfo.f91602f = i16;
                    }
                    fileDownloadTaskInfo.f91606m = aVarC.field_downloadedSize;
                    fileDownloadTaskInfo.f91607n = aVarC.field_totalSize;
                    break;
                case 104:
                    if (!w6.k(aVarC.field_filePath)) {
                        fileDownloadTaskInfo.f91602f = 0;
                        break;
                    } else if (aVarC.field_status != 6) {
                        fileDownloadTaskInfo.f91602f = 3;
                        break;
                    } else {
                        fileDownloadTaskInfo.f91602f = 6;
                        break;
                    }
            }
            long jAbs = Math.abs(fileDownloadTaskInfo.f91607n);
            fileDownloadTaskInfo.f91607n = jAbs;
            long j17 = fileDownloadTaskInfo.f91606m;
            if (j17 > jAbs) {
                j17 = jAbs;
            }
            fileDownloadTaskInfo.f91606m = j17;
            aVarC.field_downloadedSize = j17;
            aVarC.field_totalSize = jAbs;
        } else {
            fileDownloadTaskInfo.f91602f = aVarC.field_status;
            if (w6.k(aVarC.field_filePath)) {
                fileDownloadTaskInfo.f91606m = aVarC.field_downloadedSize;
                fileDownloadTaskInfo.f91607n = aVarC.field_totalSize;
            } else {
                fileDownloadTaskInfo.f91606m = 0L;
                fileDownloadTaskInfo.f91607n = 0L;
            }
        }
        int i17 = fileDownloadTaskInfo.f91602f;
        if ((i17 == 6 || i17 == 3) && !w6.k(aVarC.field_filePath)) {
            fileDownloadTaskInfo.f91602f = 0;
        }
        if (fileDownloadTaskInfo.f91602f == 6) {
            if (!((HashSet) n0.f91725a).contains(Long.valueOf(fileDownloadTaskInfo.f91600d))) {
                fileDownloadTaskInfo.f91602f = 3;
            }
        }
        fileDownloadTaskInfo.f91600d = j16;
        fileDownloadTaskInfo.f91609p = aVarC.field_downloaderType;
        fileDownloadTaskInfo.f91608o = aVarC.field_autoDownload;
        fileDownloadTaskInfo.f91603g = aVarC.field_filePath;
        fileDownloadTaskInfo.f91601e = aVarC.field_downloadUrl;
        fileDownloadTaskInfo.f91604h = aVarC.field_md5;
        fileDownloadTaskInfo.f91605i = aVarC.field_appId;
        fileDownloadTaskInfo.f91612s = aVarC.field_userSessionId;
        int i18 = aVarC.field_status;
        int i19 = fileDownloadTaskInfo.f91602f;
        if (i18 != i19 && (i19 == 1 || i18 == 1)) {
            aVarC.field_status = i19;
            m0.k(aVarC);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "queryDownloadTask, url: %s, status = %d, downloadedSize = %d, totalSize = %d", fileDownloadTaskInfo.f91601e, Integer.valueOf(fileDownloadTaskInfo.f91602f), Long.valueOf(fileDownloadTaskInfo.f91606m), Long.valueOf(fileDownloadTaskInfo.f91607n));
        return fileDownloadTaskInfo;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long e(os1.a aVar) {
        iv4.a.a(new x(this, aVar));
        return aVar.field_downloadId;
    }

    public final void h(String str) {
        synchronized (this.f91621d) {
            Integer num = (Integer) this.f91624g.get(str);
            if (num == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "No notification id found", null);
                return;
            }
            ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(num.intValue());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "cancelNotification, id = " + num, null);
            this.f91624g.remove(str);
        }
    }

    public boolean i(long j16, boolean z16) {
        FileDownloadTaskInfo fileDownloadTaskInfoD;
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || (fileDownloadTaskInfoD = d(aVarC.field_downloadId)) == null) {
            return false;
        }
        int i16 = fileDownloadTaskInfoD.f91602f;
        if (i16 != 1 && i16 != 6) {
            if (i16 == 3) {
                if (aVarC.field_autoInstall) {
                    rs1.l.a(fileDownloadTaskInfoD.f91600d, false, null);
                }
                return true;
            }
            if ((aVarC.field_reserveInWifi || aVarC.field_downloadInWifi) && !w4.y(a3.f181960a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "resumeDownloadTask, downloadInWifi, not wifi", null);
                return true;
            }
            if (w4.y(a3.f181960a)) {
                aVarC.field_downloadInWifi = true;
            }
            iv4.a.a(new a0(this, aVarC, z16, j16));
        }
        return true;
    }

    public final void j(String str, int i16, int i17, boolean z16, boolean z17) {
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", "updateNotification failed: null task info", null);
            return;
        }
        if (aVarE.field_showNotification) {
            s3.j0 j0Var = new s3.j0(this.f91620c, "reminder_channel_id");
            if (z16) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f91622e.put(str, Long.valueOf(jCurrentTimeMillis));
                j0Var.B.when = jCurrentTimeMillis;
            } else {
                Long l16 = (Long) this.f91622e.get(str);
                if (l16 != null) {
                    j0Var.B.when = l16.longValue();
                } else {
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    this.f91622e.put(str, lValueOf);
                    j0Var.B.when = lValueOf.longValue();
                }
            }
            if (x8.K0(aVarE.field_notificationTitle)) {
                com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(aVarE.field_appId, false, false);
                if (mVarI == null || x8.K0(mVarI.field_appName)) {
                    j0Var.g(aVarE.field_fileName);
                } else {
                    j0Var.g(mVarI.field_appName);
                }
            } else if (aVarE.field_fileType == 5) {
                j0Var.g(aVarE.field_notificationTitle);
            } else {
                j0Var.g(aVarE.field_notificationTitle + " \u00b7 " + a3.f181960a.getString(R.string.cef));
            }
            if (i16 == 1) {
                j0Var.B.icon = android.R.drawable.stat_sys_download;
                if (i17 == 0) {
                    i17 = 1;
                }
                boolean z18 = i17 == 0;
                j0Var.f351604n = 100;
                j0Var.f351605o = i17;
                j0Var.f351606p = z18;
                if (aVarE.field_fileType == 5) {
                    j0Var.f(this.f91620c.getString(R.string.ndd));
                } else if (aVarE.field_reserveInWifi) {
                    j0Var.f(this.f91620c.getString(R.string.cem) + "\u00b7" + this.f91620c.getString(R.string.cek));
                } else {
                    j0Var.f(this.f91620c.getString(R.string.cek));
                }
                j0Var.h(2, true);
                Context context = this.f91620c;
                Intent intent = new Intent(context, (Class<?>) FileDownloadConfirmUI.class);
                intent.putExtra("extra_download_id", aVarE.field_downloadId);
                j0Var.f351597g = PendingIntent.getActivity(context, (int) System.currentTimeMillis(), intent, eo.g0.a(268435456));
            } else {
                if (i16 != 4) {
                    h(str);
                    return;
                }
                j0Var.B.icon = android.R.drawable.stat_sys_download_done;
                j0Var.e(true);
                j0Var.f351597g = PendingIntent.getActivity(a3.f181960a, 0, new Intent(), eo.g0.a(0));
                if (aVarE.field_fileType == 5) {
                    j0Var.f(this.f91620c.getString(R.string.ndb));
                } else if (z17) {
                    j0Var.f(this.f91620c.getString(R.string.cei));
                } else {
                    j0Var.f(this.f91620c.getString(R.string.ceh));
                }
            }
            synchronized (this.f91621d) {
                Integer num = (Integer) this.f91624g.get(str);
                if (num == null) {
                    this.f91624g.put(str, Integer.valueOf(((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).l(j0Var.c(), true)));
                } else {
                    ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).m(num.intValue(), j0Var.c(), true);
                }
                if (i16 == 4) {
                    this.f91624g.remove(str);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public int removeDownloadTask(long j16) {
        iv4.a.a(new y(this, j16));
        return 1;
    }
}
