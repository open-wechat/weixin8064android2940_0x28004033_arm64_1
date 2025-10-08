package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import wq4.ni6;

/* loaded from: classes4.dex */
public class qk implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f151939d;

    public qk(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f151939d = settingsSearchAuthUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        SettingsSearchAuthUI settingsSearchAuthUI = this.f151939d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        try {
            ni6 item = settingsSearchAuthUI.f151233o.getItem(i16);
            if (item != null) {
                settingsSearchAuthUI.f151240v = i16;
                Intent intent = new Intent(settingsSearchAuthUI, (Class<?>) SettingsDelAuthUI.class);
                intent.putExtra("key_user_auth_app", item.toByteArray());
                settingsSearchAuthUI.startActivityForResult(intent, 1000);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsSearchAuthUI", e16, "", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
