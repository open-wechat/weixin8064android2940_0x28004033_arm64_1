package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class no implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ UnfamiliarContactDetailUI f151859d;

    public no(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f151859d = unfamiliarContactDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f151859d;
        tw4.e1.K(unfamiliarContactDetailUI.getContext(), true, unfamiliarContactDetailUI.getContext().getString(R.string.k2t), unfamiliarContactDetailUI.getContext().getString(R.string.bd5), unfamiliarContactDetailUI.getContext().getString(R.string.t0), unfamiliarContactDetailUI.getContext().getString(R.string.sg), new mo(this), null, R.color.ch, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
