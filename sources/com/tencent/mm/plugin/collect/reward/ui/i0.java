package com.tencent.mm.plugin.collect.reward.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import nt0.w6;
import nt0.x7;
import r53.i3;
import rg0.j1;
import wq4.vu;

/* loaded from: classes10.dex */
public class i0 implements fp1.b {

    /* renamed from: a */
    public final /* synthetic */ fp1.h f90890a;

    /* renamed from: b */
    public final /* synthetic */ QrRewardSelectMoneyUI f90891b;

    public i0(QrRewardSelectMoneyUI qrRewardSelectMoneyUI, fp1.h hVar) {
        this.f90891b = qrRewardSelectMoneyUI;
        this.f90890a = hVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) throws Throwable {
        vu vuVar = this.f90890a.f232577n;
        String str2 = vuVar.f412846f;
        QrRewardSelectMoneyUI qrRewardSelectMoneyUI = this.f90891b;
        qrRewardSelectMoneyUI.f90846u = str2;
        qrRewardSelectMoneyUI.f90847v = vuVar.f412850m;
        qrRewardSelectMoneyUI.f90848w = vuVar.f412854q;
        qrRewardSelectMoneyUI.f90849x = vuVar.f412855r;
        qrRewardSelectMoneyUI.f90850y = vuVar.f412848h;
        qrRewardSelectMoneyUI.f90851z = vuVar.f412852o;
        qrRewardSelectMoneyUI.A = vuVar.f412853p;
        qrRewardSelectMoneyUI.B = vuVar.f412851n;
        qrRewardSelectMoneyUI.C = vuVar.f412849i;
        LinkedList linkedList = vuVar.f412847g;
        qrRewardSelectMoneyUI.f90833e = linkedList;
        qrRewardSelectMoneyUI.D = vuVar.f412856s;
        qrRewardSelectMoneyUI.E = vuVar.f412857t;
        qrRewardSelectMoneyUI.F = vuVar.f412858u;
        if (linkedList == null) {
            m2.j("MicroMsg.QrRewardSelectMoneyUI", "amt_list is null", null);
            qrRewardSelectMoneyUI.f90833e = new LinkedList();
        }
        qrRewardSelectMoneyUI.f90834f.setVisibility(0);
        qrRewardSelectMoneyUI.f90840o.setVisibility(0);
        qrRewardSelectMoneyUI.f90838m.setVisibility(0);
        if (x8.K0(qrRewardSelectMoneyUI.E)) {
            String str3 = qrRewardSelectMoneyUI.f90846u;
            j1.i();
            d3 d3VarF0 = ((u1) ((i3) j1.s(i3.class))).fa().f0(str3);
            if (d3VarF0 == null || ((int) d3VarF0.f61774x2) <= 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((w6) x7.a()).a(str3, "", new j0(qrRewardSelectMoneyUI, jCurrentTimeMillis));
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(qrRewardSelectMoneyUI.f90834f, str3, 0.03f);
                qrRewardSelectMoneyUI.M6(str3);
            }
        } else {
            int iD = com.tencent.mm.sdk.platformtools.j.d(qrRewardSelectMoneyUI, 50.0f);
            qrRewardSelectMoneyUI.f90834f.setRoundCorner(true);
            qrRewardSelectMoneyUI.f90834f.b(qrRewardSelectMoneyUI.E, iD, iD, R.drawable.bhm);
            qrRewardSelectMoneyUI.M6(qrRewardSelectMoneyUI.f90846u);
        }
        if (!x8.K0(qrRewardSelectMoneyUI.f90850y)) {
            TextView textView = qrRewardSelectMoneyUI.f90837i;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = qrRewardSelectMoneyUI.getString(R.string.hpj, qrRewardSelectMoneyUI.f90850y);
            float textSize = qrRewardSelectMoneyUI.f90837i.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(qrRewardSelectMoneyUI, string, textSize));
        }
        if (x8.K0(qrRewardSelectMoneyUI.C)) {
            qrRewardSelectMoneyUI.f90835g.setVisibility(8);
        } else {
            qrRewardSelectMoneyUI.f90835g.setText(qrRewardSelectMoneyUI.C);
        }
        qrRewardSelectMoneyUI.f90842q.notifyDataSetChanged();
        qrRewardSelectMoneyUI.f90841p.setBannerData(qrRewardSelectMoneyUI.F);
    }
}
