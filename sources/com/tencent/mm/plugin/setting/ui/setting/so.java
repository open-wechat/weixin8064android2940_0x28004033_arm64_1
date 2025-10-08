package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class so implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f152020d;

    public so(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f152020d = unfamiliarContactDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f152020d;
        CheckBox checkBox = (CheckBox) unfamiliarContactDetailUI.f151356p.findViewById(R.id.btf);
        checkBox.setChecked(!checkBox.isChecked());
        if (checkBox.isChecked()) {
            for (int i16 = 0; i16 < unfamiliarContactDetailUI.f151361u.size(); i16++) {
                unfamiliarContactDetailUI.f151362v.add(Integer.valueOf(i16));
            }
        } else {
            unfamiliarContactDetailUI.f151362v.clear();
        }
        if (unfamiliarContactDetailUI.f151362v.size() > 0) {
            unfamiliarContactDetailUI.f151355o.setEnabled(true);
            unfamiliarContactDetailUI.f151354n.setEnabled(true);
        } else {
            unfamiliarContactDetailUI.f151355o.setEnabled(false);
            unfamiliarContactDetailUI.f151354n.setEnabled(false);
        }
        unfamiliarContactDetailUI.f151351h.post(new ro(this));
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
