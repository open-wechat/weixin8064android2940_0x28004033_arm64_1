package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class i4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingDarkMode f151654d;

    public i4(SettingDarkMode settingDarkMode) {
        this.f151654d = settingDarkMode;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws JSONException, IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SettingDarkMode settingDarkMode = this.f151654d;
        String str = settingDarkMode.f150831r ? "dark_mode" : "normal_mode";
        ft4.f stateCenter = settingDarkMode.getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new tp3.y("select_view_dark_mode", str));
        }
        ft4.f stateCenter2 = settingDarkMode.getStateCenter();
        if (stateCenter2 != null) {
            stateCenter2.v(new tp3.s());
        }
        boolean z16 = settingDarkMode.f150832s;
        if ((!z16 || settingDarkMode.f150824h == z16) && (z16 || settingDarkMode.f150823g == settingDarkMode.f150831r)) {
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_follow_system", settingDarkMode.f150832s);
            com.tencent.mm.ui.oj.u0();
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode", settingDarkMode.f150831r);
            if (settingDarkMode.f150832s) {
                com.tencent.mm.ui.vd.e(2, settingDarkMode.getTaskId());
            } else {
                com.tencent.mm.ui.vd.e(settingDarkMode.f150831r ? 1 : 0, settingDarkMode.getTaskId());
            }
            settingDarkMode.N6();
            settingDarkMode.finish();
        } else {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingDarkMode.getContext());
            r1Var.g(settingDarkMode.getContext().getResources().getString(R.string.ij6));
            r1Var.a(true);
            r1Var.b(new j4(settingDarkMode));
            r1Var.o();
        }
        return true;
    }
}
