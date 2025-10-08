package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class j5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69629d;

    public j5(LoginIndepPass loginIndepPass) {
        this.f69629d = loginIndepPass;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        l01.a.e("L200_100");
        LoginIndepPass loginIndepPass = this.f69629d;
        Intent intent = new Intent(loginIndepPass, (Class<?>) MobileInputUI.class);
        intent.putExtra("mobile_input_purpose", 1);
        intent.addFlags(67108864);
        LoginIndepPass loginIndepPass2 = this.f69629d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(loginIndepPass2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginIndepPass$7", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginIndepPass2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(loginIndepPass2, "com/tencent/mm/plugin/account/ui/LoginIndepPass$7", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginIndepPass.finish();
        return true;
    }
}
