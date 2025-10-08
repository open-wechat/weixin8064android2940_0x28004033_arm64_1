package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class k9 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ o9 f69662d;

    public k9(o9 o9Var) {
        this.f69662d = o9Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        o9 o9Var = this.f69662d;
        if (itemId == 2001) {
            o9Var.c();
            return;
        }
        if (itemId != 2002) {
            return;
        }
        ThirdAppRegisterStruct thirdAppRegisterStruct = o9Var.f69738e;
        thirdAppRegisterStruct.f58311d = 1L;
        thirdAppRegisterStruct.f58312e = 10L;
        thirdAppRegisterStruct.k();
        Intent intent = new Intent(o9Var.f69737d, (Class<?>) MMFBLoginUI.class);
        MobileInputUI mobileInputUI = o9Var.f69737d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mobileInputUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "jumpToLoginFacebook", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileInputUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mobileInputUI, "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "jumpToLoginFacebook", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
