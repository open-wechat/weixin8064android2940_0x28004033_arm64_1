package com.tencent.mm.plugin.record.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class t1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146261d;

    public t1(RecordMsgImageUI recordMsgImageUI) {
        this.f146261d = recordMsgImageUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgImageUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tb0.p0 p0Var = (tb0.p0) bv4.n0.c(tb0.p0.class);
        RecordMsgImageUI recordMsgImageUI = this.f146261d;
        ((sb0.e) p0Var).aa(recordMsgImageUI.getContext(), 6, 1, recordMsgImageUI.N6());
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgImageUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
