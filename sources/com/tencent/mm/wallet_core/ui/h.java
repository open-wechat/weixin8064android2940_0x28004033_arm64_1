package com.tencent.mm.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditHintView f200830d;

    public h(EditHintView editHintView) {
        this.f200830d = editHintView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/EditHintView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditHintView editHintView = this.f200830d;
        if (editHintView.A == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.add(2, 1);
            editHintView.B = calendar.get(1);
            editHintView.C = calendar.get(2);
            editHintView.A = new y45.a1(editHintView.getContext(), 3, new g(this), editHintView.B, editHintView.C, calendar.get(5), calendar.getTimeInMillis());
        }
        editHintView.A.show();
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/EditHintView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
