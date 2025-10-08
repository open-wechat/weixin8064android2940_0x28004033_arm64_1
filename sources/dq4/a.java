package dq4;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.preference.AccountInfoPreference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AccountInfoPreference f215550d;

    public a(AccountInfoPreference accountInfoPreference) {
        this.f215550d = accountInfoPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((b10.c0) n0.c(b10.c0.class)).getClass();
        oq4.l.j(this.f215550d.f186180d, "setting", ".ui.setting.SettingsPersonalInfoUI", new Intent(), null);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
