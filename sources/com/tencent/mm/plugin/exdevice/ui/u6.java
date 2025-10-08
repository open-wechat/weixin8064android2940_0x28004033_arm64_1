package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class u6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankListHeaderView f94148d;

    public u6(ExdeviceRankListHeaderView exdeviceRankListHeaderView) {
        this.f94148d = exdeviceRankListHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankListHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceRankListHeaderView exdeviceRankListHeaderView = this.f94148d;
        if (exdeviceRankListHeaderView.f93814m) {
            com.tencent.mm.sdk.platformtools.x3.l(exdeviceRankListHeaderView.f93813i);
            if (exdeviceRankListHeaderView.f93809e.getVisibility() == 4) {
                exdeviceRankListHeaderView.f93811g.reset();
                exdeviceRankListHeaderView.f93809e.startAnimation(exdeviceRankListHeaderView.f93811g);
            } else {
                exdeviceRankListHeaderView.f93812h.reset();
                exdeviceRankListHeaderView.f93809e.startAnimation(exdeviceRankListHeaderView.f93812h);
            }
        }
        View.OnClickListener onClickListener = exdeviceRankListHeaderView.f93810f;
        if (onClickListener != null) {
            onClickListener.onClick(exdeviceRankListHeaderView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankListHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
