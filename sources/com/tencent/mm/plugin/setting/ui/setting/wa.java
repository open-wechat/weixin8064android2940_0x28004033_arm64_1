package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class wa implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsDelAuthUI f152155d;

    public wa(SettingsDelAuthUI settingsDelAuthUI) {
        this.f152155d = settingsDelAuthUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            SettingsDelAuthUI settingsDelAuthUI = this.f152155d;
            ni6 ni6Var = settingsDelAuthUI.f150985f;
            if (ni6Var != null) {
                mp3.f.f306155a.a(206, ni6Var);
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsDelAuthUI.f150986g;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            settingsDelAuthUI.f150986g = tw4.e1.P(settingsDelAuthUI.getContext(), "", settingsDelAuthUI.getContext().getString(R.string.ipg), true, false, null);
            ni6 ni6Var2 = settingsDelAuthUI.f150985f;
            String str = ni6Var2 != null ? ni6Var2.f405677d : null;
            if (str == null || str.length() == 0) {
                return;
            }
            AppCompatActivity context = settingsDelAuthUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q7 q7Var = (q7) d05.z.f207384a.a(context).a(q7.class);
            ni6 ni6Var3 = settingsDelAuthUI.f150985f;
            String str2 = ni6Var3 != null ? ni6Var3.f405677d : null;
            if (str2 == null) {
                str2 = "";
            }
            q7Var.B3(str2, 1);
        }
    }
}
