package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69732d;

    public o3(LoginHistoryUI loginHistoryUI) {
        this.f69732d = loginHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginHistoryUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LoginHistoryUI loginHistoryUI = this.f69732d;
        oq4.l.h(loginHistoryUI, "login_exdevice", ".ui.LoginAsExDeviceUI");
        loginHistoryUI.overridePendingTransition(R.anim.f34657c4, R.anim.f34573p);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.I(1570L, 4L);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
