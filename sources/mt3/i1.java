package mt3;

import android.database.Cursor;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.f2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import wq4.jw5;
import wq4.zt3;

/* loaded from: classes4.dex */
public class i1 implements com.tencent.mm.modelbase.j1 {

    /* renamed from: n */
    public static int f306690n = 20480;

    /* renamed from: o */
    public static int f306691o = 30720;

    /* renamed from: p */
    public static int f306692p = 51200;

    /* renamed from: q */
    public static int f306693q = 60;

    /* renamed from: r */
    public static int f306694r = 1800;

    /* renamed from: s */
    public static volatile boolean f306695s = false;

    /* renamed from: t */
    public static int f306696t = 43200;

    /* renamed from: d */
    public int f306697d = 0;

    /* renamed from: e */
    public long f306698e = 0;

    /* renamed from: f */
    public final Random f306699f = new Random(System.currentTimeMillis());

    /* renamed from: g */
    public final jw5 f306700g = new jw5();

    /* renamed from: h */
    public boolean f306701h = false;

    /* renamed from: i */
    public long f306702i = 0;

    /* renamed from: m */
    public int f306703m = 0;

    public static /* synthetic */ jw5 b(i1 i1Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        jw5 jw5Var = i1Var.f306700g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        return jw5Var;
    }

    public static void f(i1 i1Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        i1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("trigerSaveImp", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        jw5 jw5Var = i1Var.f306700g;
        if (jw5Var.f402731d.size() > 0) {
            StringBuilder sb6 = new StringBuilder("trigerSave ");
            LinkedList linkedList = jw5Var.f402731d;
            sb6.append(linkedList.size());
            m2.j("MicroMsg.SnsLogMgr", sb6.toString(), null);
            l4.qc().x0(jw5Var);
            linkedList.clear();
        }
        SnsMethodCalculate.markEndTimeMs("trigerSaveImp", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
    }

    public String l(Object... objArr) {
        String string;
        SnsMethodCalculate.markStartTimeMs("getStringFromMutilObj", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        if (objArr == null || objArr.length <= 0) {
            m2.s("MicroMsg.SnsLogMgr", "vals is null, use '' as value", null);
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            int length = objArr.length - 1;
            for (int i16 = 0; i16 < length; i16++) {
                sb6.append(String.valueOf(objArr[i16]));
                sb6.append(',');
            }
            sb6.append(String.valueOf(objArr[length]));
            string = sb6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("getStringFromMutilObj", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        return string;
    }

    public final void n() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        if (f306695s) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            return;
        }
        if (!rg0.j1.a()) {
            m2.j("MicroMsg.SnsLogMgr", "Account not ready", null);
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            return;
        }
        f306690n = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMUxAdLog2GSendSize", 20480);
        f306691o = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMUxAdLog3GSendSize", 30720);
        f306692p = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMUxAdLogWifiSendSize", 51200);
        f306693q = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMUxAdLogMinRandTime", 60);
        f306694r = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMUxAdLogMaxRandTime", 1800);
        f306696t = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMUxAdLogMaxExceptionTime", 43200);
        m2.j("MicroMsg.SnsLogMgr", "init " + f306690n + ";" + f306691o + ";" + f306692p + ";" + f306693q + ";" + f306694r + ";" + f306696t, null);
        int i16 = f306694r;
        int i17 = f306693q;
        if (i16 - i17 < 0) {
            f306694r = i17;
        }
        f306695s = true;
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
    }

    public void o(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        l4.rd().execute(new c1(this, i16, objArr));
        if (this.f306701h) {
            SnsMethodCalculate.markEndTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            return;
        }
        this.f306701h = true;
        ((rd5.t0) rd5.t0.f344539d).j(new e1(this), 2000L);
        SnsMethodCalculate.markEndTimeMs("kvStat", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        if (n1Var.getType() == 1802 && (n1Var instanceof m0)) {
            m0 m0Var = (m0) n1Var;
            if (i16 == 0 && i17 == 0) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2.BUSINESS_SNS_ADLOG_CNTTIME_INT, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                SnsMethodCalculate.markStartTimeMs("reportNow", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
                l4.rd().execute(new g1(this));
                SnsMethodCalculate.markEndTimeMs("reportNow", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            } else {
                SnsMethodCalculate.markStartTimeMs("getList", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
                SnsMethodCalculate.markEndTimeMs("getList", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
                f2 f2VarQc = l4.qc();
                f2VarQc.getClass();
                SnsMethodCalculate.markStartTimeMs("addKv", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
                jw5 jw5Var = new jw5();
                Iterator it = m0Var.f306742f.iterator();
                while (it.hasNext()) {
                    jw5Var.f402731d.add((zt3) it.next());
                }
                f2VarQc.x0(jw5Var);
                SnsMethodCalculate.markEndTimeMs("addKv", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
    }

    public void p() {
        SnsMethodCalculate.markStartTimeMs("tryReport", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        int i16 = l4.Y;
        SnsMethodCalculate.markStartTimeMs("canReport", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        n();
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(y2.BUSINESS_SNS_ADLOG_CNTTIME_INT, 0)).intValue();
        rg0.j1.i();
        int iIntValue2 = ((Integer) rg0.j1.u().d().m(y2.BUSINESS_SNS_ADLOG_FREQUENCY_INT, -1)).intValue();
        boolean z16 = true;
        if (iIntValue2 > f306696t || iIntValue2 < 0) {
            iIntValue2 = this.f306699f.nextInt((f306694r - f306693q) + 1) + f306693q;
        }
        if ((System.currentTimeMillis() / 1000) - iIntValue > iIntValue2) {
            SnsMethodCalculate.markEndTimeMs("canReport", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        } else {
            SnsMethodCalculate.markEndTimeMs("canReport", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            z16 = false;
        }
        if (!z16) {
            SnsMethodCalculate.markStartTimeMs("trySave", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            l4.rd().execute(new f1(this));
            SnsMethodCalculate.markEndTimeMs("trySave", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            SnsMethodCalculate.markEndTimeMs("tryReport", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            return;
        }
        f2 f2VarQc = l4.qc();
        f2VarQc.getClass();
        SnsMethodCalculate.markStartTimeMs("getLast", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
        m2.j("MicroMsg.SnsKvReportStg", " getLast select rowid from SnsReportKv order by rowid desc  limit 1", null);
        Cursor cursorA = f2VarQc.f156257d.a("select rowid from SnsReportKv order by rowid desc  limit 1", null, 2);
        int i17 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("getLast", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
        this.f306697d = i17;
        SnsMethodCalculate.markStartTimeMs("reportNow", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        l4.rd().execute(new g1(this));
        SnsMethodCalculate.markEndTimeMs("reportNow", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        SnsMethodCalculate.markStartTimeMs("trySave", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        l4.rd().execute(new f1(this));
        SnsMethodCalculate.markEndTimeMs("trySave", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        SnsMethodCalculate.markEndTimeMs("tryReport", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
    }
}
