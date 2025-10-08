package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class z6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingSendDataToDeviceForOpenMsgUI f193343d;

    public z6(ChattingSendDataToDeviceForOpenMsgUI chattingSendDataToDeviceForOpenMsgUI) {
        this.f193343d = chattingSendDataToDeviceForOpenMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceForOpenMsgUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f193343d.finish();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceForOpenMsgUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
