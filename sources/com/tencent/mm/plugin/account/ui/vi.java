package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class vi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelcomeActivity f69905d;

    public vi(WelcomeActivity welcomeActivity) {
        this.f69905d = welcomeActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/WelcomeActivity$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WelcomeActivity welcomeActivity = this.f69905d;
        GateWayMobileUI.f69032o.a(welcomeActivity, new Intent(welcomeActivity, (Class<?>) RegByMobileRegAIOUI.class));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/WelcomeActivity$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
