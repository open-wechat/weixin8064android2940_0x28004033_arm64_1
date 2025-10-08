package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c6 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151441d;

    public c6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f151441d = settingsAboutMicroMsgUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f151441d;
        com.tencent.mm.sdk.platformtools.b0.e(settingsAboutMicroMsgUI.getString(R.string.cu_));
        tw4.u7.i(settingsAboutMicroMsgUI, settingsAboutMicroMsgUI.getString(R.string.iow), R.drawable.icon_toast_ok);
        ie0.a.i(true, this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
