package com.tencent.mm.plugin.sns.model;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.qg;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.database.SQLiteDatabase;
import gl.na;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.regex.Matcher;

@cv4.b(dependencies = {gw1.i.class})
/* loaded from: classes4.dex */
public final class l4 extends bv4.w implements cw3.l0 {
    public static int Y;
    public static final HashMap Z;

    /* renamed from: l1 */
    public static final int f154644l1;

    /* renamed from: p0 */
    public static com.tencent.mm.sdk.platformtools.q3 f154645p0;

    /* renamed from: p1 */
    public static Point f154646p1;

    /* renamed from: q1 */
    public static boolean f154647q1;

    /* renamed from: x0 */
    public static final int f154648x0;

    /* renamed from: y0 */
    public static final int f154649y0;
    public i4 A;
    public com.tencent.mm.plugin.sns.storage.q2 B;
    public com.tencent.mm.plugin.sns.storage.o2 C;
    public d6 D;
    public m0 E;
    public x7 F;
    public com.tencent.mm.plugin.sns.ui.e8 G;
    public ex3.d H;
    public ex3.e I;

    /* renamed from: J */
    public b7 f154650J;
    public k6 K;
    public com.tencent.mm.plugin.sns.storage.f2 L;
    public mt3.i1 M;
    public fw3.a P;
    public oy3.c Q;
    public n7 U;
    public final IListener W;
    public final IListener X;

    /* renamed from: i */
    public com.tencent.mm.plugin.sns.storage.k2 f154656i;

    /* renamed from: m */
    public com.tencent.mm.plugin.sns.storage.h2 f154657m;

    /* renamed from: n */
    public com.tencent.mm.plugin.sns.storage.a2 f154658n;

    /* renamed from: o */
    public com.tencent.mm.plugin.sns.storage.v0 f154659o;

    /* renamed from: p */
    public com.tencent.mm.plugin.sns.storage.f0 f154660p;

    /* renamed from: q */
    public com.tencent.mm.plugin.sns.storage.w2 f154661q;

    /* renamed from: r */
    public com.tencent.mm.plugin.sns.storage.d0 f154662r;

    /* renamed from: s */
    public com.tencent.mm.plugin.sns.storage.s0 f154663s;

    /* renamed from: t */
    public com.tencent.mm.plugin.sns.storage.l0 f154664t;

    /* renamed from: u */
    public i1 f154665u;

    /* renamed from: v */
    public com.tencent.mm.plugin.sns.storage.z1 f154666v;

    /* renamed from: w */
    public com.tencent.mm.plugin.sns.storage.v1 f154667w;

    /* renamed from: x */
    public com.tencent.mm.plugin.sns.storage.r1 f154668x;

    /* renamed from: y */
    public com.tencent.mm.plugin.sns.storage.m2 f154669y;

    /* renamed from: z */
    public com.tencent.mm.plugin.sns.storage.x1 f154670z;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.q3 f154651d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: e */
    public final ExecutorService[] f154652e = {null};

    /* renamed from: f */
    public final ExecutorService[] f154653f = {null};

    /* renamed from: g */
    public final ExecutorService[] f154654g = {null};

    /* renamed from: h */
    public final ExecutorService[] f154655h = {null};
    public final h6 N = new h6();
    public final byte[] R = new byte[0];
    public volatile boolean S = false;
    public final byte[] T = new byte[0];
    public final com.tencent.mm.sdk.platformtools.r4 V = com.tencent.mm.sdk.platformtools.r4.H("sns_core_db_damage_record");

    static {
        HashMap map = new HashMap();
        Z = map;
        f154648x0 = 103;
        f154649y0 = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aaw);
        f154644l1 = 712;
        f154646p1 = new Point();
        map.put(-838549946, new w4());
        map.put(657748297, new z4());
        map.put(936699413, new a5());
        map.put(2017039304, new b5());
        map.put(1438482882, new c5());
        map.put(481637147, new d5());
        map.put(705018933, new e5());
        map.put(705018933, new f5());
        map.put(-106609422, new g5());
        map.put(-1101647464, new m4());
        map.put(1820255062, new n4());
        map.put(2010687871, new o4());
        map.put(1221165350, new p4());
        map.put(1091255064, new q4());
        map.put(658091182, new r4());
        map.put(584924793, new s4());
        map.put(297855733, new t4());
        f154647q1 = false;
    }

    public l4() {
        final rg0.b bVar = rg0.j1.b().f345549g;
        this.W = new IListener<BeforeAggressiveCleanCacheEvent>(this, bVar) { // from class: com.tencent.mm.plugin.sns.model.SnsCore$22
            {
                this.__eventId = 1489935310;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$22");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$22");
                if ((((BeforeAggressiveCleanCacheEvent) iEvent).f51346g.f213888a & 2) != 0 && "1".equals(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_clean_include_snsdb", "1"))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "Before clean cache, copy ad table", null);
                    String str = rg0.j1.u().h() + "SnsMicroMsg2.db";
                    for (String str2 : xu4.b.f427784c) {
                        com.tencent.mm.vfs.w6.h(str + str2);
                    }
                    com.tencent.mm.plugin.sns.storage.k2 k2VarFa = l4.Fa();
                    k2VarFa.getClass();
                    SnsMethodCalculate.markStartTimeMs("getInnerDB", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
                    SnsMethodCalculate.markEndTimeMs("getInnerDB", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
                    ht4.i0 i0Var = k2VarFa.f156312a;
                    if (i0Var instanceof xu4.z) {
                        Database innerDB = ((xu4.z) i0Var).f427856a.getInnerDB();
                        Database database = new Database(str);
                        try {
                            xu4.b.a(innerDB, database, "adsnsinfo", 0, true, true, null, null, null);
                            xu4.b.a(innerDB, database, na.TABLE_NAME, 0, true, true, null, "SELECT * FROM SnsInfo ORDER BY createTime DESC LIMIT 30", null);
                            xu4.b.a(innerDB, database, "SnsComment", 0, true, true, null, null, null);
                            xu4.b.a(innerDB, database, "SnsCover", 0, true, true, null, "SELECT * FROM SnsCover WHERE userName = '" + rg0.j1.b().k() + "'", null);
                            xu4.b.a(innerDB, database, "snsExtInfo3", 0, true, true, null, null, null);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCore", e16, "Cannot save database for clean", new Object[0]);
                        }
                        database.close();
                    } else {
                        SQLiteDatabase sQLiteDatabaseR = ((xu4.a0) i0Var).r();
                        try {
                            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(str, (SQLiteDatabase.CursorFactory) null, true);
                            try {
                                xu4.b.b(sQLiteDatabaseR, sQLiteDatabaseOpenOrCreateDatabase, "adsnsinfo", 0, true, true, null, null, null);
                                xu4.b.b(sQLiteDatabaseR, sQLiteDatabaseOpenOrCreateDatabase, na.TABLE_NAME, 0, true, true, null, "SELECT * FROM SnsInfo ORDER BY createTime DESC LIMIT 30", null);
                                xu4.b.b(sQLiteDatabaseR, sQLiteDatabaseOpenOrCreateDatabase, "SnsComment", 0, true, true, null, null, null);
                                xu4.b.b(sQLiteDatabaseR, sQLiteDatabaseOpenOrCreateDatabase, "SnsCover", 0, true, true, null, "SELECT * FROM SnsCover WHERE userName = '" + rg0.j1.b().k() + "'", null);
                                xu4.b.b(sQLiteDatabaseR, sQLiteDatabaseOpenOrCreateDatabase, "snsExtInfo3", 0, true, true, null, null, null);
                                sQLiteDatabaseOpenOrCreateDatabase.close();
                            } finally {
                            }
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCore", e17, "Cannot save database for clean", new Object[0]);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "Done copy ad table", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$22");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$22");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$22");
                return false;
            }
        };
        final rg0.b bVar2 = rg0.j1.b().f345549g;
        this.X = new IListener<AggressiveCleanCacheEvent>(bVar2) { // from class: com.tencent.mm.plugin.sns.model.SnsCore$23
            {
                this.__eventId = 1843821197;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                androidx.lifecycle.c1 c1VarA;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$23");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$23");
                if ((((AggressiveCleanCacheEvent) iEvent).f51318g.f213454a & 2) != 0 && "1".equals(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_clean_include_snsdb", "1"))) {
                    l4 l4Var = this.f154245d;
                    int i16 = l4.Y;
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsCore");
                    com.tencent.mm.plugin.sns.storage.k2 k2Var = l4Var.f154656i;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsCore");
                    if (k2Var != null) {
                        k2Var.close();
                    }
                    String strH = rg0.j1.u().h();
                    String str = strH + "SnsMicroMsg2.db";
                    String str2 = strH + "SnsMicroMsg.db";
                    for (String str3 : xu4.b.f427784c) {
                        com.tencent.mm.vfs.w6.y(str + str3, str2 + str3, false);
                    }
                    l4 l4Var2 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var2.f154656i = null;
                    SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var3 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var3.f154657m = null;
                    SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var4 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var4.f154658n = null;
                    SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var5 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var5.f154659o = null;
                    SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var6 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var6.f154660p = null;
                    SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var7 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var7.f154661q = null;
                    SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var8 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var8.f154662r = null;
                    SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var9 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var9.f154663s = null;
                    SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var10 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var10.f154664t = null;
                    SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var11 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var11.f154666v = null;
                    SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var12 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1102", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var12.f154667w = null;
                    SnsMethodCalculate.markEndTimeMs("access$1102", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var13 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var13.f154668x = null;
                    SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var14 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var14.f154669y = null;
                    SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var15 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var15.f154670z = null;
                    SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var16 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var16.B = null;
                    SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var17 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var17.C = null;
                    SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4 l4Var18 = this.f154245d;
                    SnsMethodCalculate.markStartTimeMs("access$1702", "com.tencent.mm.plugin.sns.model.SnsCore");
                    l4Var18.L = null;
                    SnsMethodCalculate.markEndTimeMs("access$1702", "com.tencent.mm.plugin.sns.model.SnsCore");
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    pz3.g gVar = (pz3.g) c1VarA;
                    gVar.onCleared();
                    gVar.f372758g = l4.Fa();
                    l4.cb().a();
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$23");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$23");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SnsCore$23");
                return false;
            }
        };
    }

    public static void Ad(final Activity activity) {
        String localClassName;
        SnsMethodCalculate.markStartTimeMs("handleSnsDBDamage", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_db_damage_show_dialog, true)) {
            SnsMethodCalculate.markEndTimeMs("handleSnsDBDamage", "com.tencent.mm.plugin.sns.model.SnsCore");
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "BuildInfo.IS_FLAVOR_RED = false", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "BuildInfo.DEBUG = false", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "WeChatEnvironment.isCoolassistEnv() = " + v9.f182561c, null);
        Ca();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "getCore().isDBDamage = false", null);
        StringBuilder sb6 = new StringBuilder("USERINFO_SNS_USE_DB_DAMAGE_DIALOG_INT_SYNC = ");
        boolean z16 = false;
        sb6.append(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_USE_DB_DAMAGE_DIALOG_INT_SYNC, 0));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("isSnsDBDamage", "com.tencent.mm.plugin.sns.model.SnsCore");
        boolean zM = Fa().m();
        SnsMethodCalculate.markEndTimeMs("isSnsDBDamage", "com.tencent.mm.plugin.sns.model.SnsCore");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "cost = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", snsDbDamage = " + zM, null);
        boolean z17 = zM;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_db_damage_init_max_try_count, 3);
        if (Ca().V.getBoolean("damage_is_fail_last_key", false)) {
            int i16 = Ca().V.getInt("damage_restart_count_key", 0);
            String string = Ca().V.getString("damage_activity_key", "");
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCore", "db damage un recovery", null);
                if (i16 >= iSa) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27569, Integer.valueOf(i16), string, "restart over count", String.valueOf(iSa), "", "", "");
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCore", "db damage restart over count, restartCount = " + i16 + ", maxRestartCount = " + iSa, null);
                    Ca().V.putInt("damage_restart_count_key", i16 + 1);
                }
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27569, Integer.valueOf(i16), string, "recovery_success", "", "", "", "");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "db damage recovery, report and clear mmkv, atyName = " + string + ", restartCount = " + i16, null);
                Ca().V.putInt("damage_restart_count_key", 0);
                Ca().V.putString("damage_activity_key", "");
                Ca().V.putBoolean("damage_is_fail_last_key", false);
            }
            z16 = z17;
        } else {
            z16 = z17;
        }
        if (z16) {
            String string2 = Ca().V.getString("damage_activity_key", "");
            if (string2.equals("")) {
                localClassName = activity.getLocalClassName();
            } else {
                localClassName = string2 + ", " + activity.getLocalClassName();
            }
            Ca().V.putString("damage_activity_key", localClassName);
            Ca().V.putBoolean("damage_is_fail_last_key", true);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
            r1Var.g(com.tencent.mm.sdk.platformtools.a3.j(R.string.jct));
            r1Var.j(com.tencent.mm.sdk.platformtools.a3.j(R.string.apj));
            r1Var.i(new l4$$a());
            r1Var.n(com.tencent.mm.sdk.platformtools.a3.j(R.string.j9x));
            r1Var.l(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.plugin.sns.model.l4$$b
                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z18, String str2) {
                    Activity activity2 = activity;
                    SnsMethodCalculate.markStartTimeMs("lambda$handleSnsDBDamage$1", "com.tencent.mm.plugin.sns.model.SnsCore");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "[positiveClick]:click reset wechat", null);
                    if (z18) {
                        int i17 = l4.Ca().V.getInt("damage_restart_count_key", 0);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "get db damage restart count = " + i17, null);
                        l4.Ca().V.putInt("damage_restart_count_key", i17 + 1);
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageName(), "com.tencent.mm.process.KillProcessHelperActivity"));
                        intent.addFlags(268435456);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/SnsCore", "lambda$handleSnsDBDamage$1", "(Landroid/app/Activity;ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        activity2.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(activity2, "com/tencent/mm/plugin/sns/model/SnsCore", "lambda$handleSnsDBDamage$1", "(Landroid/app/Activity;ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        com.tencent.mm.ui.widget.dialog.r3.g(activity2, com.tencent.mm.sdk.platformtools.a3.j(R.string.jcd), false, 3, null).show();
                        activity2.overridePendingTransition(0, 0);
                    }
                    SnsMethodCalculate.markEndTimeMs("lambda$handleSnsDBDamage$1", "com.tencent.mm.plugin.sns.model.SnsCore");
                }
            });
            r1Var.o();
        }
        SnsMethodCalculate.markEndTimeMs("handleSnsDBDamage", "com.tencent.mm.plugin.sns.model.SnsCore");
    }

    public static com.tencent.mm.plugin.sns.storage.v0 Ba() {
        SnsMethodCalculate.markStartTimeMs("getAdSnsInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154659o == null) {
            Ca().f154659o = new com.tencent.mm.plugin.sns.storage.v0(Fa());
        }
        com.tencent.mm.plugin.sns.storage.v0 v0Var = Ca().f154659o;
        SnsMethodCalculate.markEndTimeMs("getAdSnsInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        return v0Var;
    }

    public static l4 Ca() {
        SnsMethodCalculate.markStartTimeMs("getCore", "com.tencent.mm.plugin.sns.model.SnsCore");
        l4 l4Var = (l4) bv4.n0.c(l4.class);
        l4Var.Cd();
        SnsMethodCalculate.markEndTimeMs("getCore", "com.tencent.mm.plugin.sns.model.SnsCore");
        return l4Var;
    }

    public static String Db() {
        SnsMethodCalculate.markStartTimeMs("getSnsAdPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        ((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsAdPath", "com.tencent.mm.plugin.sns.PluginSns");
        String str = rg0.j1.u().e() + "sns/sns_ad//";
        SnsMethodCalculate.markEndTimeMs("getSnsAdPath", "com.tencent.mm.plugin.sns.PluginSns");
        SnsMethodCalculate.markEndTimeMs("getSnsAdPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        return str;
    }

    public static boolean Ed() {
        SnsMethodCalculate.markStartTimeMs("isDownloadUseWxamImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
            SnsMethodCalculate.markEndTimeMs("isDownloadUseWxamImg", "com.tencent.mm.plugin.sns.model.SnsCore");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "isDownloadUseWxamImg: hevc not support", null);
        SnsMethodCalculate.markEndTimeMs("isDownloadUseWxamImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return false;
    }

    public static com.tencent.mm.plugin.sns.storage.k2 Fa() {
        SnsMethodCalculate.markStartTimeMs("getDataDB", "com.tencent.mm.plugin.sns.model.SnsCore");
        l4 l4VarCa = Ca();
        SnsMethodCalculate.markStartTimeMs("initDbOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (rg0.j1.a()) {
            synchronized (l4VarCa.R) {
                try {
                    if (l4VarCa.f154656i != null) {
                        SnsMethodCalculate.markEndTimeMs("initDbOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "getCore need reset DB now " + Thread.currentThread().getName() + " " + Thread.currentThread().getId() + " " + l4VarCa.hashCode(), null);
                        ImproveDataUIC.f158985r.getClass();
                        SnsMethodCalculate.markStartTimeMs("triggerInit", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
                        SnsMethodCalculate.markEndTimeMs("triggerInit", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
                        l4VarCa.Ld();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "resetdb done", null);
                        SnsMethodCalculate.markEndTimeMs("initDbOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("initDbOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
                    throw th6;
                }
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("initDbOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
        }
        com.tencent.mm.plugin.sns.storage.k2 k2Var = Ca().f154656i;
        SnsMethodCalculate.markEndTimeMs("getDataDB", "com.tencent.mm.plugin.sns.model.SnsCore");
        return k2Var;
    }

    public static boolean Fd() {
        SnsMethodCalculate.markStartTimeMs("isInValid", "com.tencent.mm.plugin.sns.model.SnsCore");
        Ca();
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.model.SnsCore");
        boolean zM = rg0.j1.b().m();
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.model.SnsCore");
        boolean z16 = !zM;
        SnsMethodCalculate.markEndTimeMs("isInValid", "com.tencent.mm.plugin.sns.model.SnsCore");
        return z16;
    }

    public static i4 Hb() {
        SnsMethodCalculate.markStartTimeMs("getSnsAsyncQueueMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().A == null) {
            l4 l4VarCa = Ca();
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.i();
            sb6.append(rg0.j1.u().h());
            sb6.append("snsAsyncQueue.data");
            l4VarCa.A = new i4(sb6.toString());
        }
        i4 i4Var = Ca().A;
        SnsMethodCalculate.markEndTimeMs("getSnsAsyncQueueMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        return i4Var;
    }

    public static ExecutorService Ia() {
        SnsMethodCalculate.markStartTimeMs("getDecodeExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (Ca().f154653f[0] == null) {
            synchronized (Ca().f154653f) {
                try {
                    if (Ca().f154653f[0] == null) {
                        Ca().f154653f[0] = ((rd5.t0) rd5.t0.f344539d).n("SnsCore_thumbDecode_handler", 6, 6, new LinkedBlockingQueue());
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getDecodeExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
                    throw th6;
                }
            }
        }
        ExecutorService executorService = Ca().f154653f[0];
        SnsMethodCalculate.markEndTimeMs("getDecodeExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        return executorService;
    }

    public static fw3.a Jb() {
        SnsMethodCalculate.markStartTimeMs("getSnsCleanStorageManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().P == null) {
            Ca().P = new fw3.a();
        }
        fw3.a aVar = Ca().P;
        SnsMethodCalculate.markEndTimeMs("getSnsCleanStorageManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        return aVar;
    }

    public static d6 Jc() {
        SnsMethodCalculate.markStartTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().D == null) {
            Ca().D = new d6();
        }
        d6 d6Var = Ca().D;
        SnsMethodCalculate.markEndTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.model.SnsCore");
        return d6Var;
    }

    public static boolean Jd() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("isUseHevcImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (!((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "isUseHevcImg: hevc not support", null);
            SnsMethodCalculate.markEndTimeMs("isUseHevcImg", "com.tencent.mm.plugin.sns.model.SnsCore");
            return false;
        }
        SharedPreferences sharedPreferencesC = com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, "sp_sns_dynswitch_stg", 4, false);
        if (sharedPreferencesC.contains("st_sw_use_vcodec_img")) {
            z16 = sharedPreferencesC.getBoolean("st_sw_use_vcodec_img", false);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCore", "isUseVCodecImg: %b (set statically outside)", Boolean.valueOf(z16));
        } else {
            z16 = sharedPreferencesC.getBoolean("sw_use_vcodec_img", false);
        }
        SnsMethodCalculate.markEndTimeMs("isUseHevcImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return z16;
    }

    public static ExecutorService Ka() {
        SnsMethodCalculate.markStartTimeMs("getFileExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (Ca().f154652e[0] == null) {
            synchronized (Ca().f154652e) {
                try {
                    if (Ca().f154652e[0] == null) {
                        Ca().f154652e[0] = ((rd5.t0) rd5.t0.f344539d).o("SnsCore#File");
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getFileExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
                    throw th6;
                }
            }
        }
        ExecutorService executorService = Ca().f154652e[0];
        SnsMethodCalculate.markEndTimeMs("getFileExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        return executorService;
    }

    public static boolean Kd() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("isUseWxpcImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (!((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "isUseWxpcImg: hevc not support", null);
            SnsMethodCalculate.markEndTimeMs("isUseWxpcImg", "com.tencent.mm.plugin.sns.model.SnsCore");
            return false;
        }
        SharedPreferences sharedPreferencesC = com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, "sp_sns_dynswitch_stg", 4, false);
        if (sharedPreferencesC.contains("st_sw_use_wxpc_img")) {
            z16 = sharedPreferencesC.getBoolean("st_sw_use_wxpc_img", false);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCore", "isUseWxpcImg: %b (set statically outside)", Boolean.valueOf(z16));
        } else {
            z16 = sharedPreferencesC.getBoolean("sw_use_wxpc_img", false);
        }
        SnsMethodCalculate.markEndTimeMs("isUseWxpcImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return z16;
    }

    public static String Ma() {
        SnsMethodCalculate.markStartTimeMs("getFileSys", "com.tencent.mm.plugin.sns.model.SnsCore");
        SnsMethodCalculate.markEndTimeMs("getFileSys", "com.tencent.mm.plugin.sns.model.SnsCore");
        return "";
    }

    public static oy3.c Mb() {
        SnsMethodCalculate.markStartTimeMs("getSnsCmtImageUploadMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().Q == null) {
            Ca().Q = new oy3.c();
        }
        oy3.c cVar = Ca().Q;
        SnsMethodCalculate.markEndTimeMs("getSnsCmtImageUploadMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        return cVar;
    }

    public static com.tencent.mm.plugin.sns.storage.m2 Mc() {
        SnsMethodCalculate.markStartTimeMs("getSnsTagInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154669y == null) {
            Ca().f154669y = new com.tencent.mm.plugin.sns.storage.m2(Fa());
        }
        com.tencent.mm.plugin.sns.storage.m2 m2Var = Ca().f154669y;
        SnsMethodCalculate.markEndTimeMs("getSnsTagInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return m2Var;
    }

    public static void Md(Point point) {
        SnsMethodCalculate.markStartTimeMs("setScreenSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        f154646p1 = point;
        SnsMethodCalculate.markEndTimeMs("setScreenSize", "com.tencent.mm.plugin.sns.model.SnsCore");
    }

    public static i1 Na() {
        SnsMethodCalculate.markStartTimeMs("getImageLoader", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154665u == null) {
            Ca().f154665u = new i1();
        }
        i1 i1Var = Ca().f154665u;
        SnsMethodCalculate.markEndTimeMs("getImageLoader", "com.tencent.mm.plugin.sns.model.SnsCore");
        return i1Var;
    }

    public static b7 Nc() {
        SnsMethodCalculate.markStartTimeMs("getSnsUnreadTipManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154650J == null) {
            Ca().f154650J = new b7();
        }
        b7 b7Var = Ca().f154650J;
        SnsMethodCalculate.markEndTimeMs("getSnsUnreadTipManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        return b7Var;
    }

    public static ExecutorService Pa() {
        SnsMethodCalculate.markStartTimeMs("getMediaExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (Ca().f154654g[0] == null) {
            synchronized (Ca().f154654g) {
                try {
                    if (Ca().f154654g[0] == null) {
                        Ca().f154654g[0] = ((rd5.t0) rd5.t0.f344539d).n("SnsCore_CDNDownload_handler", 6, 6, new LinkedBlockingQueue());
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getMediaExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
                    throw th6;
                }
            }
        }
        ExecutorService executorService = Ca().f154654g[0];
        SnsMethodCalculate.markEndTimeMs("getMediaExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        return executorService;
    }

    public static com.tencent.mm.plugin.sns.storage.r1 Qb() {
        SnsMethodCalculate.markStartTimeMs("getSnsCommentStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154668x == null) {
            l4 l4VarCa = Ca();
            Ca();
            l4VarCa.f154668x = new com.tencent.mm.plugin.sns.storage.r1(Fa());
        }
        com.tencent.mm.plugin.sns.storage.r1 r1Var = Ca().f154668x;
        SnsMethodCalculate.markEndTimeMs("getSnsCommentStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return r1Var;
    }

    public static int Ra() {
        SnsMethodCalculate.markStartTimeMs("getMultiThumbDisplaySize", "com.tencent.mm.plugin.sns.model.SnsCore");
        int iB = (hb().x - is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, f154648x0)) / 3;
        int i16 = f154649y0;
        if (iB > i16) {
            iB = i16;
        }
        if (iB > 10) {
            SnsMethodCalculate.markEndTimeMs("getMultiThumbDisplaySize", "com.tencent.mm.plugin.sns.model.SnsCore");
            return iB;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCore", "can not get multiThumbDisplaySize or the multiThumbDisplaySize < 10", null);
        SnsMethodCalculate.markEndTimeMs("getMultiThumbDisplaySize", "com.tencent.mm.plugin.sns.model.SnsCore");
        return 150;
    }

    public static com.tencent.mm.plugin.sns.storage.v1 Rb() {
        SnsMethodCalculate.markStartTimeMs("getSnsCoverStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154667w == null) {
            l4 l4VarCa = Ca();
            Ca();
            l4VarCa.f154667w = new com.tencent.mm.plugin.sns.storage.v1(Fa());
        }
        com.tencent.mm.plugin.sns.storage.v1 v1Var = Ca().f154667w;
        SnsMethodCalculate.markEndTimeMs("getSnsCoverStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return v1Var;
    }

    public static h6 Sa() {
        SnsMethodCalculate.markStartTimeMs("getPreTimelineService", "com.tencent.mm.plugin.sns.model.SnsCore");
        l4 l4VarCa = Ca();
        SnsMethodCalculate.markEndTimeMs("getPreTimelineService", "com.tencent.mm.plugin.sns.model.SnsCore");
        return l4VarCa.N;
    }

    public static com.tencent.mm.storage.h7 Ta() {
        SnsMethodCalculate.markStartTimeMs("getRcontactStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.i();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        SnsMethodCalculate.markEndTimeMs("getRcontactStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return o3VarFa;
    }

    public static x7 Vc() {
        SnsMethodCalculate.markStartTimeMs("getSnsUploadManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().F == null) {
            Ca().F = new x7();
        }
        x7 x7Var = Ca().F;
        SnsMethodCalculate.markEndTimeMs("getSnsUploadManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        return x7Var;
    }

    public static int Wc() {
        SnsMethodCalculate.markStartTimeMs("getSnsUserPageShowThumbSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        float f16 = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a).f196354a * 0.22f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "getSnsUserPageShowThumbSize >> %f", Float.valueOf(f16));
        int i16 = f154644l1;
        if (f16 > i16) {
            f16 = i16;
        }
        int i17 = (int) f16;
        SnsMethodCalculate.markEndTimeMs("getSnsUserPageShowThumbSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        return i17;
    }

    public static m0 Zb() {
        SnsMethodCalculate.markStartTimeMs("getSnsDownManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().E == null) {
            Ca().E = new m0();
        }
        m0 m0Var = Ca().E;
        SnsMethodCalculate.markEndTimeMs("getSnsDownManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        return m0Var;
    }

    public static com.tencent.mm.plugin.sns.ui.e8 cb() {
        SnsMethodCalculate.markStartTimeMs("getResumeControl", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().G == null) {
            Ca().G = new com.tencent.mm.plugin.sns.ui.e8();
        }
        com.tencent.mm.plugin.sns.ui.e8 e8Var = Ca().G;
        SnsMethodCalculate.markEndTimeMs("getResumeControl", "com.tencent.mm.plugin.sns.model.SnsCore");
        return e8Var;
    }

    public static n7 dd() {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoService", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().U == null) {
            Ca().U = new n7();
        }
        n7 n7Var = Ca().U;
        SnsMethodCalculate.markEndTimeMs("getSnsVideoService", "com.tencent.mm.plugin.sns.model.SnsCore");
        return n7Var;
    }

    public static String fa() {
        SnsMethodCalculate.markStartTimeMs("getAccPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        rg0.j1.i();
        String strE = rg0.j1.u().e();
        SnsMethodCalculate.markEndTimeMs("getAccPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        return strE;
    }

    public static String ga() {
        SnsMethodCalculate.markStartTimeMs("getAccSnsPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        String strAa = ((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).aa();
        SnsMethodCalculate.markEndTimeMs("getAccSnsPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        return strAa;
    }

    public static com.tencent.mm.plugin.sns.storage.x1 gc() {
        SnsMethodCalculate.markStartTimeMs("getSnsDraftStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154670z == null) {
            Ca().f154670z = new com.tencent.mm.plugin.sns.storage.x1(Fa());
        }
        com.tencent.mm.plugin.sns.storage.x1 x1Var = Ca().f154670z;
        SnsMethodCalculate.markEndTimeMs("getSnsDraftStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return x1Var;
    }

    public static Point hb() {
        SnsMethodCalculate.markStartTimeMs("getScreenSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (f154646p1.x == 0) {
            WindowManager windowManager = (WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            Point point = f154646p1;
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
        }
        Point point2 = f154646p1;
        SnsMethodCalculate.markEndTimeMs("getScreenSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        return point2;
    }

    public static com.tencent.mm.plugin.sns.storage.z1 hc() {
        SnsMethodCalculate.markStartTimeMs("getSnsExtStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154666v == null) {
            l4 l4VarCa = Ca();
            Ca();
            l4VarCa.f154666v = new com.tencent.mm.plugin.sns.storage.z1(Fa(), new o5());
        }
        com.tencent.mm.plugin.sns.storage.z1 z1Var = Ca().f154666v;
        SnsMethodCalculate.markEndTimeMs("getSnsExtStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return z1Var;
    }

    public static com.tencent.mm.plugin.sns.storage.a2 ic() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154658n == null) {
            Ca().f154658n = new com.tencent.mm.plugin.sns.storage.a2(Fa());
        }
        com.tencent.mm.plugin.sns.storage.a2 a2Var = Ca().f154658n;
        SnsMethodCalculate.markEndTimeMs("getSnsInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        return a2Var;
    }

    public static com.tencent.mm.plugin.sns.storage.o2 jd() {
        SnsMethodCalculate.markStartTimeMs("getSnsWsFoldDetailStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().C == null) {
            Ca().C = new com.tencent.mm.plugin.sns.storage.o2(Fa());
        }
        com.tencent.mm.plugin.sns.storage.o2 o2Var = Ca().C;
        SnsMethodCalculate.markEndTimeMs("getSnsWsFoldDetailStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return o2Var;
    }

    public static String lb() {
        SnsMethodCalculate.markStartTimeMs("getSelfName", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(2, null);
        SnsMethodCalculate.markEndTimeMs("getSelfName", "com.tencent.mm.plugin.sns.model.SnsCore");
        return str;
    }

    public static mt3.i1 lc() {
        SnsMethodCalculate.markStartTimeMs("getSnsLogMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().M == null) {
            Ca().M = new mt3.i1();
        }
        mt3.i1 i1Var = Ca().M;
        SnsMethodCalculate.markEndTimeMs("getSnsLogMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        return i1Var;
    }

    public static com.tencent.mm.plugin.sns.storage.q2 ld() {
        SnsMethodCalculate.markStartTimeMs("getSnsWsFoldGroupStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().B == null) {
            Ca().B = new com.tencent.mm.plugin.sns.storage.q2(Fa());
        }
        com.tencent.mm.plugin.sns.storage.q2 q2Var = Ca().B;
        SnsMethodCalculate.markEndTimeMs("getSnsWsFoldGroupStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return q2Var;
    }

    public static String ma() {
        SnsMethodCalculate.markStartTimeMs("getAccSnsTmpPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        String strDa = ((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).da();
        SnsMethodCalculate.markEndTimeMs("getAccSnsTmpPath", "com.tencent.mm.plugin.sns.model.SnsCore");
        return strDa;
    }

    public static com.tencent.mm.plugin.sns.storage.h2 mc() {
        SnsMethodCalculate.markStartTimeMs("getSnsMediaStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154657m == null) {
            l4 l4VarCa = Ca();
            Ca();
            l4VarCa.f154657m = new com.tencent.mm.plugin.sns.storage.h2(Fa());
        }
        com.tencent.mm.plugin.sns.storage.h2 h2Var = Ca().f154657m;
        SnsMethodCalculate.markEndTimeMs("getSnsMediaStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        return h2Var;
    }

    public static int ob() {
        SnsMethodCalculate.markStartTimeMs("getSingleThumbDisplayMaxSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (Y <= 0) {
            Y = 200;
            Y = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 200);
        }
        int i16 = Y;
        SnsMethodCalculate.markEndTimeMs("getSingleThumbDisplayMaxSize", "com.tencent.mm.plugin.sns.model.SnsCore");
        return i16;
    }

    public static com.tencent.mm.plugin.sns.storage.f2 qc() {
        SnsMethodCalculate.markStartTimeMs("getSnsReportStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().L == null) {
            Ca().L = new com.tencent.mm.plugin.sns.storage.f2(Fa());
        }
        com.tencent.mm.plugin.sns.storage.f2 f2Var = Ca().L;
        SnsMethodCalculate.markEndTimeMs("getSnsReportStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        return f2Var;
    }

    public static ExecutorService rd() {
        SnsMethodCalculate.markStartTimeMs("getTaskExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (Ca().f154655h[0] == null) {
            synchronized (Ca().f154655h) {
                try {
                    if (Ca().f154655h[0] == null) {
                        Ca().f154655h[0] = ((rd5.t0) rd5.t0.f344539d).o("SnsCore#Task");
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getTaskExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
                    throw th6;
                }
            }
        }
        ExecutorService executorService = Ca().f154655h[0];
        SnsMethodCalculate.markEndTimeMs("getTaskExecutor", "com.tencent.mm.plugin.sns.model.SnsCore");
        return executorService;
    }

    public static com.tencent.mm.plugin.sns.storage.l0 sa() {
        SnsMethodCalculate.markStartTimeMs("getAdDynamicCanvasInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154664t == null) {
            Ca().f154664t = new com.tencent.mm.plugin.sns.storage.l0(Fa());
        }
        com.tencent.mm.plugin.sns.storage.l0 l0Var = Ca().f154664t;
        SnsMethodCalculate.markEndTimeMs("getAdDynamicCanvasInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        return l0Var;
    }

    public static ex3.d sb() {
        SnsMethodCalculate.markStartTimeMs("getSnsAbTestMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().H == null) {
            Ca().H = new ex3.d();
        }
        ex3.d dVar = Ca().H;
        SnsMethodCalculate.markEndTimeMs("getSnsAbTestMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        return dVar;
    }

    public static com.tencent.mm.sdk.platformtools.q3 sd() {
        SnsMethodCalculate.markStartTimeMs("getUIHandler", "com.tencent.mm.plugin.sns.model.SnsCore");
        l4 l4VarCa = Ca();
        SnsMethodCalculate.markEndTimeMs("getUIHandler", "com.tencent.mm.plugin.sns.model.SnsCore");
        return l4VarCa.f154651d;
    }

    public static ex3.e vb() {
        SnsMethodCalculate.markStartTimeMs("getSnsAdAbTestMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().I == null) {
            Ca().I = new ex3.e();
        }
        ex3.e eVar = Ca().I;
        SnsMethodCalculate.markEndTimeMs("getSnsAdAbTestMgr", "com.tencent.mm.plugin.sns.model.SnsCore");
        return eVar;
    }

    public static com.tencent.mm.sdk.platformtools.q3 xd() {
        SnsMethodCalculate.markStartTimeMs("getWorkingHandler", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (f154645p0 == null) {
            f154645p0 = new com.tencent.mm.sdk.platformtools.q3("MicroMsg.SnsCore#WorkingHandler");
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = f154645p0;
        SnsMethodCalculate.markEndTimeMs("getWorkingHandler", "com.tencent.mm.plugin.sns.model.SnsCore");
        return q3Var;
    }

    public static com.tencent.mm.plugin.sns.storage.s0 ya() {
        SnsMethodCalculate.markStartTimeMs("getAdPullRecordsInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().f154663s == null) {
            Ca().f154663s = new com.tencent.mm.plugin.sns.storage.s0(Fa());
        }
        com.tencent.mm.plugin.sns.storage.s0 s0Var = Ca().f154663s;
        SnsMethodCalculate.markEndTimeMs("getAdPullRecordsInfoStorage", "com.tencent.mm.plugin.sns.model.SnsCore");
        return s0Var;
    }

    public static k6 yc() {
        SnsMethodCalculate.markStartTimeMs("getSnsRetryEditTipManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (Ca().K == null) {
            Ca().K = new k6();
        }
        k6 k6Var = Ca().K;
        SnsMethodCalculate.markEndTimeMs("getSnsRetryEditTipManager", "com.tencent.mm.plugin.sns.model.SnsCore");
        return k6Var;
    }

    public final void Cd() {
        SnsMethodCalculate.markStartTimeMs("initDirOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (!rg0.j1.a()) {
            SnsMethodCalculate.markEndTimeMs("initDirOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
            return;
        }
        if (this.S) {
            SnsMethodCalculate.markEndTimeMs("initDirOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
            return;
        }
        synchronized (this.T) {
            try {
                if (!this.S) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "init dir", null);
                    aa();
                    this.S = true;
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("initDirOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("initDirOnDemand", "com.tencent.mm.plugin.sns.model.SnsCore");
    }

    public final void Ld() throws NoSuchAlgorithmException {
        com.tencent.wcdb.compat.SQLiteDatabase sQLiteDatabase;
        Iterator it;
        int i16;
        SnsMethodCalculate.markStartTimeMs("resetDb", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (this.f154656i != null) {
            SnsMethodCalculate.markEndTimeMs("resetDb", "com.tencent.mm.plugin.sns.model.SnsCore");
            return;
        }
        rg0.j1.i();
        String str = rg0.j1.u().h() + "SnsMicroMsg.db";
        boolean z16 = !"0".equals(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_sns_use_wcdb2", "0"));
        HashMap map = Z;
        int i17 = 0;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "USE NEW WCDB", null);
            xu4.z zVar = new xu4.z(xu4.r.a(str, null, 8), true);
            this.f154656i = new com.tencent.mm.plugin.sns.storage.k2(zVar);
            map.size();
            StringBuilder sb6 = new StringBuilder();
            com.tencent.wcdb.compat.SQLiteDatabase sQLiteDatabase2 = zVar.f427856a;
            sb6.append(sQLiteDatabase2.getPath());
            sb6.append(".ini");
            String string = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            for (xu4.c0 c0Var : map.values()) {
                if (c0Var.a() == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SQLiteWrapper", "factory.getSQLs() is null: %s", c0Var.getClass().toString());
                    nh5.a.g("factory.getSQLs() is null:" + c0Var.getClass().toString(), false);
                }
                for (String str2 : c0Var.a()) {
                    sb7.append(str2.hashCode());
                }
            }
            String strG = rj.k.g(sb7.toString().getBytes());
            eo.j jVar = new eo.j();
            zVar.b(0L);
            Iterator it5 = map.values().iterator();
            int i18 = 0;
            while (it5.hasNext()) {
                String[] strArrA = ((xu4.c0) it5.next()).a();
                int length = strArrA.length;
                int i19 = i18;
                int i26 = i17;
                while (i26 < length) {
                    String str3 = strArrA[i26];
                    try {
                        sQLiteDatabase2.execSQL(str3);
                        i19++;
                        sQLiteDatabase = sQLiteDatabase2;
                        it = it5;
                        i16 = length;
                    } catch (Exception e16) {
                        Matcher matcher = xu4.z.f427854c.matcher(str3);
                        sQLiteDatabase = sQLiteDatabase2;
                        it = it5;
                        i16 = length;
                        if (matcher == null || !matcher.matches()) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SQLiteWrapper", "CreateTable failed:[" + str3 + "][" + e16.getMessage() + "]", null);
                        } else {
                            nh5.a.g("CreateTable failed:[" + str3 + "][" + e16.getMessage() + "]", false);
                        }
                    }
                    i26++;
                    sQLiteDatabase2 = sQLiteDatabase;
                    it5 = it;
                    length = i16;
                    i17 = 0;
                }
                i18 = i19;
            }
            long jA = jVar.a();
            zVar.h(0L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SQLiteWrapper", "createtables end sql:%d trans:%d sqlCount:%d", Long.valueOf(jA), Long.valueOf(jVar.a()), Integer.valueOf(i18));
            new ht4.a(string).d("createmd5", strG);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "USE LEGACY DB", null);
            xu4.a0 a0Var = new xu4.a0();
            this.f154656i = new com.tencent.mm.plugin.sns.storage.k2(a0Var);
            if (!a0Var.x(str, map, true, true)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(150, 82);
                SnsMethodCalculate.markStartTimeMs("removeDirtyDB", "com.tencent.mm.plugin.sns.model.SnsCore");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "removeDirtyDB.", null);
                rg0.j1.i();
                Iterable<com.tencent.mm.vfs.x1> iterableT = com.tencent.mm.vfs.w6.t(rg0.j1.u().h(), false);
                if (iterableT == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCore", "removeDirtyDB files null", null);
                    SnsMethodCalculate.markEndTimeMs("removeDirtyDB", "com.tencent.mm.plugin.sns.model.SnsCore");
                } else {
                    for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                        if (!x1Var.f199922f && x1Var.f199918b.contains("SnsMicroMsg")) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "removeDirtyDB will delete:%s", x1Var.f199917a);
                            x1Var.a();
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("removeDirtyDB", "com.tencent.mm.plugin.sns.model.SnsCore");
                }
                this.f154656i = new com.tencent.mm.plugin.sns.storage.k2(new xu4.a0());
                boolean zX = a0Var.x(str, map, true, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "one more time result:%s:", Boolean.valueOf(zX));
                if (zX) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(150, 83);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetDb", "com.tencent.mm.plugin.sns.model.SnsCore");
    }

    public void aa() throws IOException {
        SnsMethodCalculate.markStartTimeMs("checkDir", "com.tencent.mm.plugin.sns.model.SnsCore");
        com.tencent.mm.vfs.w6.v(((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).aa());
        com.tencent.mm.vfs.w6.v(((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).da());
        com.tencent.mm.vfs.w6.u(mx3.t0.g());
        SnsMethodCalculate.markEndTimeMs("checkDir", "com.tencent.mm.plugin.sns.model.SnsCore");
    }

    public final void da() {
        SnsMethodCalculate.markStartTimeMs("closeDB", "com.tencent.mm.plugin.sns.model.SnsCore");
        synchronized (this.R) {
            try {
                com.tencent.mm.plugin.sns.storage.k2 k2Var = this.f154656i;
                if (k2Var != null) {
                    k2Var.close();
                    this.f154656i = null;
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("closeDB", "com.tencent.mm.plugin.sns.model.SnsCore");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("closeDB", "com.tencent.mm.plugin.sns.model.SnsCore");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017b  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAccountInitialized(android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.l4.onAccountInitialized(android.content.Context):void");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        SnsMethodCalculate.markStartTimeMs("onAccountReleased", "com.tencent.mm.plugin.sns.model.SnsCore");
        super.onAccountReleased(context);
        mx3.k kVarG = mx3.k.g();
        kVarG.getClass();
        SnsMethodCalculate.markStartTimeMs("clearCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (kVarG.f307583b) {
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdDownloadApkMgr", "clearCallback, unregister package receiver", null);
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(kVarG.f307582a);
                kVarG.f307583b = false;
            } catch (IllegalArgumentException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdDownloadApkMgr", "unregister install receiver exception", e16.getMessage());
            }
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().s(kVarG.f307589h);
        SnsMethodCalculate.markEndTimeMs("clearCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsCore");
        da();
        synchronized (this.f154654g) {
            try {
                ExecutorService executorService = this.f154654g[0];
                if (executorService != null) {
                    executorService.shutdownNow();
                    this.f154654g[0] = null;
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsCore");
            }
        }
        synchronized (this.f154653f) {
            try {
                ExecutorService executorService2 = this.f154653f[0];
                if (executorService2 != null) {
                    executorService2.shutdownNow();
                    this.f154653f[0] = null;
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsCore");
            }
        }
        synchronized (this.f154652e) {
            try {
                ExecutorService executorService3 = this.f154652e[0];
                if (executorService3 != null) {
                    executorService3.shutdownNow();
                    this.f154652e[0] = null;
                }
            } finally {
            }
        }
        synchronized (this.f154655h) {
            try {
                ExecutorService executorService4 = this.f154655h[0];
                if (executorService4 != null) {
                    executorService4.shutdownNow();
                    this.f154655h[0] = null;
                }
            } finally {
            }
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsCore");
        com.tencent.mm.memory.i.f64955d.c();
        com.tencent.mm.memory.c.f64948e.c();
        com.tencent.mm.memory.u.f64973d.c();
        dd().n();
        tw3.m.g();
        pq3.f.b();
        SnsMethodCalculate.markStartTimeMs("onAccountRelease", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdAccountChangeHelper");
        com.tencent.mm.sdk.platformtools.m2.j("AdAccountChangeHelper", "onAccountRelease", null);
        try {
            rq3.o.b();
            qu3.x0.a();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdAccountChangeHelper", "onAccountRelease, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onAccountRelease", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdAccountChangeHelper");
        this.X.dead();
        this.W.dead();
        SnsMethodCalculate.markEndTimeMs("onAccountReleased", "com.tencent.mm.plugin.sns.model.SnsCore");
    }
}
