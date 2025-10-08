package w13;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMyRecordUI;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;
import tw4.t4;

/* loaded from: classes10.dex */
public class l implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388370d;

    public l(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388370d = luckyMoneyF2FQRCodeUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388370d;
        if (itemId == 1) {
            if (luckyMoneyF2FQRCodeUI.K > 0) {
                luckyMoneyF2FQRCodeUI.doSceneProgress(new v13.a(luckyMoneyF2FQRCodeUI.G), false);
                return;
            } else {
                e1.S(luckyMoneyF2FQRCodeUI, luckyMoneyF2FQRCodeUI.getString(R.string.gks));
                return;
            }
        }
        if (itemId != 2) {
            return;
        }
        Intent intent = new Intent();
        intent.setClass(luckyMoneyF2FQRCodeUI.getContext(), LuckyMoneyMyRecordUI.class);
        intent.putExtra("key_type", 2);
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI2 = this.f388370d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyF2FQRCodeUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyF2FQRCodeUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyF2FQRCodeUI2, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
