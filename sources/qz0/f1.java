package qz0;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes6.dex */
public class f1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ g1 f341002d;

    public f1(g1 g1Var) {
        this.f341002d = g1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        g1 g1Var = this.f341002d;
        if (itemId == 0) {
            BindMContactIntroUI bindMContactIntroUI = g1Var.f341019e;
            int i17 = BindMContactIntroUI.f68734x;
            tw4.e1.z(bindMContactIntroUI.getContext(), bindMContactIntroUI.getString(R.string.ah6), bindMContactIntroUI.getString(R.string.ah7), bindMContactIntroUI.getString(R.string.sg), bindMContactIntroUI.getString(R.string.ah5), null, new k1(bindMContactIntroUI));
        } else {
            if (itemId != 1) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("need_matte_high_light_item", "settings_find_me_by_mobile");
            oq4.l.j(g1Var.f341019e, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
        }
    }
}
