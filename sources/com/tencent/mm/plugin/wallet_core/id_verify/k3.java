package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class k3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169387d;

    public k3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169387d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169387d;
        WcPayRealnameVerifyIdInputUI.L6(wcPayRealnameVerifyIdInputUI);
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(wcPayRealnameVerifyIdInputUI.getContext());
        Calendar calendar = Calendar.getInstance();
        int i16 = calendar.get(1);
        int i17 = calendar.get(2) + 1;
        int i18 = calendar.get(5);
        oVar.e(i16, i17, i18);
        oVar.f(1900, 1, 1);
        oVar.f198901o = new j3(this, oVar);
        String str = (String) wcPayRealnameVerifyIdInputUI.B.f169452s.getValue();
        if (x8.K0(str) || str.length() < 10) {
            oVar.d(i16, i17, i18);
        } else {
            int iO = x8.O(str.substring(0, 4), 0);
            int iO2 = x8.O(str.substring(5, 7), 0);
            int iO3 = x8.O(str.substring(9, 10), 0);
            if (iO > 0 && iO2 > 0 && iO3 > 0) {
                oVar.d(iO, iO2, iO3);
            }
        }
        oVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
