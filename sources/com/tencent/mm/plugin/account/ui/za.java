package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class za implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69993d;

    public za(MobileInputUI mobileInputUI) {
        this.f69993d = mobileInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MobileInputUI mobileInputUI = this.f69993d;
        oq4.l.h(mobileInputUI, "login_exdevice", ".ui.LoginAsExDeviceUI");
        mobileInputUI.overridePendingTransition(R.anim.f34657c4, R.anim.f34573p);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.I(1570L, 3L);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
