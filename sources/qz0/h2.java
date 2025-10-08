package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMobileStatusUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileStatusUI f341037d;

    public h2(BindMobileStatusUI bindMobileStatusUI) {
        this.f341037d = bindMobileStatusUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileStatusUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMobileStatusUI bindMobileStatusUI = this.f341037d;
        bindMobileStatusUI.f68788o = Boolean.valueOf(!bindMobileStatusUI.f68788o.booleanValue());
        if (bindMobileStatusUI.f68788o.booleanValue()) {
            bindMobileStatusUI.f68786m.setImageResource(R.raw.checkbox_selected);
        } else {
            bindMobileStatusUI.f68786m.setImageResource(R.drawable.oo);
        }
        bindMobileStatusUI.R6(!bindMobileStatusUI.f68788o.booleanValue(), 512, 8);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileStatusUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
