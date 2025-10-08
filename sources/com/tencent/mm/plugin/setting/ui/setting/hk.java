package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.fy5;

/* loaded from: classes7.dex */
public class hk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f151644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsPrivacyUI f151645e;

    public hk(SettingsPrivacyUI settingsPrivacyUI, LinearLayout linearLayout) {
        this.f151645e = settingsPrivacyUI;
        this.f151644d = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = 0;
        while (true) {
            LinearLayout linearLayout = this.f151644d;
            if (i16 >= linearLayout.getChildCount()) {
                break;
            }
            TextView textView = (TextView) linearLayout.getChildAt(i16);
            if (R.id.f43513ob5 != textView.getId()) {
                textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_off, 0, 0, 0);
            }
            i16++;
        }
        ((TextView) view).setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
        fy5 fy5Var = new fy5();
        cw3.f0 f0VarC = cw3.q0.c();
        SettingsPrivacyUI settingsPrivacyUI = this.f151645e;
        if (f0VarC != null) {
            fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(settingsPrivacyUI.f151209n);
        }
        if (fy5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingPrivacy", "userinfo is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Integer) view.getTag()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingPrivacy", "settings_silence_update_mode choice: %d", Integer.valueOf(iIntValue));
        if (iIntValue == 0) {
            if (settingsPrivacyUI.f151218w == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14090, 4);
            }
            settingsPrivacyUI.f151211p = false;
            settingsPrivacyUI.f151212q = true;
            settingsPrivacyUI.f151214s = false;
            settingsPrivacyUI.f151213r = true;
        } else if (iIntValue == 1) {
            if (settingsPrivacyUI.f151218w == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14090, 5);
            }
            settingsPrivacyUI.f151211p = true;
            settingsPrivacyUI.f151212q = false;
            settingsPrivacyUI.f151214s = false;
            settingsPrivacyUI.f151213r = true;
        } else if (iIntValue == 3) {
            settingsPrivacyUI.f151211p = false;
            settingsPrivacyUI.f151212q = false;
            settingsPrivacyUI.f151214s = true;
            settingsPrivacyUI.f151213r = true;
        } else {
            if (settingsPrivacyUI.f151218w == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14090, 6);
            }
            settingsPrivacyUI.f151211p = false;
            settingsPrivacyUI.f151212q = false;
            settingsPrivacyUI.f151214s = false;
            settingsPrivacyUI.f151213r = true;
        }
        if (cw3.q0.c() != null) {
            ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).v2(settingsPrivacyUI.f151209n, settingsPrivacyUI.f151211p, settingsPrivacyUI.f151212q, settingsPrivacyUI.f151213r, settingsPrivacyUI.f151214s);
        }
        if (cw3.q0.c() != null) {
            fy5 fy5VarE1 = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).e1(settingsPrivacyUI.f151209n, settingsPrivacyUI.f151211p, settingsPrivacyUI.f151212q, settingsPrivacyUI.f151213r, settingsPrivacyUI.f151214s);
            if (fy5VarE1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingPrivacy", "userinfo in null !", null);
                ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(51, fy5VarE1));
            }
        }
        view.post(new gk(this));
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
