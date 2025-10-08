package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69733d;

    public o4(LoginHistoryUI loginHistoryUI) {
        this.f69733d = loginHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginHistoryUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        LoginHistoryUI loginHistoryUI = this.f69733d;
        sb6.append(loginHistoryUI.getString(R.string.mtg));
        sb6.append(com.tencent.mm.sdk.platformtools.k2.d());
        LoginHistoryUI.W6(loginHistoryUI, sb6.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
