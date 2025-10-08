package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineNewMsgUI f89167d;

    public w3(BizTimeLineNewMsgUI bizTimeLineNewMsgUI) {
        this.f89167d = bizTimeLineNewMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizTimeLineNewMsgUI bizTimeLineNewMsgUI = this.f89167d;
        bizTimeLineNewMsgUI.f88649g.setOnClickListener(null);
        k3 k3Var = bizTimeLineNewMsgUI.f88655p;
        k3Var.f88748n = true;
        k3Var.d(k3Var.getCount() - 1);
        bizTimeLineNewMsgUI.f88650h.setVisibility(0);
        bizTimeLineNewMsgUI.f88651i.setText(bizTimeLineNewMsgUI.getString(R.string.ald));
        bizTimeLineNewMsgUI.f88649g.setBackgroundColor(bizTimeLineNewMsgUI.getResources().getColor(R.color.ew));
        View view2 = bizTimeLineNewMsgUI.f88652m;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgUI$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgUI$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
