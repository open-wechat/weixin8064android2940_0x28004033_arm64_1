package g01;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountIntroUI;
import java.util.ArrayList;
import rg0.j1;
import rz0.d1;
import tw4.e1;

/* loaded from: classes7.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountIntroUI f234525d;

    public d0(SecurityAccountIntroUI securityAccountIntroUI) {
        this.f234525d = securityAccountIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/security/ui/SecurityAccountIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SecurityAccountIntroUI securityAccountIntroUI = this.f234525d;
        n1 gVar = !securityAccountIntroUI.f68985m ? new qu0.g(securityAccountIntroUI.f68982g, 10, "", 0, "", securityAccountIntroUI.f68981f) : new d1(securityAccountIntroUI.f68982g, 10, "", 0, "", "");
        j1.d().g(gVar);
        SecurityAccountIntroUI securityAccountIntroUI2 = this.f234525d;
        securityAccountIntroUI2.f68986n = e1.P(securityAccountIntroUI2, securityAccountIntroUI2.getString(R.string.yv), securityAccountIntroUI.getString(R.string.i83), true, true, new c0(this, gVar));
        ie0.a.h(this, "com/tencent/mm/plugin/account/security/ui/SecurityAccountIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
