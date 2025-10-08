package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class ui implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f69875d;

    /* renamed from: e */
    public final /* synthetic */ List f69876e;

    /* renamed from: f */
    public final /* synthetic */ tw4.h4 f69877f;

    /* renamed from: g */
    public final /* synthetic */ WelcomeActivity f69878g;

    public ui(WelcomeActivity welcomeActivity, com.tencent.mm.ui.widget.dialog.i1 i1Var, List list, tw4.h4 h4Var) {
        this.f69878g = welcomeActivity;
        this.f69875d = i1Var;
        this.f69876e = list;
        this.f69877f = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/WelcomeActivity$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f69875d.u();
        if (this.f69876e.contains(this.f69877f)) {
            ThirdAppRegisterStruct thirdAppRegisterStruct = this.f69878g.f69385g;
            thirdAppRegisterStruct.f58311d = 1L;
            thirdAppRegisterStruct.f58312e = 1L;
            thirdAppRegisterStruct.k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/WelcomeActivity$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
