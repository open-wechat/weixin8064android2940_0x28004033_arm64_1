package g01;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI;
import java.util.ArrayList;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountVerifyUI f234537d;

    public j0(SecurityAccountVerifyUI securityAccountVerifyUI) {
        this.f234537d = securityAccountVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/security/ui/SecurityAccountVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SecurityAccountVerifyUI securityAccountVerifyUI = this.f234537d;
        securityAccountVerifyUI.f68994m.setVisibility(8);
        securityAccountVerifyUI.f68992h.setTag(60);
        securityAccountVerifyUI.f68998q.d();
        securityAccountVerifyUI.f68998q.c(1000L, 1000L);
        qu0.g gVar = new qu0.g(securityAccountVerifyUI.f68995n, 10, "", 0, "", securityAccountVerifyUI.f68996o);
        j1.d().g(gVar);
        securityAccountVerifyUI.f68999r = e1.P(securityAccountVerifyUI.getContext(), securityAccountVerifyUI.getString(R.string.yv), securityAccountVerifyUI.getString(R.string.i83), true, true, new i0(this, gVar));
        ie0.a.h(this, "com/tencent/mm/plugin/account/security/ui/SecurityAccountVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
