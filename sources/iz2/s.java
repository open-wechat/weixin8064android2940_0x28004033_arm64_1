package iz2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegMobileVerifyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;
import tq4.tg;
import tw4.e1;

/* loaded from: classes12.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegMobileVerifyUI f275224d;

    public s(KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI) {
        this.f275224d = kidsWatchRegMobileVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "click finish button, code:24", null);
        KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI = this.f275224d;
        kidsWatchRegMobileVerifyUI.hideVKB();
        kidsWatchRegMobileVerifyUI.f134684m = e1.P(kidsWatchRegMobileVerifyUI, kidsWatchRegMobileVerifyUI.getString(R.string.yv), kidsWatchRegMobileVerifyUI.getString(R.string.zq), true, true, null);
        String string = kidsWatchRegMobileVerifyUI.K6().f234357h.getText().toString();
        j1.d().a(145, kidsWatchRegMobileVerifyUI);
        ot.e eVar = (ot.e) n0.c(ot.e.class);
        String str = kidsWatchRegMobileVerifyUI.f134680f;
        ((nt.a) eVar).getClass();
        qu0.g gVar = new qu0.g(str, 24, string, 0, "");
        gVar.V(kidsWatchRegMobileVerifyUI.f134683i);
        String str2 = kidsWatchRegMobileVerifyUI.f134679e;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        ((tg) gVar.f340166d.getReqObj()).f366669a.C = str2;
        j1.d().g(gVar);
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
