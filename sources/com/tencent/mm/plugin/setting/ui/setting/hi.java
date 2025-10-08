package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class hi implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsNetStatUI f151643d;

    public hi(SettingsNetStatUI settingsNetStatUI) {
        this.f151643d = settingsNetStatUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SettingsNetStatUI.f151179g;
        SettingsNetStatUI settingsNetStatUI = this.f151643d;
        AppCompatActivity context = settingsNetStatUI.getContext();
        tw4.e1.u(context, js4.m.b(context, R.string.j02), js4.m.b(context, R.string.j03), new ii(settingsNetStatUI), new ji(settingsNetStatUI), R.color.ch);
        return true;
    }
}
