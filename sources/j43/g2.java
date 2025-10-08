package j43;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectContactUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class g2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MassSendSelectContactUI f276683d;

    public g2(MassSendSelectContactUI massSendSelectContactUI) {
        this.f276683d = massSendSelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendSelectContactUI", "Click Next Btn", null);
        MassSendSelectContactUI massSendSelectContactUI = this.f276683d;
        ArrayList arrayListP1 = x8.P1((String[]) ((LinkedList) massSendSelectContactUI.F).toArray(new String[0]));
        if (arrayListP1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendSelectContactUI", "no choosed anyone", null);
            return false;
        }
        arrayListP1.remove(nt0.w1.s());
        String strC1 = x8.c1(arrayListP1, ";");
        Intent intent = new Intent(massSendSelectContactUI, (Class<?>) MassSendMsgUI.class);
        intent.putExtra("mass_send_contact_list", strC1);
        MassSendSelectContactUI massSendSelectContactUI2 = this.f276683d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(massSendSelectContactUI2, arrayList.toArray(), "com/tencent/mm/plugin/masssend/ui/MassSendSelectContactUI$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        massSendSelectContactUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(massSendSelectContactUI2, "com/tencent/mm/plugin/masssend/ui/MassSendSelectContactUI$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
