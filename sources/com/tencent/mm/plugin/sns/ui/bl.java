package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class bl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsNotInterestUI f158231d;

    public bl(SnsNotInterestUI snsNotInterestUI) {
        this.f158231d = snsNotInterestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI$3");
        String[] strArr = SnsNotInterestUI.f157515w;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        SnsNotInterestUI snsNotInterestUI = this.f158231d;
        snsNotInterestUI.getClass();
        SnsMethodCalculate.markStartTimeMs("sendNotInterest", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        snsNotInterestUI.f157527q = 0;
        HashMap map = snsNotInterestUI.f157519f;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (((Boolean) map.get(Integer.valueOf(iIntValue))).booleanValue()) {
                int i16 = snsNotInterestUI.f157527q;
                if (i16 == 0) {
                    snsNotInterestUI.f157527q = iIntValue;
                } else {
                    snsNotInterestUI.f157527q = iIntValue | i16;
                }
            }
        }
        if (snsNotInterestUI.f157528r != 0 && snsNotInterestUI.f157526p != 0) {
            snsNotInterestUI.f157531u = tw4.e1.P(snsNotInterestUI.getContext(), snsNotInterestUI.getString(R.string.yv), snsNotInterestUI.getString(R.string.zq), true, true, new cl(snsNotInterestUI));
            snsNotInterestUI.f157532v = new com.tencent.mm.plugin.sns.model.q2(snsNotInterestUI.f157528r, snsNotInterestUI.f157526p, snsNotInterestUI.f157527q, snsNotInterestUI.f157530t ? snsNotInterestUI.f157522i.getText().toString() : null);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(snsNotInterestUI.f157532v);
        }
        SnsMethodCalculate.markEndTimeMs("sendNotInterest", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI$3");
        return true;
    }
}
