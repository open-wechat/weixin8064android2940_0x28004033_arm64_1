package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSystemPermissionUI f151617d;

    public gm(SettingsSystemPermissionUI settingsSystemPermissionUI) {
        this.f151617d = settingsSystemPermissionUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f151617d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
        userPrivacySettingClientReportStruct.f58602d = 101L;
        userPrivacySettingClientReportStruct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
