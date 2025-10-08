package f73;

import android.database.Cursor;
import com.tencent.mm.plugin.report.kvdata.BDStatusInfo;
import com.tencent.mm.plugin.report.kvdata.TableInfo;
import com.tencent.mm.plugin.report.kvdata.log_14375;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f226500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f226501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226502f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f226503g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f226504h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f226505i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g2 f226506m;

    public p1(g2 g2Var, long j16, long j17, long j18, long j19, long j26, long j27) {
        this.f226506m = g2Var;
        this.f226500d = j16;
        this.f226501e = j17;
        this.f226502f = j18;
        this.f226503g = j19;
        this.f226504h = j26;
        this.f226505i = j27;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.vfs.x1 x1VarM;
        com.tencent.mm.vfs.x1 x1VarM2;
        long j16;
        log_14375 log_14375Var;
        long j17;
        long j18;
        long j19;
        long j26;
        String str;
        try {
            log_14375 log_14375Var2 = new log_14375();
            log_14375Var2.type_ = 1;
            BDStatusInfo bDStatusInfo = new BDStatusInfo();
            log_14375Var2.dbStatusInfo_ = bDStatusInfo;
            rg0.j1.i();
            z7 z7VarA = z7.a(rg0.j1.u().g());
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            long j27 = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L;
            bDStatusInfo.mmDBSize_ = j27;
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.i();
            sb6.append(rg0.j1.u().h());
            sb6.append("SnsMicroMsg.db");
            z7 z7VarA2 = z7.a(sb6.toString());
            String str3 = z7VarA2.f199965f;
            if (str3 != null) {
                String strK2 = e8.k(str3, false, false);
                if (!str3.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
            long j28 = (z2VarO2.a() && (x1VarM2 = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) ? x1VarM2.f199919c : 0L;
            bDStatusInfo.snsDBSize_ = j28;
            StringBuilder sb7 = new StringBuilder();
            rg0.j1.i();
            sb7.append(rg0.j1.u().h());
            sb7.append("enFavorite.db");
            z7 z7VarA3 = z7.a(sb7.toString());
            String str4 = z7VarA3.f199965f;
            if (str4 != null) {
                String strK3 = e8.k(str4, false, false);
                if (!str4.equals(strK3)) {
                    z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                }
            }
            z2 z2VarO3 = a3.f199467a.o(z7VarA3, null);
            if (z2VarO3.a()) {
                com.tencent.mm.vfs.x1 x1VarM3 = z2VarO3.f199952a.m(z2VarO3.f199953b);
                j16 = x1VarM3 == null ? 0L : x1VarM3.f199919c;
            } else {
                j16 = 0;
            }
            bDStatusInfo.favDBSize_ = j16;
            long j29 = j28;
            long j36 = j16;
            this.f226506m.Ca(4, j27, this.f226500d);
            this.f226506m.Ca(128, j36, this.f226501e);
            String str5 = j27 + ";" + j29 + ";" + j36;
            rg0.j1.i();
            xu4.a0 a0Var = rg0.j1.u().f345459f;
            if (a0Var == null || !a0Var.z()) {
                log_14375Var = log_14375Var2;
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportDBInfo db is not open!", null);
                j17 = 0;
                j18 = 0;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Cursor cursorA = a0Var.a("PRAGMA freelist_count", null, 0);
                long j37 = 0;
                if (cursorA != null) {
                    while (cursorA.moveToNext()) {
                        j37 = cursorA.getLong(0);
                    }
                    cursorA.close();
                }
                m2.j("MicroMsg.SubCoreBaseMonitor", "freeListCount = " + j37, null);
                ArrayList arrayList = new ArrayList();
                Cursor cursorA2 = a0Var.a("SELECT name FROM sqlite_master WHERE type='table'", null, 2);
                if (cursorA2 != null) {
                    int columnIndex = cursorA2.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    while (cursorA2.moveToNext()) {
                        arrayList.add(cursorA2.getString(columnIndex));
                        j37 = j37;
                    }
                    j19 = j37;
                    cursorA2.close();
                } else {
                    j19 = j37;
                }
                String str6 = str5 + ";" + arrayList.size();
                bDStatusInfo.mmDBTableCount_ = arrayList.size();
                LinkedList<TableInfo> linkedList = new LinkedList<>();
                bDStatusInfo.tableList_ = linkedList;
                Iterator it = arrayList.iterator();
                String str7 = str6;
                j18 = 0;
                while (it.hasNext()) {
                    String str8 = (String) it.next();
                    Iterator it5 = it;
                    StringBuilder sb8 = new StringBuilder();
                    log_14375 log_14375Var3 = log_14375Var2;
                    sb8.append("select count(*) from ");
                    sb8.append(str8);
                    Cursor cursorA3 = a0Var.a(sb8.toString(), null, 2);
                    if (cursorA3 != null) {
                        long j38 = cursorA3.moveToFirst() ? cursorA3.getLong(0) : 0L;
                        cursorA3.close();
                        j26 = j38;
                    } else {
                        j26 = 0;
                    }
                    j18 += j26;
                    xu4.a0 a0Var2 = a0Var;
                    String str9 = str7 + ";" + str8 + ":" + j26;
                    TableInfo tableInfo = new TableInfo();
                    tableInfo.name_ = str8;
                    tableInfo.count_ = j26;
                    linkedList.add(tableInfo);
                    if (StateEvent.Name.MESSAGE.equals(str8)) {
                        str = str9;
                        this.f226506m.Ca(8, j26, this.f226502f);
                    } else {
                        str = str9;
                        if ("rconversation".equals(str8)) {
                            this.f226506m.Ca(16, j26, this.f226503g);
                        } else if ("rcontact".equals(str8)) {
                            this.f226506m.Ca(32, j26, this.f226504h);
                        } else if ("chatroom".equals(str8)) {
                            this.f226506m.Ca(64, j26, this.f226505i);
                        }
                    }
                    it = it5;
                    log_14375Var2 = log_14375Var3;
                    a0Var = a0Var2;
                    str7 = str;
                }
                log_14375Var = log_14375Var2;
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportDBInfo dump all table count %d last %d", Integer.valueOf(arrayList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                str5 = str7;
                j17 = j19;
            }
            r4.G().y("storage_heavy_user_db_total_count", j18);
            r4.G().A("storage_heavy_user_db_table_result", str5);
            r4.G().y("storage_heavy_user_db_freelist_count", j17);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.g(13778, false, false, true, 1, 1, str5);
            g0Var.g(13778, false, false, true, 1, 2, Long.valueOf(j29));
            g0Var.H(14375, log_14375Var, false, false);
            g0Var.idkeyStat(418L, 3L, 1L, true);
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportDBInfo result[%s]", str5);
        } catch (Exception e16) {
            m2.n("MicroMsg.SubCoreBaseMonitor", e16, "reportDBInfo err!", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(418L, 4L, 1L, true);
        }
    }
}
