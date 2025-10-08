package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.view.View;
import gf5.vc0;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146135d;

    public b1(RecordMsgFileUI recordMsgFileUI) {
        this.f146135d = recordMsgFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgFileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecordMsgFileUI recordMsgFileUI = this.f146135d;
        String strT = oh3.g2.t(recordMsgFileUI.f146080w, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, 1);
        new Intent().setAction("android.intent.action.VIEW");
        if (4 == recordMsgFileUI.K6()) {
            recordMsgFileUI.D = false;
            recordMsgFileUI.R6();
        } else {
            recordMsgFileUI.getClass();
            if (!vz1.o1.l0(vc0.TingScene_ChatHistory, recordMsgFileUI.f146080w, strT)) {
                ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).fa(recordMsgFileUI, strT, recordMsgFileUI.f146080w.K, 5);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
