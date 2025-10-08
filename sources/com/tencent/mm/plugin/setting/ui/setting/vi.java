package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class vi implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f152121d;

    public vi(SettingsNotificationUI settingsNotificationUI) {
        this.f152121d = settingsNotificationUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        if (g4Var.z()) {
            tw4.h4 h4Var = (tw4.h4) g4Var.a(1, R.string.f48841m50);
            int color = this.f152121d.getContext().getResources().getColor(R.color.f35461ch);
            h4Var.f367663s = R.string.f48841m50;
            h4Var.f367657m = color;
        }
    }
}
