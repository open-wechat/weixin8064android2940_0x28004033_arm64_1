package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.UniverSearchStruct;
import java.util.ArrayList;
import java.util.Set;
import nt0.kc;

/* loaded from: classes9.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129802d;

    public l0(FTSBaseMainUI fTSBaseMainUI) {
        this.f129802d = fTSBaseMainUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBaseMainUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSBaseMainUI fTSBaseMainUI = this.f129802d;
        String strR6 = fTSBaseMainUI.R6();
        ts2.k kVar = fTSBaseMainUI.f129587x1.f129744r;
        kVar.K = ns2.g.M3(fTSBaseMainUI.getContext()).P3();
        int i17 = fTSBaseMainUI.f129587x1.f129714g;
        int i18 = fTSBaseMainUI.f129581r1;
        Set set = m2.f129808a;
        UniverSearchStruct univerSearchStruct = new UniverSearchStruct();
        univerSearchStruct.f58502d = i18;
        if (es2.n.m(strR6)) {
            univerSearchStruct.f58504e = 8L;
        } else {
            univerSearchStruct.f58504e = 9L;
        }
        univerSearchStruct.f58506f = i17 + 1;
        long j16 = kVar.f366829b;
        if (j16 > 0 && j16 < System.currentTimeMillis()) {
            univerSearchStruct.f58526p = System.currentTimeMillis() - kVar.f366830c;
        }
        if (!kVar.f366853z.equals(strR6)) {
            univerSearchStruct.I = 1L;
        }
        univerSearchStruct.f58512i = univerSearchStruct.b("SearchId", "", true);
        univerSearchStruct.p("");
        univerSearchStruct.f58528q = kVar.f366832e;
        univerSearchStruct.f58529r = kVar.f366833f;
        univerSearchStruct.f58530s = kVar.f366835h;
        univerSearchStruct.f58531t = kVar.f366840m;
        univerSearchStruct.f58532u = kVar.f366842o;
        univerSearchStruct.f58533v = kVar.f366843p;
        univerSearchStruct.f58535x = kVar.f366844q;
        univerSearchStruct.f58536y = kVar.f366845r;
        univerSearchStruct.f58537z = univerSearchStruct.b("UniSearchId", String.valueOf(es2.p.f223687c), true);
        univerSearchStruct.A = univerSearchStruct.b("Query", strR6, true);
        int i19 = kVar.f366852y;
        kVar.f366852y = 2;
        univerSearchStruct.D = i19;
        univerSearchStruct.E = univerSearchStruct.b("HasSHowType", "", true);
        univerSearchStruct.F = univerSearchStruct.b("VoiceInfo", "", true);
        univerSearchStruct.G = univerSearchStruct.b("SessionId", "", true);
        univerSearchStruct.H = 1L;
        univerSearchStruct.Q = univerSearchStruct.b("GroupId", "", true);
        univerSearchStruct.q("");
        univerSearchStruct.S = univerSearchStruct.b("MyRecentMsgCount", "", true);
        univerSearchStruct.T = univerSearchStruct.b("MyRecentSearchCount", "", true);
        univerSearchStruct.U = univerSearchStruct.b("MyRecentSearchDays", "", true);
        univerSearchStruct.W = univerSearchStruct.b("TophitsCount", "", true);
        univerSearchStruct.X = univerSearchStruct.b("TrainScore", "", true);
        univerSearchStruct.f58499a0 = univerSearchStruct.b("strDocId", "", true);
        univerSearchStruct.f58513i0 = univerSearchStruct.b("FtsTimeToken", es2.p.b(), true);
        univerSearchStruct.f58515j0 = kc.c();
        univerSearchStruct.f58500b0 = univerSearchStruct.b("ClickedAppId", "", true);
        univerSearchStruct.f58527p0 = univerSearchStruct.b("extInfo", kVar.K, true);
        if (!m2.d(univerSearchStruct.f58504e)) {
            univerSearchStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSReportLogic", "%s", univerSearchStruct.n().replace(APLogFileUtil.SEPARATOR_LINE, " "));
        }
        boolean zM = es2.n.m(fTSBaseMainUI.R6());
        boolean zN = es2.n.n(fTSBaseMainUI.R6());
        if (!zM) {
            i16 = zN ? 9 : 8;
            ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
        kVar.a(i16);
        f2 f2Var = fTSBaseMainUI.f129587x1;
        f2Var.G = true;
        if (!f2Var.f129746t) {
            f2Var.f129746t = true;
            m2.m(strR6, true, f2Var.f129714g, 0, kVar);
        }
        if (strR6 != null && strR6.length() != 0 && strR6.trim().length() != 0) {
            fTSBaseMainUI.F1 = Character.isDigit(strR6.charAt(0)) ? 15 : 3;
            o0 o0Var = fTSBaseMainUI.G1;
            if (o0Var == null) {
                m0 m0Var = new m0(fTSBaseMainUI);
                fTSBaseMainUI.G1 = m0Var;
                m0Var.f129821d = strR6;
                rg0.j1.d().p(106, fTSBaseMainUI, fTSBaseMainUI.G1);
            } else {
                o0Var.f129821d = strR6;
            }
            p53.q1 q1Var = new p53.q1(strR6, 3);
            rg0.j1.d().g(q1Var);
            fTSBaseMainUI.E1 = tw4.e1.P(fTSBaseMainUI, fTSBaseMainUI.getString(R.string.f46545yv), fTSBaseMainUI.getString(R.string.icm), true, true, new d0(fTSBaseMainUI, q1Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
