package iz2;

import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegMobileVerifyUI;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegMobileVerifyUI f275222d;

    public q(KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI) {
        this.f275222d = kidsWatchRegMobileVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = KidsWatchRegMobileVerifyUI.f134678t;
        this.f275222d.L6();
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
