package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class m9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f69696d;

    /* renamed from: e */
    public final /* synthetic */ List f69697e;

    /* renamed from: f */
    public final /* synthetic */ tw4.h4 f69698f;

    /* renamed from: g */
    public final /* synthetic */ o9 f69699g;

    public m9(o9 o9Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, List list, tw4.h4 h4Var) {
        this.f69699g = o9Var;
        this.f69696d = i1Var;
        this.f69697e = list;
        this.f69698f = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputLoginLogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o9 o9Var = this.f69699g;
        o9Var.f69737d.hideVKB();
        this.f69696d.u();
        if (this.f69697e.contains(this.f69698f)) {
            ThirdAppRegisterStruct thirdAppRegisterStruct = o9Var.f69738e;
            thirdAppRegisterStruct.f58311d = 1L;
            thirdAppRegisterStruct.f58312e = 9L;
            thirdAppRegisterStruct.k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
