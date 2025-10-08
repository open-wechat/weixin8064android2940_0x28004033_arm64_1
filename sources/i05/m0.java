package i05;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;
import tw4.e1;

/* loaded from: classes7.dex */
public class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPrivacyContactsFromRangeUI f266037d;

    public m0(SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI) {
        this.f266037d = selectPrivacyContactsFromRangeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI = this.f266037d;
        if (selectPrivacyContactsFromRangeUI.F == 16) {
            j0 j0Var = selectPrivacyContactsFromRangeUI.S;
            String stringExtra = selectPrivacyContactsFromRangeUI.getIntent().getStringExtra("privacy_del_tips");
            l0 l0Var = new l0(this);
            Context context = j0Var.f266030a;
            e1.A(context, stringExtra, "", context.getResources().getString(R.string.f45854ec), j0Var.f266030a.getResources().getString(R.string.f46319sg), new g0(j0Var, l0Var), null, R.color.f35365a5);
            return true;
        }
        SelectPrivacyContactsFromRangeUI.n7(selectPrivacyContactsFromRangeUI);
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", x8.c1(selectPrivacyContactsFromRangeUI.D.f266046r, ","));
        selectPrivacyContactsFromRangeUI.setResult(-1, intent);
        selectPrivacyContactsFromRangeUI.finish();
        return true;
    }
}
