package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f69627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69628e;

    public j4(LoginHistoryUI loginHistoryUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f69628e = loginHistoryUI;
        this.f69627d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginHistoryUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f69628e.hideVKB();
        this.f69627d.u();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
