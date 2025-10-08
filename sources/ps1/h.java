package ps1;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader.model.l0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.plugin.downloader.model.u0;
import com.tencent.mm.plugin.downloader.model.z0;
import com.tencent.mm.plugin.downloader.ui.FileDownloadConfirmUI;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClient;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKManager;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.storage.TMAssistantFile;
import eo.g0;
import gd3.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;
import rs1.l;
import s3.j0;

/* loaded from: classes9.dex */
public class h extends z0 {

    /* renamed from: c */
    public TMAssistantDownloadSDKClient f330494c;

    /* renamed from: d */
    public final Context f330495d;

    /* renamed from: e */
    public final HashMap f330496e;

    /* renamed from: f */
    public final HashMap f330497f;

    /* renamed from: g */
    public final ConcurrentHashMap f330498g;

    /* renamed from: h */
    public final HashSet f330499h;

    /* renamed from: i */
    public final Map f330500i;

    /* renamed from: j */
    public final HashMap f330501j;

    /* renamed from: k */
    public final HashMap f330502k;

    /* renamed from: l */
    public final byte[] f330503l;

    /* renamed from: m */
    public final e4 f330504m;

    /* renamed from: n */
    public final ITMAssistantDownloadSDKClientListener f330505n;

    public h(l0 l0Var) throws PackageManager.NameNotFoundException {
        super(l0Var);
        PackageInfo packageInfo = null;
        this.f330494c = null;
        this.f330500i = null;
        this.f330501j = new HashMap();
        this.f330502k = new HashMap();
        this.f330503l = new byte[0];
        this.f330504m = new e4(Looper.getMainLooper(), (d4) new d(this), false);
        this.f330505n = new e(this);
        Context context = a3.f181960a;
        this.f330495d = context;
        this.f330496e = new HashMap();
        this.f330497f = new HashMap();
        this.f330498g = new ConcurrentHashMap();
        this.f330499h = new HashSet();
        HashMap map = new HashMap();
        String property = System.getProperty("http.agent");
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", property, null);
        String str = (x8.K0(property) ? "Mozilla/5.0 (Linux; Android) AppleWebkit (KHTML, like Gecko)" : property) + " MicroMessenger";
        String str2 = a3.f181961b;
        if (str2 == null) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "getPackageInfo fail, packageName is null", null);
        } else {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException e16) {
                m2.n("MicroMsg.FileDownloaderImplTMAssistant", e16, "", new Object[0]);
            }
        }
        if (packageInfo != null) {
            str = ((str + "/") + packageInfo.versionName) + "" + packageInfo.versionCode;
        }
        String str3 = str + " NetType/" + w4.l(a3.f181960a);
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "User-Agent: %s", str3);
        map.put("User-Agent", str3);
        this.f330500i = map;
    }

    public static void g(h hVar, String str, int i16, int i17, boolean z16) {
        hVar.getClass();
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "updateNotification failed: null task info", null);
            return;
        }
        if (aVarE.field_showNotification) {
            j0 j0Var = new j0(hVar.f330495d, "reminder_channel_id");
            if (z16) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                hVar.f330496e.put(str, Long.valueOf(jCurrentTimeMillis));
                j0Var.B.when = jCurrentTimeMillis;
            } else {
                Long l16 = (Long) hVar.f330496e.get(str);
                if (l16 != null) {
                    j0Var.B.when = l16.longValue();
                } else {
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    hVar.f330496e.put(str, lValueOf);
                    j0Var.B.when = lValueOf.longValue();
                }
            }
            m mVarI = w.i(aVarE.field_appId, false, false);
            if (!TextUtils.isEmpty(aVarE.field_fileName)) {
                if (i17 == 0) {
                    m2.j("MicroMsg.FileDownloaderImplTMAssistant", "updateNotification, FileDownloadInfo.appName=" + aVarE.field_fileName + ", appId=" + aVarE.field_appId, null);
                }
                j0Var.g(aVarE.field_fileName);
            } else if (mVarI == null || x8.K0(mVarI.field_appName)) {
                m2.e("MicroMsg.FileDownloaderImplTMAssistant", "updateNotification, appName is empty", null);
            } else {
                if (i17 == 0) {
                    m2.j("MicroMsg.FileDownloaderImplTMAssistant", "updateNotification, AppInfo.appName=" + mVarI.field_appName + ", appId=" + aVarE.field_appId, null);
                }
                j0Var.g(mVarI.field_appName);
            }
            switch (i16) {
                case 1:
                case 2:
                case 3:
                    j0Var.B.icon = R.drawable.stat_sys_download;
                    if (i17 == 0) {
                        i17 = 1;
                    }
                    boolean z17 = i17 == 0;
                    j0Var.f351604n = 100;
                    j0Var.f351605o = i17;
                    j0Var.f351606p = z17;
                    j0Var.f(hVar.f330495d.getString(com.tencent.mm.R.string.cek));
                    if (aVarE.field_reserveInWifi) {
                        j0Var.f351603m = j0.d(hVar.f330495d.getString(com.tencent.mm.R.string.cem));
                    }
                    j0Var.h(2, true);
                    long j16 = aVarE.field_downloadId;
                    Context context = hVar.f330495d;
                    Intent intent = new Intent(context, (Class<?>) FileDownloadConfirmUI.class);
                    intent.putExtra("extra_download_id", j16);
                    j0Var.f351597g = PendingIntent.getActivity(context, (int) System.currentTimeMillis(), intent, g0.a(268435456));
                    break;
                case 4:
                case 6:
                    hVar.h(str);
                    return;
                case 5:
                    j0Var.B.icon = R.drawable.stat_sys_download_done;
                    j0Var.e(true);
                    j0Var.f351597g = PendingIntent.getActivity(a3.f181960a, 0, new Intent(), g0.a(0));
                    j0Var.f(hVar.f330495d.getString(com.tencent.mm.R.string.ceh));
                    break;
            }
            synchronized (hVar.f330503l) {
                Integer num = (Integer) hVar.f330498g.get(str);
                if (num == null) {
                    hVar.f330498g.put(str, Integer.valueOf(((x) ((ed3.h) ((j) n0.c(j.class))).f220517d).l(j0Var.c(), true)));
                } else {
                    ((x) ((ed3.h) ((j) n0.c(j.class))).f220517d).m(num.intValue(), j0Var.c(), true);
                }
                if (i16 == 4) {
                    hVar.f330498g.remove(str);
                }
            }
        }
    }

    public static void i() {
        r6 r6Var = new r6(TMAssistantFile.getSavePathRootDir() + "/.tmp/");
        if (r6Var.m()) {
            return;
        }
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "Make download dir result: %b, path:%s", Boolean.valueOf(r6Var.H()), r6Var.t());
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean a(long j16) {
        return k(j16, true);
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long b(t0 t0Var) {
        if (t0Var == null || x8.K0(t0Var.f91787a)) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "Invalid Request", null);
            return -1L;
        }
        String str = t0Var.f91787a;
        String str2 = t0Var.f91793g;
        os1.a aVarE = m0.e(str);
        if (aVarE != null) {
            FileDownloadTaskInfo fileDownloadTaskInfoD = d(aVarE.field_downloadId);
            int i16 = fileDownloadTaskInfoD.f91602f;
            if (i16 == 1) {
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "addDownloadTask, running, return", null);
                return fileDownloadTaskInfoD.f91600d;
            }
            if (i16 == 6) {
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "addDownloadTask, md5 checking, return", null);
                return fileDownloadTaskInfoD.f91600d;
            }
            if (i16 == 3) {
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "addDownloadTask, has download finished, install", null);
                if (t0Var.f91795i) {
                    l.a(fileDownloadTaskInfoD.f91600d, false, null);
                }
                return fileDownloadTaskInfoD.f91600d;
            }
        }
        if (aVarE == null) {
            aVarE = m0.d(str2);
        }
        i();
        m0.j(str);
        m0.i(str2);
        m0.i(t0Var.f91810x);
        os1.a aVarB = u0.b(t0Var);
        if (!t0Var.f91799m || aVarE == null) {
            aVarB.field_downloadId = System.currentTimeMillis();
        } else {
            aVarB.field_downloadId = aVarE.field_downloadId;
        }
        aVarB.field_status = 0;
        aVarB.field_downloaderType = 2;
        if (aVarE != null) {
            int i17 = aVarE.field_status;
            if (i17 == 2 || i17 == 4) {
                aVarB.field_startState = 1;
            } else {
                aVarB.field_startState = 0;
            }
        } else {
            aVarB.field_startState = 0;
        }
        if (!t0Var.f91800n || w4.y(a3.f181960a)) {
            if (w4.y(a3.f181960a)) {
                aVarB.field_downloadInWifi = true;
            }
            m0.a(aVarB);
            return e(aVarB);
        }
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "downloadInWifi, not wifi", null);
        aVarB.field_status = 0;
        aVarB.field_downloadInWifi = true;
        m0.a(aVarB);
        return aVarB.field_downloadId;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean c(long j16) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || x8.K0(aVarC.field_downloadUrl)) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "pauseDownloadTask: %d, record not found", Long.valueOf(j16));
            return false;
        }
        if (aVarC.field_downloaderType == 2) {
            ((rd5.t0) rd5.t0.f344539d).h(new f(this, aVarC, j16), "MicroMsg.FileDownloaderImplTMAssistant");
            return true;
        }
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "pauseDownloadTask: %d, downloader type not matched", Long.valueOf(j16));
        w6.h(aVarC.field_filePath);
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "pauseDownloadTask, delete file: %s", aVarC.field_filePath);
        m0.h(j16);
        return false;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public FileDownloadTaskInfo d(long j16) {
        TMAssistantDownloadTaskInfo downloadTaskState;
        FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
        fileDownloadTaskInfo.f91600d = j16;
        os1.a aVarC = m0.c(j16);
        if (aVarC != null && !x8.K0(aVarC.field_downloadUrl)) {
            fileDownloadTaskInfo.f91601e = aVarC.field_downloadUrl;
            fileDownloadTaskInfo.f91602f = aVarC.field_status;
            String str = aVarC.field_filePath;
            fileDownloadTaskInfo.f91603g = str;
            if (w6.k(str)) {
                fileDownloadTaskInfo.f91606m = aVarC.field_downloadedSize;
                fileDownloadTaskInfo.f91607n = aVarC.field_totalSize;
            } else {
                fileDownloadTaskInfo.f91606m = 0L;
                fileDownloadTaskInfo.f91607n = 0L;
            }
            fileDownloadTaskInfo.f91604h = aVarC.field_md5;
            fileDownloadTaskInfo.f91612s = aVarC.field_userSessionId;
            if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
                downloadTaskState = (TMAssistantDownloadTaskInfo) new c(this, 500L, null, fileDownloadTaskInfo.f91601e).a(j1.e().d());
            } else {
                try {
                    downloadTaskState = j().getDownloadTaskState(fileDownloadTaskInfo.f91601e);
                } catch (Exception e16) {
                    m2.e("MicroMsg.FileDownloaderImplTMAssistant", "getDownloadTaskState faile: " + e16.toString(), null);
                    downloadTaskState = null;
                }
            }
            if (downloadTaskState != null) {
                int i16 = downloadTaskState.mState;
                if (i16 == 1 || i16 == 2) {
                    fileDownloadTaskInfo.f91602f = 1;
                } else if (i16 == 3) {
                    fileDownloadTaskInfo.f91602f = 2;
                } else if (i16 != 4) {
                    if (fileDownloadTaskInfo.f91602f == 1) {
                        fileDownloadTaskInfo.f91602f = 0;
                    }
                } else if (fileDownloadTaskInfo.f91602f == 6) {
                    fileDownloadTaskInfo.f91602f = 6;
                } else {
                    fileDownloadTaskInfo.f91602f = 3;
                }
                fileDownloadTaskInfo.f91603g = downloadTaskState.mSavePath;
                fileDownloadTaskInfo.f91606m = downloadTaskState.mReceiveDataLen;
                fileDownloadTaskInfo.f91607n = downloadTaskState.mTotalDataLen;
            } else if (fileDownloadTaskInfo.f91602f == 1) {
                fileDownloadTaskInfo.f91602f = 0;
            }
            int i17 = fileDownloadTaskInfo.f91602f;
            if ((i17 == 6 || i17 == 3) && !w6.k(fileDownloadTaskInfo.f91603g)) {
                fileDownloadTaskInfo.f91602f = 0;
            }
            if (fileDownloadTaskInfo.f91602f == 6) {
                if (!((HashSet) com.tencent.mm.plugin.downloader.model.n0.f91725a).contains(Long.valueOf(fileDownloadTaskInfo.f91600d))) {
                    fileDownloadTaskInfo.f91602f = 3;
                }
            }
            if (x8.K0(aVarC.field_filePath)) {
                aVarC.field_filePath = fileDownloadTaskInfo.f91603g;
                m0.k(aVarC);
            }
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "queryDownloadTask: appId: %s, status: %d, url: %s, path: %s", aVarC.field_appId, Integer.valueOf(fileDownloadTaskInfo.f91602f), fileDownloadTaskInfo.f91601e, fileDownloadTaskInfo.f91603g);
        }
        return fileDownloadTaskInfo;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long e(os1.a aVar) {
        ((rd5.t0) rd5.t0.f344539d).h(new a(this, aVar), "MicroMsg.FileDownloaderImplTMAssistant");
        return aVar.field_downloadId;
    }

    public final void h(String str) {
        synchronized (this.f330503l) {
            Integer num = (Integer) this.f330498g.get(str);
            if (num == null) {
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "No notification id found", null);
                return;
            }
            ((x) ((ed3.h) ((j) n0.c(j.class))).f220517d).f(num.intValue());
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "cancelNotification, id = " + num, null);
            this.f330498g.remove(str);
        }
    }

    public final TMAssistantDownloadSDKClient j() {
        if (this.f330494c == null) {
            TMAssistantDownloadSDKClient downloadSDKClient = TMAssistantDownloadSDKManager.getInstance(this.f330495d).getDownloadSDKClient("WechatDownloadClient");
            this.f330494c = downloadSDKClient;
            downloadSDKClient.registerDownloadTaskListener(this.f330505n);
        }
        this.f330504m.c(240000L, 240000L);
        return this.f330494c;
    }

    public boolean k(long j16, boolean z16) {
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask: id = " + j16, null);
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || x8.K0(aVarC.field_downloadUrl)) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask: %d, record not found", Long.valueOf(j16));
            return false;
        }
        if (aVarC.field_downloaderType != 2) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask: %d, downloader type not matched", Long.valueOf(j16));
            if (aVarC.field_downloaderType != 4) {
                w6.h(aVarC.field_filePath);
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask, delete file: " + aVarC.field_filePath, null);
                m0.h(j16);
            } else {
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask, DOWNLOADER_TYPE_WEBNET.", null);
            }
            return false;
        }
        FileDownloadTaskInfo fileDownloadTaskInfoD = d(aVarC.field_downloadId);
        int i16 = fileDownloadTaskInfoD.f91602f;
        if (i16 == 1) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "download runing, return", null);
            return true;
        }
        if (i16 == 6) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "md5 checking ,return", null);
            return true;
        }
        if (i16 == 3) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "has download finished, install", null);
            if (aVarC.field_autoInstall) {
                l.a(fileDownloadTaskInfoD.f91600d, false, null);
            }
            return true;
        }
        int i17 = aVarC.field_status;
        if (i17 == 2) {
            aVarC.field_startState = 1;
        } else if (i17 == 4) {
            aVarC.field_startState = 2;
        } else {
            aVarC.field_startState = 0;
        }
        aVarC.field_startSize = aVarC.field_downloadedSize;
        aVarC.field_errCode = 0;
        i();
        if ((aVarC.field_reserveInWifi || aVarC.field_downloadInWifi) && !w4.y(a3.f181960a)) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask downloadInWifi, not wifi", null);
            return true;
        }
        if (w4.y(a3.f181960a)) {
            aVarC.field_downloadInWifi = true;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new g(this, aVarC, z16, j16), "MicroMsg.FileDownloaderImplTMAssistant");
        return true;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public int removeDownloadTask(long j16) {
        ((rd5.t0) rd5.t0.f344539d).h(new b(this, j16), "MicroMsg.FileDownloaderImplTMAssistant");
        return 1;
    }
}
