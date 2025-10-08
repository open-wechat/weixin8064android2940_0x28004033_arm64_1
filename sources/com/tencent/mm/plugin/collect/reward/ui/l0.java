package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sb;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class l0 extends sb {

    /* renamed from: e */
    public final /* synthetic */ QrRewardSetMoneyUI f90899e;

    public l0(QrRewardSetMoneyUI qrRewardSetMoneyUI) {
        this.f90899e = qrRewardSetMoneyUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        QrRewardSetMoneyUI qrRewardSetMoneyUI = this.f90899e;
        if (QrRewardSetMoneyUI.L6(qrRewardSetMoneyUI)) {
            m2.j("MicroMsg.QrRewardSetMoneyUI", "amt error!", null);
        } else {
            m2.j("MicroMsg.QrRewardSetMoneyUI", "do set code", null);
            String strReplace = qrRewardSetMoneyUI.f90856h.getText().toString().replace("\n", "");
            LinkedList linkedList = new LinkedList(qrRewardSetMoneyUI.f90863r);
            boolean z16 = qrRewardSetMoneyUI.f90866u;
            boolean z17 = false;
            int i16 = 0;
            while (true) {
                if (i16 >= qrRewardSetMoneyUI.f90862q.size()) {
                    break;
                }
                if (!((Integer) qrRewardSetMoneyUI.f90862q.get(i16)).equals(((ArrayList) qrRewardSetMoneyUI.f90863r).get(i16))) {
                    m2.j("MicroMsg.QrRewardSetMoneyUI", "modify money: %s, %s", qrRewardSetMoneyUI.f90862q.get(i16), ((ArrayList) qrRewardSetMoneyUI.f90863r).get(i16));
                    z17 = true;
                    break;
                }
                i16++;
            }
            fp1.i iVar = new fp1.i(linkedList, strReplace, z16, z17);
            iVar.f232562g = new WeakReference(qrRewardSetMoneyUI);
            qrRewardSetMoneyUI.doSceneProgress(iVar, true);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 1, 2);
    }
}
