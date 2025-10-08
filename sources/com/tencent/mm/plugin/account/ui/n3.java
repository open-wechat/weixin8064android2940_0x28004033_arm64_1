package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69711d;

    public n3(LoginHistoryUI loginHistoryUI) {
        this.f69711d = loginHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginHistoryUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LoginHistoryUI.K6(this.f69711d);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
