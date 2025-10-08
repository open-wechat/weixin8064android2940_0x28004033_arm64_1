package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMobileStatusUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileStatusUI f341048d;

    public i2(BindMobileStatusUI bindMobileStatusUI) {
        this.f341048d = bindMobileStatusUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileStatusUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMobileStatusUI bindMobileStatusUI = this.f341048d;
        bindMobileStatusUI.f68789p = Boolean.valueOf(!bindMobileStatusUI.f68789p.booleanValue());
        if (bindMobileStatusUI.f68789p.booleanValue()) {
            bindMobileStatusUI.f68787n.setImageResource(R.raw.checkbox_selected);
        } else {
            bindMobileStatusUI.f68787n.setImageResource(R.drawable.f38060oo);
        }
        bindMobileStatusUI.R6(!bindMobileStatusUI.f68789p.booleanValue(), 256, 7);
        if (!bindMobileStatusUI.f68789p.booleanValue()) {
            bindMobileStatusUI.R6(false, 2097152, 32);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileStatusUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
