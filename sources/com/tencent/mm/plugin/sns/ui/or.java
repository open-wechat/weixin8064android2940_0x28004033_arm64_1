package com.tencent.mm.plugin.sns.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class or implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pr f160151d;

    public or(pr prVar) {
        this.f160151d = prVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$51$1");
        pr prVar = this.f160151d;
        if (SnsTimeLineUI.M6(prVar.f160270a) != null) {
            SnsTimeLineUI snsTimeLineUI = prVar.f160270a;
            if (SnsTimeLineUI.d7(snsTimeLineUI) != null) {
                SnsTimeLineUI.d7(snsTimeLineUI).setListener(null);
                SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                boolean z16 = snsTimeLineUI.D;
                SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markStartTimeMs("access$3502", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.F = z16;
                SnsMethodCalculate.markEndTimeMs("access$3502", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markStartTimeMs("access$5300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                boolean z17 = snsTimeLineUI.L;
                SnsMethodCalculate.markEndTimeMs("access$5300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsTimeLineUI", "too fast that it finish", null);
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$51$1");
                    return;
                }
                SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                boolean z18 = snsTimeLineUI.F;
                SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                if (z18) {
                    com.tencent.mm.plugin.sns.model.d6 d6VarJc = com.tencent.mm.plugin.sns.model.l4.Jc();
                    e8 e8VarCb = com.tencent.mm.plugin.sns.model.l4.cb();
                    e8VarCb.getClass();
                    SnsMethodCalculate.markStartTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    long j16 = e8VarCb.f158464i;
                    SnsMethodCalculate.markEndTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    d6VarJc.u(j16, -1);
                    com.tencent.mm.plugin.sns.model.d6 d6VarJc2 = com.tencent.mm.plugin.sns.model.l4.Jc();
                    e8 e8VarCb2 = com.tencent.mm.plugin.sns.model.l4.cb();
                    e8VarCb2.getClass();
                    SnsMethodCalculate.markStartTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    long j17 = e8VarCb2.f158465j;
                    SnsMethodCalculate.markEndTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    d6VarJc2.t(j17);
                }
                SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                boolean z19 = snsTimeLineUI.F;
                SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                if (!z19) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onViewDrawed doFpList", null);
                    com.tencent.mm.plugin.sns.storage.q2 q2VarLd = com.tencent.mm.plugin.sns.model.l4.ld();
                    q2VarLd.getClass();
                    SnsMethodCalculate.markStartTimeMs("getcurGroupRange", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
                    Cursor cursorA = q2VarLd.f156370d.a("select *,rowid from SnsWsFoldGroup  where SnsWsFoldGroup.state=1 order by SnsWsFoldGroup.top desc limit 1", null, 2);
                    if (cursorA != null) {
                        if (cursorA.moveToFirst()) {
                            com.tencent.mm.plugin.sns.storage.p2 p2Var = new com.tencent.mm.plugin.sns.storage.p2();
                            p2Var.convertFrom(cursorA);
                            i16 = p2Var.field_size;
                        } else {
                            i16 = -1;
                        }
                        cursorA.close();
                    } else {
                        i16 = -1;
                    }
                    SnsMethodCalculate.markEndTimeMs("getcurGroupRange", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "oldWsFoldSize:%s newWsFoldSize:%s", Integer.valueOf(i16), Integer.valueOf(com.tencent.mm.plugin.sns.model.j4.f154562d));
                    if (i16 != -1 && i16 != com.tencent.mm.plugin.sns.model.j4.f154562d) {
                        com.tencent.mm.plugin.sns.storage.q2 q2VarLd2 = com.tencent.mm.plugin.sns.model.l4.ld();
                        q2VarLd2.getClass();
                        SnsMethodCalculate.markStartTimeMs("dropTable", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldGroupStorage", "dropTable:%s %s", Boolean.valueOf(q2VarLd2.f156370d.i("SnsWsFoldGroup", "DELETE FROM SnsWsFoldGroup")), Long.valueOf(System.currentTimeMillis() - System.currentTimeMillis()));
                        SnsMethodCalculate.markEndTimeMs("dropTable", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
                        com.tencent.mm.plugin.sns.storage.o2 o2VarJd = com.tencent.mm.plugin.sns.model.l4.jd();
                        o2VarJd.getClass();
                        SnsMethodCalculate.markStartTimeMs("dropTable", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        boolean zI = o2VarJd.f156353d.i("SnsWsFoldGroupDetail", "DELETE FROM SnsWsFoldGroupDetail");
                        ((HashMap) o2VarJd.f156354e).clear();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailStorage", "dropTable:%s %s", Boolean.valueOf(zI), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        SnsMethodCalculate.markEndTimeMs("dropTable", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    SnsMethodCalculate.markStartTimeMs("access$3702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI.f157702p2 = jCurrentTimeMillis2;
                    SnsMethodCalculate.markEndTimeMs("access$3702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    SnsTimeLineUI.U6(snsTimeLineUI).a(((uq) SnsTimeLineUI.Q6(snsTimeLineUI)).getType(), SnsTimeLineUI.R6(snsTimeLineUI), SnsTimeLineUI.S6(snsTimeLineUI), SnsTimeLineUI.T6(snsTimeLineUI), SnsTimeLineUI.Y6(snsTimeLineUI));
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_UPDATE_SNS_TIMELINE_SCENE_INT, 1);
                }
                SnsMethodCalculate.markStartTimeMs("access$3502", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.F = false;
                SnsMethodCalculate.markEndTimeMs("access$3502", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                mt3.a1 a1Var = snsTimeLineUI.N;
                if (a1Var != null) {
                    a1Var.e();
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$51$1");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onViewDrawed is error", null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$51$1");
    }
}
