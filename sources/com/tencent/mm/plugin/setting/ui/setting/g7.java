package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAliasResultUI f151602d;

    public g7(SettingsAliasResultUI settingsAliasResultUI) {
        this.f151602d = settingsAliasResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAliasResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsAliasResultUI settingsAliasResultUI = this.f151602d;
        Intent intent = new Intent(settingsAliasResultUI.getContext(), (Class<?>) RegByMobileSetPwdUI.class);
        intent.putExtra("kintent_hint", settingsAliasResultUI.getString(R.string.hx7));
        settingsAliasResultUI.startActivityForResult(intent, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAliasResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
