package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class yo implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ap f152244d;

    public yo(ap apVar, UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f152244d = apVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$ContactViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        ap apVar = this.f152244d;
        apVar.f151400m.setChecked(!r1.isChecked());
        if (apVar.f151400m.isChecked()) {
            apVar.f151403p.f151362v.add(Integer.valueOf(iIntValue));
        } else {
            apVar.f151403p.f151362v.remove(Integer.valueOf(iIntValue));
        }
        if (apVar.f151403p.f151362v.size() == 0) {
            apVar.f151403p.f151355o.setEnabled(false);
            apVar.f151403p.f151354n.setEnabled(false);
        } else {
            apVar.f151403p.f151355o.setEnabled(true);
            apVar.f151403p.f151354n.setEnabled(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$ContactViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
