package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f194252d;

    public u0(ChatroomContactUI chatroomContactUI) {
        this.f194252d = chatroomContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ChatroomContactUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ListView listView = this.f194252d.f193409e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(listView);
        Object obj = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI$12", "onClick", "(Landroid/view/View;)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList2.get(0));
        ie0.a.f(obj, "com/tencent/mm/ui/contact/ChatroomContactUI$12", "onClick", "(Landroid/view/View;)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        ie0.a.h(this, "com/tencent/mm/ui/contact/ChatroomContactUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
