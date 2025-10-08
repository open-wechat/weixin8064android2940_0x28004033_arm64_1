package xm2;

import com.tencent.mars.cdn.CdnLogic;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.wb0;

/* loaded from: classes9.dex */
public final class h4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f424931d;

    public h4(long j16) {
        this.f424931d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Class cls;
        String str;
        int i16;
        Runnable runnable = i4.f424957i;
        if (runnable != null) {
            long j16 = this.f424931d;
            if (com.tencent.mm.app.x.INSTANCE.f51246n) {
                i4 i4Var = i4.f424949a;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "recordFinderNetWorkStatus", null);
                CdnLogic.DownloadInfo recentDownloadInfo = CdnLogic.getRecentDownloadInfo(251, CdnLogic.kMediaTypeAppVideo, 5);
                if (recentDownloadInfo.recvedBytes <= 0) {
                    str = " size:";
                    i16 = 0;
                    cls = dz0.pa.class;
                } else {
                    wb0 wb0Var = new wb0();
                    wb0Var.set(0, Long.valueOf(recentDownloadInfo.recvedBytes));
                    wb0Var.set(1, Long.valueOf(recentDownloadInfo.transforMS));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    cls = dz0.pa.class;
                    wb0Var.set(2, Long.valueOf(jCurrentTimeMillis - (recentDownloadInfo.endTickcount - recentDownloadInfo.beginTickcount)));
                    wb0Var.set(3, Long.valueOf(jCurrentTimeMillis));
                    wb0Var.set(4, Integer.valueOf(((dz0.d2) ((dz0.pa) bv4.n0.c(cls))).Na()));
                    StringBuilder sb6 = new StringBuilder("addFinderNetworkInfo info:");
                    sb6.append(wb0Var);
                    str = " size:";
                    sb6.append(str);
                    CopyOnWriteArrayList copyOnWriteArrayList = i4.f424954f;
                    sb6.append(copyOnWriteArrayList.size());
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", sb6.toString(), null);
                    if (copyOnWriteArrayList.size() > 24) {
                        i16 = 0;
                        copyOnWriteArrayList.remove(0);
                    } else {
                        i16 = 0;
                    }
                    copyOnWriteArrayList.add(wb0Var);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "recordWechatNetWorkStatus", null);
                CdnLogic.DownloadInfo recentDownloadInfo2 = CdnLogic.getRecentDownloadInfo(i16, i16, 5);
                if (recentDownloadInfo2.recvedBytes > 0) {
                    wb0 wb0Var2 = new wb0();
                    wb0Var2.set(i16, Long.valueOf(recentDownloadInfo2.recvedBytes));
                    wb0Var2.set(1, Long.valueOf(recentDownloadInfo2.transforMS));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    wb0Var2.set(2, Long.valueOf(jCurrentTimeMillis2 - (recentDownloadInfo2.endTickcount - recentDownloadInfo2.beginTickcount)));
                    wb0Var2.set(3, Long.valueOf(jCurrentTimeMillis2));
                    wb0Var2.set(4, Integer.valueOf(((dz0.d2) ((dz0.pa) bv4.n0.c(cls))).Na()));
                    StringBuilder sb7 = new StringBuilder("addWechatNetworkInfo info:");
                    sb7.append(wb0Var2);
                    sb7.append(str);
                    CopyOnWriteArrayList copyOnWriteArrayList2 = i4.f424955g;
                    sb7.append(copyOnWriteArrayList2.size());
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", sb7.toString(), null);
                    if (copyOnWriteArrayList2.size() > 24) {
                        copyOnWriteArrayList2.remove(0);
                    }
                    copyOnWriteArrayList2.add(wb0Var2);
                }
                if (i4.f424961m % 3 == 0) {
                    ah0.v.J(null, g4.f424919d);
                }
                i4.f424961m++;
                ((rd5.t0) rd5.t0.f344539d).k(runnable, j16, "Finder.FinderNetworkStatusStatistic");
            }
        }
    }
}
