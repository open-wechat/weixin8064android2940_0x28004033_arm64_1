package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.SharedPreferences;
import android.view.MenuItem;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class rl implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f151985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sl f151986e;

    public rl(sl slVar, int i16) {
        this.f151986e = slVar;
        this.f151985d = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        int itemId = menuItem.getItemId();
        sl slVar = this.f151986e;
        if (itemId == 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(((HashMap) slVar.f152017a.f151287t).size() > 1 ? 1 : 0);
            objArr[1] = 13;
            nt0.wb wbVar = nt0.wb.f314525c;
            objArr[2] = wbVar.g();
            objArr[3] = wbVar.f();
            objArr[4] = vn.w0.k();
            g0Var.c(14978, objArr);
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0);
            sharedPreferences.edit().putString("last_switch_account_to_wx_username", "").commit();
            sharedPreferences.edit().putBoolean("last_switch_account_to_regui", false).commit();
            slVar.f152017a.N6();
            return;
        }
        if (itemId != 1) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr2 = new Object[5];
        objArr2[0] = Integer.valueOf(((HashMap) slVar.f152017a.f151287t).size() > 1 ? 1 : 0);
        objArr2[1] = 14;
        nt0.wb wbVar2 = nt0.wb.f314525c;
        objArr2[2] = wbVar2.g();
        objArr2[3] = wbVar2.f();
        objArr2[4] = vn.w0.k();
        g0Var2.c(14978, objArr2);
        String strU = rg0.j1.u().d().u(6, "");
        int i17 = this.f151985d;
        if (i17 != 0 && com.tencent.mm.sdk.platformtools.x8.K0(strU)) {
            slVar.f152017a.onActivityResult(702, 1, new Intent());
            return;
        }
        Intent intent = new Intent(slVar.f152017a, (Class<?>) SettingsSelectCreateAccount.class);
        intent.putExtra("RegScene", i17);
        slVar.f152017a.startActivityForResult(intent, 702);
    }
}
