package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import com.tencent.mm.ui.base.MMHorList;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileAffectedUserView f94084d;

    public q3(ExdeviceProfileAffectedUserView exdeviceProfileAffectedUserView) {
        this.f94084d = exdeviceProfileAffectedUserView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileAffectedUserView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String strS = nt0.w1.s();
        if (strS != null) {
            ExdeviceProfileAffectedUserView exdeviceProfileAffectedUserView = this.f94084d;
            if (strS.equals(exdeviceProfileAffectedUserView.f93754d)) {
                MMHorList mMHorList = exdeviceProfileAffectedUserView.f93756f;
                mMHorList.setVisibility(mMHorList.getVisibility() == 0 ? 8 : 0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileAffectedUserView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
