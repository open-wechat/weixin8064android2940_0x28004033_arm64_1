package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class e0 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ AllRemindMsgUI f195422a;

    public e0(AllRemindMsgUI allRemindMsgUI) {
        this.f195422a = allRemindMsgUI;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        AllRemindMsgUI allRemindMsgUI = this.f195422a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.AllRemindMsgUI", "[onChanged] size:%s", Integer.valueOf(allRemindMsgUI.f184980h.getItemCount()));
        if (allRemindMsgUI.f184980h.getItemCount() == 0) {
            View view = allRemindMsgUI.f184979g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/AllRemindMsgUI$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/AllRemindMsgUI$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            allRemindMsgUI.f184977e.setVisibility(8);
            return;
        }
        View view2 = allRemindMsgUI.f184979g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/AllRemindMsgUI$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/AllRemindMsgUI$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        allRemindMsgUI.f184977e.setVisibility(0);
    }
}
