package xu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.q9;
import com.tencent.mm.storage.r9;
import com.tencent.mm.storage.s9;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f427830d;

    public l(f fVar) {
        this.f427830d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zL = qy1.d.g().l("clicfg_vacuum_midnight_2", false, true, true);
        boolean zL2 = qy1.d.g().l("clicfg_vacuum_midnight_3", false, true, true);
        boolean zL3 = qy1.d.g().l("clicfg_vacuum_midnight_4", false, true, true);
        m2.j("MicroMsg.MMDataBase", "willVacuumOnMidnight, s1 = true, s2 = " + zL + ", s3 = " + zL2, null);
        long j16 = zL ? 524288000L : 209715200L;
        if (zL2) {
            j16 = 1073741824;
        }
        if (zL3) {
            j16 = 2147483648L;
        }
        f fVar = this.f427830d;
        String strSubstring = fVar.j().substring(fVar.j().lastIndexOf("/") + 1);
        m2.j("MicroMsg.MMDataBase", "checkVacuumRunnable, before get freelist_count", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jG = fVar.g();
        long jF = fVar.f();
        long j17 = j16;
        long j18 = r4.G().getLong("extreme_storage_wechat_total", -1L);
        int i16 = j18 != -1 ? (int) ((jG / j18) * 100.0f) : -1;
        int i17 = (int) ((jG / jF) * 100.0d);
        if (strSubstring.equals("EnMicroMsg.db")) {
            r4.G().y("report_freelist_daily_EnMicroMsg", jG);
            r4.G().x("report_freelist_daily_EnMicroMsg_db_file_ratio", i17);
            r4.G().x("report_freelist_daily_ratio_EnMicroMsg", i16);
        } else if (strSubstring.equals("WxFileIndex.db")) {
            r4.G().y("report_freelist_daily_WxFileIndex", jG);
            r4.G().x("report_freelist_daily_WxFileIndex_db_file_ratio", i17);
            r4.G().x("report_freelist_daily_ratio_WxFileIndex", i16);
        } else if (strSubstring.equals("FTS5IndexMicroMsg_encrypt.db")) {
            r4.G().y("report_freelist_daily_FTS", jG);
            r4.G().x("report_freelist_daily_FTS_db_file_ratio", i17);
            r4.G().x("report_freelist_daily_ratio_FTS", i16);
        } else if (strSubstring.equals("UnEncryptNewBiz.db")) {
            r4.G().y("report_freelist_daily_NewBiz", jG);
            r4.G().x("report_freelist_daily_NewBiz_db_file_ratio", i17);
            r4.G().x("report_freelist_daily_ratio_NewBiz", i16);
        }
        m2.j("MicroMsg.MMDataBase", "checkVacuumRunnable, after get freelist_count, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        long jF2 = fVar.f() - jG;
        m2.j("MicroMsg.MMDataBase", "report vacuum, db.getPath() = " + fVar.j() + ", dbFileSize = " + fVar.f(), null);
        m2.j("MicroMsg.MMDataBase", "dbRealDataSize = " + jF2 + ", freeListSize = " + jG, null);
        boolean z16 = jF2 < j17 && jG > 209715200;
        m2.j("MicroMsg.MMDataBase", "willVacuum = " + z16, null);
        if (z16) {
            k kVar = new k(this, strSubstring);
            boolean z17 = s9.f183780a;
            r9 r9Var = r9.f183764d;
            m2.j("MicroMsg.SilentTask", "executeSqlSilently runnable, name = ".concat("Vacuum-Task"), null);
            s9.f183781b.add(new q9(kVar, "Vacuum-Task", r9Var));
        }
    }
}
