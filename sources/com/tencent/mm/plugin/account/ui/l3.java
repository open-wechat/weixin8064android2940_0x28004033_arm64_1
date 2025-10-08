package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f69673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69674e;

    public l3(LoginHistoryUI loginHistoryUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f69674e = loginHistoryUI;
        this.f69673d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginHistoryUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f69674e.hideVKB();
        this.f69673d.u();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
