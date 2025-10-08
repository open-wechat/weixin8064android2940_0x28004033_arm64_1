package com.tencent.mm.plugin.record.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146154d;

    public d1(RecordMsgFileUI recordMsgFileUI) {
        this.f146154d = recordMsgFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgFileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = eo.i.b();
        RecordMsgFileUI recordMsgFileUI = this.f146154d;
        if (!zB) {
            tw4.e1.i(recordMsgFileUI.getContext(), R.string.cbp, R.string.yv);
            ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        oh3.g2.O(recordMsgFileUI.f146080w, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, true);
        recordMsgFileUI.E = true;
        recordMsgFileUI.M6();
        recordMsgFileUI.S6(7, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
