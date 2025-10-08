package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.fy5;

/* loaded from: classes7.dex */
public class fl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f151575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsSnsPrivacyUI f151576e;

    public fl(SettingsSnsPrivacyUI settingsSnsPrivacyUI, LinearLayout linearLayout) {
        this.f151576e = settingsSnsPrivacyUI;
        this.f151575d = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = 0;
        while (true) {
            LinearLayout linearLayout = this.f151575d;
            if (i16 >= linearLayout.getChildCount()) {
                break;
            }
            TextView textView = (TextView) linearLayout.getChildAt(i16);
            if (R.id.f43513ob5 != textView.getId()) {
                textView.setContentDescription(((Object) textView.getText()) + textView.getContext().getString(R.string.f45816db));
                textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_off, 0, 0, 0);
            }
            i16++;
        }
        TextView textView2 = (TextView) view;
        textView2.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
        textView2.setContentDescription(((Object) textView2.getText()) + textView2.getContext().getString(R.string.d_));
        fy5 fy5Var = new fy5();
        cw3.f0 f0VarC = cw3.q0.c();
        SettingsSnsPrivacyUI settingsSnsPrivacyUI = this.f151576e;
        if (f0VarC != null) {
            fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(settingsSnsPrivacyUI.f151264m);
        }
        if (fy5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsSnsPrivacyUI", "userinfo is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Integer) view.getTag()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSnsPrivacyUI", "settings_silence_update_mode choice: %d", Integer.valueOf(iIntValue));
        if (iIntValue == 0) {
            if (settingsSnsPrivacyUI.f151272u == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14090, 4);
            }
            settingsSnsPrivacyUI.f151266o = false;
            settingsSnsPrivacyUI.f151267p = true;
            settingsSnsPrivacyUI.f151269r = false;
            settingsSnsPrivacyUI.f151268q = true;
        } else if (iIntValue == 1) {
            if (settingsSnsPrivacyUI.f151272u == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14090, 5);
            }
            settingsSnsPrivacyUI.f151266o = true;
            settingsSnsPrivacyUI.f151267p = false;
            settingsSnsPrivacyUI.f151269r = false;
            settingsSnsPrivacyUI.f151268q = true;
        } else if (iIntValue == 3) {
            settingsSnsPrivacyUI.f151266o = false;
            settingsSnsPrivacyUI.f151267p = false;
            settingsSnsPrivacyUI.f151269r = true;
            settingsSnsPrivacyUI.f151268q = true;
        } else {
            if (settingsSnsPrivacyUI.f151272u == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14090, 6);
            }
            settingsSnsPrivacyUI.f151266o = false;
            settingsSnsPrivacyUI.f151267p = false;
            settingsSnsPrivacyUI.f151269r = false;
            settingsSnsPrivacyUI.f151268q = true;
        }
        if (cw3.q0.c() != null) {
            ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).v2(settingsSnsPrivacyUI.f151264m, settingsSnsPrivacyUI.f151266o, settingsSnsPrivacyUI.f151267p, settingsSnsPrivacyUI.f151268q, settingsSnsPrivacyUI.f151269r);
        }
        if (cw3.q0.c() != null) {
            fy5 fy5VarE1 = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).e1(settingsSnsPrivacyUI.f151264m, settingsSnsPrivacyUI.f151266o, settingsSnsPrivacyUI.f151267p, settingsSnsPrivacyUI.f151268q, settingsSnsPrivacyUI.f151269r);
            if (fy5VarE1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsSnsPrivacyUI", "userinfo in null !", null);
                ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(51, fy5VarE1));
            }
        }
        view.post(new el(this));
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
