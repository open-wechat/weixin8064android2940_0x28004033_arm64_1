package vz0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.account.ui.MobileInputUI;
import com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f387223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f387224e;

    public b(String str, Context context) {
        this.f387223d = str;
        this.f387224e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String strC;
        Intent intent = new Intent();
        String strReplace = this.f387223d;
        String strC2 = g5.c(strReplace);
        String strB = cv0.b.b(strC2);
        if (!x8.K0(strReplace) && x8.Q0(strReplace).booleanValue() && strReplace.startsWith("+") && (strC = g5.c((strReplace = strReplace.replace("+", "")))) != null) {
            strReplace = strReplace.substring(strC.length());
        }
        intent.putExtra("bindmcontact_shortmobile", strReplace);
        intent.putExtra("couttry_code", strC2);
        intent.putExtra("country_name", strB);
        boolean zE = cv0.c.e(strC2);
        Context context = this.f387224e;
        if (zE) {
            intent.putExtra("mobile_input_purpose", 2);
            intent.setClass(context, MobileInputUI.class);
        } else {
            intent.setClass(context, RegByMobileRegAIOUI.class);
        }
        Context context2 = this.f387224e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/account/model/AccountCommonLogic$Companion$showNoBindPhoneRegisterDialog$mAlertBuilder$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/account/model/AccountCommonLogic$Companion$showNoBindPhoneRegisterDialog$mAlertBuilder$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
