package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import wq4.pw2;

/* loaded from: classes9.dex */
public class x6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f152179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutSystemUI f152180e;

    public x6(SettingsAboutSystemUI settingsAboutSystemUI, LinearLayout linearLayout) {
        this.f152180e = settingsAboutSystemUI;
        this.f152179d = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = 0;
        while (true) {
            LinearLayout linearLayout = this.f152179d;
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
        int iIntValue = ((Integer) rg0.j1.u().d().l(7, 0)).intValue();
        int iIntValue2 = ((Integer) view.getTag()).intValue();
        if ((iIntValue2 == 0) == ((iIntValue & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0)) {
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = iIntValue2 == 0;
        int i17 = z16 ? iIntValue & (-16777217) : iIntValue | TPMediaCodecProfileLevel.HEVCMainTierLevel62;
        int i18 = z16 ? 2 : 1;
        rg0.j1.u().d().w(7, Integer.valueOf(i17));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 35;
        pw2Var.f407715e = i18;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        ((com.tencent.mm.app.f7) hp3.g.a()).Ca();
        view.post(new w6(this));
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
