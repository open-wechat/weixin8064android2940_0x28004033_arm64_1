package f73;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.x3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class v1 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f226570e;

    public v1(g2 g2Var) {
        this.f226570e = g2Var;
    }

    @Override // de5.g
    public String getKey() {
        return "reportAllRunnable";
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        long j16;
        long j17;
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv reportAllRunnable run", null);
        if (!rg0.j1.a()) {
            m2.s("MicroMsg.SubCoreBaseMonitor", "account has not initalized!", null);
            return;
        }
        synchronized (this.f226570e) {
            long j18 = r4.G().getLong("vfs_daily_last_report_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j18 > 86400000) {
                com.tencent.mm.vfs.c1.d();
                r4.G().y("vfs_daily_last_report_time", jCurrentTimeMillis);
            }
        }
        this.f226570e.Ba();
        synchronized (this.f226570e) {
            if (System.currentTimeMillis() - r4.G().getLong("report_duplicate_file_report_time", 0L) >= 259200000) {
                m2.j("MicroMsg.SubCoreBaseMonitor", "reportDuplicateFile", null);
                String string = r4.G().getString("DuplicateFileDailyReport", "");
                if (string != null && !string.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        boolean zHas = jSONObject.has("v3");
                        long j19 = jSONObject.getLong("allFileSize");
                        long j26 = jSONObject.getLong("image2DuplicateFileDiskSpace");
                        long j27 = jSONObject.getLong("videoDuplicateFileDiskSpace");
                        long j28 = jSONObject.getLong("voice2DuplicateFileDiskSpace");
                        long j29 = jSONObject.getLong("recordDuplicateFileDiskSpace");
                        ql3.f.INSTANCE.c(25355, zHas ? "DuplicateFileDaily-v3" : "DuplicateFileDaily-v2", Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), Long.valueOf(j28), Long.valueOf(j29), Long.valueOf(jSONObject.getLong("allDuplicatedFileSize")), Long.valueOf(jSONObject.getInt("fileSizeRatio")), Long.valueOf(jSONObject.getLong("openapiDuplicateFileDiskSpace")), Long.valueOf(jSONObject.getLong("attachmentDuplicateFileDiskSpace")), Long.valueOf(jSONObject.getLong("emulatedDuplicateFileDiskSpace")), Long.valueOf(jSONObject.getLong("favoriteDuplicateFileDiskSpace")), Long.valueOf(jSONObject.getLong("allDuplicatedDiskSpace")), Long.valueOf(jSONObject.getInt("fileDiskSpaceRatio")), Long.valueOf(jSONObject.getLong("downloadDuplicateFileDiskSpace")), Long.valueOf(jSONObject.getLong("otherDuplicateFileDiskSpace")), Long.valueOf(jSONObject.getLong("wechatTotalSize")), Long.valueOf(jSONObject.getInt("fileDiskSpaceWechatRatio")), Long.valueOf(jSONObject.getLong("allDuplicatedFileCount")), 0, Long.valueOf(j26), Long.valueOf(j27), Long.valueOf(j28), Long.valueOf(j29), Long.valueOf(jSONObject.optLong("duplicateFileTotalSize", -1L)));
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.SubCoreBaseMonitor", "duplicateFileString jsonArray Failed, e = " + e16.getMessage(), null);
                    }
                }
                r4.G().y("report_duplicate_file_report_time", System.currentTimeMillis());
            }
        }
        synchronized (this.f226570e) {
            try {
                long jP = r4.G().p("report_freelist_report_time", 0L);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - jP >= 604800000) {
                    try {
                        if (jCurrentTimeMillis2 % 100 != 0) {
                            r4.G().y("report_freelist_report_time", System.currentTimeMillis());
                        } else {
                            long jP2 = r4.G().p("report_freelist_daily_EnMicroMsg", -10L);
                            long jP3 = r4.G().p("report_freelist_daily_EnMicroMsg_db_file_ratio", -10L);
                            long jN = r4.G().n("report_freelist_daily_ratio_EnMicroMsg", -10);
                            if (jP2 >= 0) {
                                ql3.f.INSTANCE.c(25824, "EnMicroMsg.db", "", 0, 0, Long.valueOf(jP2), "daily", 0, 0, 0, Long.valueOf(jP3), 0, 0, Long.valueOf(jN));
                            }
                            long jP4 = r4.G().p("report_freelist_daily_WxFileIndex", -10L);
                            long jP5 = r4.G().p("report_freelist_daily_WxFileIndex_db_file_ratio", -10L);
                            long jN2 = r4.G().n("report_freelist_daily_ratio_WxFileIndex", -10);
                            if (jP4 >= 0) {
                                ql3.f.INSTANCE.c(25824, "WxFileIndex.db", "", 0, 0, Long.valueOf(jP4), "daily", 0, 0, 0, Long.valueOf(jP5), 0, 0, Long.valueOf(jN2));
                            }
                            long jP6 = r4.G().p("report_freelist_daily_FTS", -10L);
                            long jP7 = r4.G().p("report_freelist_daily_FTS_db_file_ratio", -10L);
                            long jN3 = r4.G().n("report_freelist_daily_ratio_FTS", -10);
                            if (jP6 >= 0) {
                                j16 = jN2;
                                ql3.f.INSTANCE.c(25824, "FTS5IndexMicroMsg_encrypt.db", "", 0, 0, Long.valueOf(jP6), "daily", 0, 0, 0, Long.valueOf(jP7), 0, 0, Long.valueOf(jN3));
                            } else {
                                j16 = jN2;
                            }
                            long jP8 = r4.G().p("report_freelist_daily_NewBiz", -10L);
                            long jP9 = r4.G().p("report_freelist_daily_NewBiz_db_file_ratio", -10L);
                            long jN4 = r4.G().n("report_freelist_daily_ratio_NewBiz", -10);
                            if (jP8 >= 0) {
                                j17 = jN;
                                ql3.f.INSTANCE.c(25824, "UnEncryptNewBiz.db", "", 0, 0, Long.valueOf(jP8), "daily", 0, 0, 0, Long.valueOf(jP9), 0, 0, Long.valueOf(jN4));
                            } else {
                                j17 = jN;
                            }
                            if (jP2 >= 0 && jP4 >= 0 && jP6 >= 0 && jP8 >= 0) {
                                ql3.f.INSTANCE.c(25824, "Total", "", 0, 0, Long.valueOf(jP2 + jP4 + jP6 + jP8), "daily", 0, 0, 0, Long.valueOf((jP3 < 0 || jP5 < 0 || jP7 < 0 || jP9 < 0) ? -1L : j17 + jP5 + jP7 + jP9), 0, 0, Long.valueOf((j17 < 0 || j16 < 0 || jN3 < 0 || jN4 < 0) ? -1L : j17 + j16 + jN3 + jN4));
                            }
                            r4.G().y("report_freelist_report_time", System.currentTimeMillis());
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        throw th;
                    }
                }
                x3.a();
                g2 g2Var = this.f226570e;
                g2Var.getClass();
                if (rg0.j1.a()) {
                    rg0.j1.i();
                    r2 r2VarD = rg0.j1.u().d();
                    y2 y2Var = y2.USERINFO_REPORT_SD_STATUS_TIME_LONG;
                    long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (jCurrentTimeMillis3 - jLongValue > 259200000 || jLongValue > jCurrentTimeMillis3) {
                        rg0.j1.i();
                        rg0.j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis3));
                        ((rd5.t0) rd5.t0.f344539d).h(new s1(g2Var), "reportSDStatus");
                    }
                }
                g2 g2Var2 = this.f226570e;
                g2Var2.getClass();
                rg0.j1.i();
                r2 r2VarD2 = rg0.j1.u().d();
                y2 y2Var2 = y2.USERINFO_WECHAT_DB_REPORT_LAST_TIME_LONG;
                long jLongValue2 = ((Long) r2VarD2.m(y2Var2, 0L)).longValue();
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                if (jCurrentTimeMillis4 - jLongValue2 > g2Var2.f226413q * 60000 || jLongValue2 > jCurrentTimeMillis4) {
                    rg0.j1.i();
                    rg0.j1.u().d().x(y2Var2, Long.valueOf(jCurrentTimeMillis4));
                    ((rd5.t0) rd5.t0.f344539d).h(new p1(g2Var2, g2Var2.f226405f * 1024 * 1024, g2Var2.f226410n * 1024 * 1024, g2Var2.f226406g, g2Var2.f226407h, g2Var2.f226408i, g2Var2.f226409m), "reportDBInfo");
                }
                g2.fa(this.f226570e);
                g2.ga(this.f226570e);
                g2.ma(this.f226570e);
                gl0.m mVar = (gl0.m) ((sg.k) bv4.n0.c(sg.k.class));
                mVar.getClass();
                if (!a3.q()) {
                    throw new UnsupportedOperationException("Call in main proc for now!");
                }
                ((rd5.t0) rd5.t0.f344539d).g(new gl0.f(mVar));
                this.f226570e.f226422z.b();
                ((rd5.t0) rd5.t0.f344539d).j(this.f226570e.f226422z, 10000L);
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }
}
