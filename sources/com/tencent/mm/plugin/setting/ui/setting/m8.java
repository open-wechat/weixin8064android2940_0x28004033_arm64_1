package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class m8 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ni6 f151806d;

    /* renamed from: e */
    public final /* synthetic */ SettingsAuthUI f151807e;

    public m8(ni6 ni6Var, SettingsAuthUI settingsAuthUI) {
        this.f151806d = ni6Var;
        this.f151807e = settingsAuthUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            mp3.f fVar = mp3.f.f306155a;
            ni6 ni6Var = this.f151806d;
            fVar.a(203, ni6Var);
            int i17 = SettingsAuthUI.f150931y;
            SettingsAuthUI settingsAuthUI = this.f151807e;
            settingsAuthUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthUI", "doDealUserAuth appId: " + ni6Var.f405677d + ", appName: " + ni6Var.f405678e, null);
            com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsAuthUI.f150945u;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            settingsAuthUI.f150945u = tw4.e1.P(settingsAuthUI.getContext(), "", settingsAuthUI.getContext().getString(R.string.ipg), true, false, null);
            String str = ni6Var.f405677d;
            if (str == null || str.length() == 0) {
                return;
            }
            AppCompatActivity context = settingsAuthUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q7 q7Var = (q7) d05.z.f207384a.a(context).a(q7.class);
            String str2 = ni6Var.f405677d;
            if (str2 == null) {
                str2 = "";
            }
            q7Var.B3(str2, 1);
        }
    }
}
