package dq4;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.setting.ui.setting.ColorfulSelfQRCodeUI;
import com.tencent.mm.plugin.setting.ui.setting.SelfQRCodeUI;
import com.tencent.mm.pluginsdk.ui.preference.AccountInfoPreference;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import v55.c1;

/* loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AccountInfoPreference f215553d;

    public b(AccountInfoPreference accountInfoPreference) {
        this.f215553d = accountInfoPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = true;
        if (c1.f378898a.i(v55.y.RepairerConfig_Global_ColorfulQRCode_Int, 0) != 1 && !(!kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_QRCODE_OLD_STYLE_INT, -100), -100))) {
            if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_colorful_qrcode_new_enable, 0) != 1) {
                z16 = false;
            }
        }
        AccountInfoPreference accountInfoPreference = this.f215553d;
        if (z16) {
            Context context = accountInfoPreference.f186180d;
            Intent intent = new Intent(accountInfoPreference.f186180d, (Class<?>) ColorfulSelfQRCodeUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Context context2 = accountInfoPreference.f186180d;
            Intent intent2 = new Intent(accountInfoPreference.f186180d, (Class<?>) SelfQRCodeUI.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(context2, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context2, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
