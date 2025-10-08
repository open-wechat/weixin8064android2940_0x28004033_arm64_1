package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class m7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189721d;

    public m7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189721d = chattingSendDataToDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f189721d.finish();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
