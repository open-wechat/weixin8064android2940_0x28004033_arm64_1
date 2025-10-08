package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151686d;

    public j0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151686d = colorfulChatroomQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/ColorfulChatroomQRCodeUI$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yp3.d.a(yp3.d.f438354a, 13, 99, null, null, 12, null);
        ColorfulChatroomQRCodeUI.L6(this.f151686d);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/ColorfulChatroomQRCodeUI$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
