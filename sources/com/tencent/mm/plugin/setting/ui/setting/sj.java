package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsPersonalInfoPreviewUI f152014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f152015e;

    public sj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI, TextView textView) {
        this.f152014d = settingsPersonalInfoPreviewUI;
        this.f152015e = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        int i16 = SettingsPersonalInfoPreviewUI.f151190h;
        Object value = ((oh5.n) this.f152014d.f151191e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        intent.putExtra("rawUrl", (String) value);
        intent.putExtra("show_feedback", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", false);
        oq4.l.j(this.f152015e.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
        userPrivacySettingClientReportStruct.f58602d = 151L;
        userPrivacySettingClientReportStruct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
