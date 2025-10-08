package com.tencent.mm.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupCoreResetEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.autogen.mmdata.rpt.AccountExpiredActionStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

@tw4.a(3)
/* loaded from: classes9.dex */
public class AccountExpiredUI extends MMActivity {

    /* renamed from: e */
    public int f184957e;

    /* renamed from: f */
    public int f184958f;

    /* renamed from: g */
    public String f184959g;

    public final void K6() {
        Map mapC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "errType = " + this.f184957e + " errCode = " + this.f184958f + " errMsg = " + this.f184959g, null);
        if (!com.tencent.mm.plugin.account.ui.d.b(4, this.f184958f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "errCode not  -100, quit", null);
            finish();
            return;
        }
        Intent intent = new Intent();
        intent.setClass(this, LauncherUI.class).putExtra("Intro_Switch", true).addFlags(67108864);
        rg0.j1.i();
        rg0.j1.b();
        String string = rg0.m.f345540w;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccountExpiredUI", "account expired=" + this.f184958f + " lastKickReason=" + string, null);
        new BackupCoreResetEvent().e();
        rg0.m.o();
        LogoutEvent logoutEvent = new LogoutEvent();
        dl.ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = 1;
        logoutEvent.e();
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putBoolean("last_logout_switch_account", false).commit();
        int i16 = this.f184958f;
        if (i16 == -2023) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 0L, 1L, false);
        } else if (i16 == -205) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 5L, 1L, false);
        } else if (i16 == -100) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 1L, 1L, false);
        } else if (i16 == -72) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 6L, 1L, false);
        } else if (i16 == -9) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 4L, 1L, false);
        } else if (i16 == -4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 3L, 1L, false);
        } else if (i16 == -3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1582L, 2L, 1L, false);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            L6(this.f184957e, this.f184958f, this.f184959g, "empty!");
        } else {
            if (string != null && string.length() > 1024) {
                string.substring(0, 1024);
            }
            L6(this.f184957e, this.f184958f, this.f184959g, string);
            tl.a aVarB = tl.a.b(string);
            if (aVarB != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "account expired br showType[%d]", Integer.valueOf(aVarB.f365353c));
                int i17 = aVarB.f365353c;
                if (i17 == 3 || i17 == 4) {
                    aVarB.c(this, new a(this, aVarB, intent), new b(this, intent));
                    return;
                }
                intent.putExtra("key_errType", this.f184957e);
                intent.putExtra("key_errCode", this.f184958f);
                intent.putExtra("key_errMsg", string);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/AccountExpiredUI", "handleExpired", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/ui/AccountExpiredUI", "handleExpired", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                tw4.f.g(this);
                finish();
                return;
            }
            if (string.startsWith("<") && (mapC = com.tencent.mm.sdk.platformtools.da.c(string, "e", null)) != null && !com.tencent.mm.sdk.platformtools.x8.K0((String) mapC.get(".e.Content"))) {
                string = (String) mapC.get(".e.Content");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "account expired summerauthkick errmsg=" + string + " |v=" + mapC, null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "account expired lastKickReason[%s]", string);
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            string = getString(R.string.gqn);
        }
        tw4.e1.L(this, string, getString(R.string.yv), new c(this, intent), new d(this, intent));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "show kickout dialog by old logic.", null);
    }

    public final void L6(int i16, int i17, String str, String str2) {
        AccountExpiredActionStruct accountExpiredActionStruct = new AccountExpiredActionStruct();
        accountExpiredActionStruct.f52354e = i17;
        accountExpiredActionStruct.f52353d = i16;
        accountExpiredActionStruct.f52355f = accountExpiredActionStruct.b("errMsg", str, false);
        accountExpiredActionStruct.f52356g = accountExpiredActionStruct.b("lastKickReason", str2, false);
        accountExpiredActionStruct.k();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f184957e = getIntent().getIntExtra("key_errType", 0);
        this.f184958f = getIntent().getIntExtra("key_errCode", 0);
        this.f184959g = getIntent().getStringExtra("key_errMsg");
        if (this.f184957e != 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountExpiredUI", "finish, errType = " + this.f184957e + " errCode = " + this.f184958f + " errMsg = " + this.f184959g, null);
            finish();
        }
        try {
            K6();
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z16) {
    }
}
