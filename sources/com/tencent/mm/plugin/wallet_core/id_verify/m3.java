package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.picker.CustomDatePickerNew;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169401d;

    public m3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169401d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169401d;
        WcPayRealnameVerifyIdInputUI.L6(wcPayRealnameVerifyIdInputUI);
        wcPayRealnameVerifyIdInputUI.f169278x = new com.tencent.mm.ui.widget.picker.o(wcPayRealnameVerifyIdInputUI.getContext());
        Calendar calendar = Calendar.getInstance();
        int i16 = calendar.get(1);
        int i17 = calendar.get(2) + 1;
        int i18 = calendar.get(5);
        wcPayRealnameVerifyIdInputUI.f169278x.d(i16, i17, i18);
        wcPayRealnameVerifyIdInputUI.f169278x.f(i16, i17, i18);
        wcPayRealnameVerifyIdInputUI.f169278x.e(i16 + 200, 12, 31);
        CustomDatePickerNew customDatePickerNew = wcPayRealnameVerifyIdInputUI.f169278x.f198900n;
        if (customDatePickerNew != null) {
            customDatePickerNew.setLongTermYear(true);
        }
        wcPayRealnameVerifyIdInputUI.f169278x.f198901o = new l3(this);
        String str = (String) wcPayRealnameVerifyIdInputUI.B.f169453t.getValue();
        if (!x8.K0(str) && str.length() >= 8) {
            int iO = x8.O(str.substring(0, 4), 0);
            int iO2 = x8.O(str.substring(5, 7), 0);
            int iO3 = x8.O(str.substring(8, 10), 0);
            if (iO > 0 && iO2 > 0 && iO3 > 0) {
                if (iO == 9999) {
                    wcPayRealnameVerifyIdInputUI.f169278x.d(1, 1, 1);
                } else {
                    wcPayRealnameVerifyIdInputUI.f169278x.d(iO, iO2, iO3);
                }
            }
        }
        wcPayRealnameVerifyIdInputUI.f169278x.h();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
