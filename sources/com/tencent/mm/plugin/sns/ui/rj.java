package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class rj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f160463d;

    public rj(SnsMsgUI snsMsgUI) {
        this.f160463d = snsMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsMsgUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = view.getTag() instanceof qh;
        SnsMsgUI snsMsgUI = this.f160463d;
        if (z16) {
            long j16 = ((qh) view.getTag()).f160379g.field_snsID;
            SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(j16);
            if (snsInfoE1 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "[imageClickListener] info == null, id = " + j16, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "[imageClickListener] info id = " + j16 + ", info isAd() = " + snsInfoE1.isAd(), null);
            }
            if (snsInfoE1 == null || snsInfoE1.isAd()) {
                str = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$2";
                str2 = "onClick";
                int i16 = SnsMsgUI.f157492p0;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                mh mhVar = snsMsgUI.f157498i;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                mhVar.d(view, -1, 1);
            } else {
                qh qhVar = (qh) view.getTag();
                com.tencent.mm.plugin.sns.storage.q1 q1Var = qhVar.f160379g;
                int i17 = SnsMsgUI.f157492p0;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                Boolean boolW6 = snsMsgUI.W6(q1Var);
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                if (!boolW6.booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "[imageClickListener] onClick: check access now", null);
                    SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    snsMsgUI.B = view;
                    SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    snsMsgUI.h7(q1Var, true, true);
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                } else if (SnsMsgUI.K6(snsMsgUI).w(String.valueOf(q1Var.field_snsID))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "[imageClickListener] onClick: forbid access", null);
                    qhVar.a();
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    snsMsgUI.c7(q1Var);
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                } else {
                    if (SnsMsgUI.K6(snsMsgUI).v(String.valueOf(q1Var.field_snsID))) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "[imageClickListener] onClick: have access", null);
                        SnsMethodCalculate.markStartTimeMs("markEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
                        qhVar.f160377e = 1;
                        SnsMethodCalculate.markEndTimeMs("markEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "[imageClickListener] onClick: check access later on browse", null);
                    }
                    SnsMethodCalculate.markStartTimeMs("markNeedRequestCheckAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
                    qhVar.f160378f = j16;
                    SnsMethodCalculate.markEndTimeMs("markNeedRequestCheckAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    mh mhVar2 = snsMsgUI.f157498i;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    str = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$2";
                    str2 = "onClick";
                    mhVar2.e(view, -1, 1, null, 0L, true, 2);
                }
                str = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$2";
                str2 = "onClick";
            }
        } else {
            str = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$2";
            str2 = "onClick";
            if (view.getTag() instanceof com.tencent.mm.plugin.sns.storage.q1) {
                SnsMsgUI.S6(snsMsgUI, (com.tencent.mm.plugin.sns.storage.q1) view.getTag());
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsMsgUI", "v.getTag():" + view.getTag(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$2", "android/view/View$OnClickListener", str2, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str2, str);
    }
}
