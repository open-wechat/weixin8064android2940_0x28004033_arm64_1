package f74;

import android.view.View;
import gf5.ad0;
import gf5.cb0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.tc0;
import gf5.vc0;
import gf5.yc0;
import java.util.HashMap;
import org.json.JSONObject;
import vj.g9;
import vj.i9;
import wq4.y54;

@cv4.b
/* loaded from: classes9.dex */
public final class b6 extends bv4.w implements g9 {

    /* renamed from: d */
    public final oh5.g f226618d = oh5.h.a(s5.f226970d);

    /* renamed from: e */
    public l f226619e = l.f226807e;

    /* renamed from: f */
    public final int f226620f = 1;

    public void Ba(View view, long j16, String json) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(json, "json");
        try {
            JSONObject jSONObject = new JSONObject(json);
            HashMap map = new HashMap();
            map.put("view_id", "tyt_service_notifications");
            vc0 vc0Var = vc0.TingScene_UnDefined;
            map.put("currscene", 2901);
            String strOptString = jSONObject.optString("category_id");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            map.put("actioncategoryid", strOptString);
            map.put("actioncategorytype", Integer.valueOf(jSONObject.optInt("type")));
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(view, "tyt_service_notifications");
            aVar.Fe(view, "tyt_service_notifications_" + j16);
            aVar.xd(view, 32, 5, true);
            aVar.Xd(view, map);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingReportService", th6, "reportTingNotifyMessageCategoryItemExpose exception", new Object[0]);
        }
    }

    public final void Ca(Runnable runnable) {
        ((rd5.t0) rd5.t0.f344539d).g(new a6(runnable));
    }

    public void Fa(l taskBarVersion) {
        kotlin.jvm.internal.o.g(taskBarVersion, "taskBarVersion");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingReportService", "setTaskBarVersion: " + taskBarVersion, null);
        this.f226619e = taskBarVersion;
    }

    public final void aa(int i16, y54 y54Var, String str, jx jxVar) {
        kb0 kb0VarC;
        yc0 yc0VarC;
        yc0 yc0VarC2;
        cb0 cb0VarB;
        String str2;
        fz fzVarD;
        fz fzVarD2;
        i9 i9Var = (i9) bv4.n0.c(i9.class);
        if (this.f226619e == l.f226809g) {
            kb0VarC = null;
        } else {
            do5.j jVarNa = ((k8) i9Var).Na();
            ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
            if (ad0VarJ0 == null || (kb0VarC = ad0VarJ0.b()) == null) {
                kb0VarC = (ad0VarJ0 == null || (yc0VarC = ad0VarJ0.c()) == null) ? null : yc0VarC.c();
            }
            jxVar = (ad0VarJ0 == null || (yc0VarC2 = ad0VarJ0.c()) == null || (cb0VarB = yc0VarC2.b()) == null) ? null : cb0VarB.b();
        }
        if (i16 == 1119 || i16 == 1120 || i16 == 1124 || i16 == 1125) {
            u7 u7Var = (u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "report on 29145, currentSessionId:" + u7Var.f227031e, null);
            str2 = u7Var.f227031e;
        } else {
            str2 = "";
        }
        ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
        bi1.r0 r0Var = bi1.r0.f16282a;
        String str3 = bi1.r0.f16286e;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[15];
        objArr[0] = Long.valueOf(System.currentTimeMillis());
        vc0 vc0Var = vc0.TingScene_UnDefined;
        objArr[1] = 5;
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = Integer.valueOf(jxVar != null ? jxVar.f241433n : 0);
        String strC = jxVar != null ? jxVar.c() : null;
        if (strC == null) {
            strC = "";
        }
        objArr[4] = strC;
        objArr[5] = Integer.valueOf((kb0VarC == null || (fzVarD2 = kb0VarC.d()) == null) ? 0 : fzVarD2.f240146e);
        String listenId = (kb0VarC == null || (fzVarD = kb0VarC.d()) == null) ? null : fzVarD.getListenId();
        if (listenId == null) {
            listenId = "";
        }
        objArr[6] = listenId;
        String str4 = y54Var != null ? y54Var.f414941f : null;
        if (str4 == null) {
            str4 = "";
        }
        objArr[7] = eo.r0.a(str4);
        String str5 = y54Var != null ? y54Var.f414942g : null;
        if (str5 == null) {
            str5 = "";
        }
        objArr[8] = eo.r0.a(str5);
        objArr[9] = "";
        if (str == null) {
            str = "";
        }
        objArr[10] = str;
        objArr[11] = str3;
        objArr[12] = str2;
        objArr[13] = Integer.valueOf(this.f226619e.f226811d);
        l lVar = this.f226619e;
        l lVar2 = l.f226808f;
        int i17 = this.f226620f;
        objArr[14] = Integer.valueOf(lVar == lVar2 ? i17 : 0);
        g0Var.c(29145, objArr);
        StringBuilder sb6 = new StringBuilder("report on 29145, action:");
        sb6.append(i16);
        sb6.append(", dropDownUniqueSessionId:");
        sb6.append(str3);
        sb6.append(", appSessionId:");
        sb6.append(str2);
        sb6.append(", categoryItem?.categoryId:");
        sb6.append(jxVar != null ? jxVar.c() : null);
        sb6.append(", categoryItem?.categoryId:");
        sb6.append(jxVar != null ? jxVar.c() : null);
        sb6.append(", taskBarVersion: ");
        sb6.append(this.f226619e.f226811d);
        sb6.append(", taskBarUIVersion: ");
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingReportService", sb6.toString(), null);
    }

    public final boolean da() {
        return ((Boolean) ((oh5.n) this.f226618d).getValue()).booleanValue();
    }

    public void fa(tc0 action, y54 y54Var, String str) {
        kotlin.jvm.internal.o.g(action, "action");
        action.toString();
        if (da()) {
            Ca(new p5(this, action, y54Var, str));
        }
    }

    public void ga(int i16, jx jxVar) {
        if (da()) {
            Ca(new r5(this, i16, jxVar));
        }
    }

    public void ma(kb0 kb0Var, vc0 enterScene) {
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        sa(kb0Var, enterScene, 0);
    }

    public void sa(kb0 kb0Var, vc0 enterScene, int i16) {
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        enterScene.toString();
        if (kb0Var == null) {
            return;
        }
        Ca(new x5(kb0Var, enterScene));
    }

    public void ya(tc0 action, y54 y54Var, String str) {
        kotlin.jvm.internal.o.g(action, "action");
        action.toString();
        if (da()) {
            Ca(new y5(this, action, y54Var, str));
        }
    }
}
