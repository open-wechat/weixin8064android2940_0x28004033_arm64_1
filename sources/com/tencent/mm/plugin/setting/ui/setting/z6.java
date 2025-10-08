package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class z6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LinearLayout f152255d;

    /* renamed from: e */
    public final /* synthetic */ int f152256e;

    /* renamed from: f */
    public final /* synthetic */ SettingsAboutSystemUI f152257f;

    public z6(SettingsAboutSystemUI settingsAboutSystemUI, LinearLayout linearLayout, int i16) {
        this.f152257f = settingsAboutSystemUI;
        this.f152255d = linearLayout;
        this.f152256e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = 0;
        while (true) {
            LinearLayout linearLayout = this.f152255d;
            if (i16 >= linearLayout.getChildCount()) {
                break;
            }
            TextView textView = (TextView) linearLayout.getChildAt(i16);
            if (R.id.ob5 != textView.getId()) {
                textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_off, 0, 0, 0);
            }
            i16++;
        }
        ((TextView) view).setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
        int iIntValue = ((Integer) view.getTag()).intValue();
        int i17 = this.f152256e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutSystemUI", "choice: %d, %d", Integer.valueOf(i17), Integer.valueOf(iIntValue));
        if (i17 == iIntValue) {
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            view.post(new y6(this, iIntValue));
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
