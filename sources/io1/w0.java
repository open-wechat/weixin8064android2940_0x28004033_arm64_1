package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public final class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CancellationSignal f271692d;

    public w0(CancellationSignal cancellationSignal) {
        this.f271692d = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseK1 = xl1.i.e1().K1();
        int[] kMediaSubTypeAppMessageThumb = xl1.h.f424672r1;
        kotlin.jvm.internal.o.f(kMediaSubTypeAppMessageThumb, "kMediaSubTypeAppMessageThumb");
        Cursor cursorRawQuery = sQLiteDatabaseK1.rawQuery("SELECT msgSubType,diskSpace,path FROM WxFileIndex3 WHERE msgSubType in ".concat(ph5.z.X(kMediaSubTypeAppMessageThumb, ",", "(", ")", 0, null, null, 56, null)), null);
        long j16 = 0;
        while (true) {
            if (!cursorRawQuery.moveToNext()) {
                break;
            }
            CancellationSignal cancellationSignal = this.f271692d;
            if (cancellationSignal != null && cancellationSignal.isCanceled()) {
                m2.j("MicroMsg.ReportImageAndVideoService", "scanAppMessageThumb cursor.moveToNext break", null);
                break;
            } else {
                cursorRawQuery.getInt(0);
                j16 += cursorRawQuery.getLong(1);
            }
        }
        m2.j("MicroMsg.ReportImageAndVideoService", "scanAppMessageThumb, totalSize = " + j16, null);
        r4.G().y("image_report_appmsg_thumbTotalSize", j16);
        long j17 = r4.G().getLong("extreme_storage_wechat_total", -1L);
        if (j17 > 0) {
            r4.G().x("image_report_appmsg_thumbTotalRatio", (int) ((j16 / j17) * 100));
        }
        r4.G().y("scanAppMessageThumbTime", System.currentTimeMillis());
    }
}
