package us1;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.FileDownloadPendingReceive;
import com.tencent.mm.plugin.downloader.model.FileDownloadService;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hx.k1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import ys1.t0;

/* loaded from: classes9.dex */
public class a implements k1 {
    @Override // hx.k1
    public void P(int i16, long j16) {
        boolean z16;
        LinkedList linkedList = com.tencent.mm.plugin.downloader_app.model.x.f91960a;
        os1.a aVarC = m0.c(j16);
        if (aVarC != null && (z16 = aVarC.field_fromDownloadApp) && i16 != 9) {
            Map map = com.tencent.mm.plugin.downloader_app.model.b.f91892a;
            if (!z16) {
                m2.j("MicroMsg.DownloadNotificationManager", "updateNotification not from download app", null);
            } else if (!aVarC.field_autoDownload || aVarC.field_status == 3) {
                long j17 = aVarC.field_totalSize;
                int i17 = j17 > 0 ? (int) ((aVarC.field_downloadedSize * 100) / j17) : 0;
                s3.j0 j0Var = new s3.j0(a3.f181960a, "reminder_channel_id");
                Map map2 = com.tencent.mm.plugin.downloader_app.model.b.f91892a;
                HashMap map3 = (HashMap) map2;
                Long lValueOf = (Long) map3.get(aVarC.field_downloadUrl);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                    map3.put(aVarC.field_downloadUrl, lValueOf);
                }
                j0Var.B.when = lValueOf.longValue();
                if (x8.K0(aVarC.field_notificationTitle)) {
                    j0Var.g(aVarC.field_fileName);
                } else {
                    j0Var.g(aVarC.field_notificationTitle);
                }
                int i18 = aVarC.field_status;
                if (i18 == 1) {
                    j0Var.B.icon = R.drawable.c7v;
                    if (i17 == 0) {
                        i17 = 1;
                    }
                    boolean z17 = i17 == 0;
                    j0Var.f351604n = 100;
                    j0Var.f351605o = i17;
                    j0Var.f351606p = z17;
                    if (aVarC.field_reserveInWifi) {
                        j0Var.f(a3.f181960a.getString(R.string.cem) + "\u00b7" + a3.f181960a.getString(R.string.cek));
                    } else {
                        j0Var.f(a3.f181960a.getString(R.string.cek));
                    }
                    j0Var.h(2, true);
                    j0Var.f351597g = com.tencent.mm.plugin.downloader_app.model.b.b(aVarC.field_appId);
                } else if (i18 == 2) {
                    com.tencent.mm.plugin.downloader_app.model.b.a(aVarC.field_downloadUrl);
                } else if (i18 == 3) {
                    com.tencent.mm.plugin.downloader_app.model.b.a(aVarC.field_downloadUrl);
                    Context context = a3.f181960a;
                    s3.j0 j0Var2 = new s3.j0(context, "reminder_channel_id");
                    if (x8.K0(aVarC.field_notificationTitle)) {
                        j0Var2.g(aVarC.field_fileName);
                    } else {
                        j0Var2.g(aVarC.field_notificationTitle);
                    }
                    j0Var2.B.icon = R.drawable.c7v;
                    j0Var2.e(true);
                    Intent intent = new Intent();
                    Context context2 = a3.f181960a;
                    intent.setClass(context2, FileDownloadPendingReceive.class);
                    intent.putExtra(FileDownloadService.f91596n, 3);
                    intent.putExtra(FileDownloadService.f91597o, aVarC.field_filePath);
                    intent.putExtra(FileDownloadService.f91598p, aVarC.field_md5);
                    intent.putExtra("downloadId", aVarC.field_downloadId);
                    j0Var2.f351597g = PendingIntent.getBroadcast(context2, (int) System.currentTimeMillis(), intent, eo.g0.a(0));
                    if (aVarC.field_reserveInWifi) {
                        j0Var2.f(context.getString(R.string.bri));
                    } else if (aVarC.field_autoDownload) {
                        if (x8.K0(aVarC.field_notificationTitle)) {
                            j0Var2.g(aVarC.field_fileName + " \u00b7 " + a3.f181960a.getString(R.string.cef));
                        } else {
                            j0Var2.g(aVarC.field_notificationTitle + " \u00b7 " + a3.f181960a.getString(R.string.cef));
                        }
                        j0Var2.f(a3.f181960a.getString(R.string.cee));
                    } else {
                        j0Var2.f(context.getString(R.string.cej));
                    }
                    ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).l(j0Var2.c(), true);
                } else if (i18 == 4) {
                    j0Var.B.icon = R.drawable.c7v;
                    j0Var.e(true);
                    j0Var.f351597g = com.tencent.mm.plugin.downloader_app.model.b.b(aVarC.field_appId);
                    int i19 = aVarC.field_errCode;
                    if (i19 == 806 || i19 == 802) {
                        j0Var.f(a3.f181960a.getString(R.string.haw));
                    } else {
                        long j18 = aVarC.field_downloadId;
                        HashMap map4 = com.tencent.mm.plugin.downloader.model.q.f91753a;
                        if (!(System.currentTimeMillis() - j18 <= 259200000)) {
                            j0Var.f(a3.f181960a.getString(R.string.hat));
                        } else if (rg5.a.b(a3.f181960a)) {
                            j0Var.f(a3.f181960a.getString(R.string.hau));
                        } else {
                            j0Var.f(a3.f181960a.getString(R.string.hav));
                        }
                    }
                    j0Var.f351597g = com.tencent.mm.plugin.downloader_app.model.b.b(aVarC.field_appId);
                } else if (i18 != 5) {
                    com.tencent.mm.plugin.downloader_app.model.b.a(aVarC.field_downloadUrl);
                } else {
                    com.tencent.mm.plugin.downloader_app.model.b.a(aVarC.field_downloadUrl);
                }
                synchronized (com.tencent.mm.plugin.downloader_app.model.b.f91894c) {
                    Map map5 = com.tencent.mm.plugin.downloader_app.model.b.f91893b;
                    Integer num = (Integer) ((HashMap) map5).get(aVarC.field_downloadUrl);
                    if (num == null) {
                        ((HashMap) map5).put(aVarC.field_downloadUrl, Integer.valueOf(((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).l(j0Var.c(), true)));
                    } else {
                        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).m(num.intValue(), j0Var.c(), true);
                    }
                    if (aVarC.field_status == 4) {
                        ((HashMap) map5).remove(aVarC.field_downloadUrl);
                        ((HashMap) map2).remove(aVarC.field_downloadUrl);
                    }
                }
            }
        }
        Iterator it = com.tencent.mm.plugin.downloader_app.model.x.f91965f.iterator();
        while (it.hasNext()) {
            ((t0) ((com.tencent.mm.plugin.downloader_app.model.s) it.next())).a(i16, j16);
        }
        Iterator it5 = ((zq.e) ((zq.c) zq.g.f(com.tencent.mm.plugin.downloader_app.model.u.class)).all()).iterator();
        while (true) {
            zq.f fVar = (zq.f) it5;
            if (!fVar.hasNext()) {
                return;
            }
            zq.q qVar = (zq.q) fVar.next();
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((e) ((com.tencent.mm.plugin.downloader_app.model.u) ((zq.n) qVar.get()))).P(i16, j16);
            }
        }
    }
}
