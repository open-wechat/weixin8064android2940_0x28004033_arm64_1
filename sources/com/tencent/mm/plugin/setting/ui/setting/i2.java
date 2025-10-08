package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151653d;

    public i2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151653d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$updateNewFriendData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rg0.j1.u().d().w(143618, 0);
        oq4.l.j(this.f151653d.getContext(), "subapp", ".ui.friend.FMessageConversationUI", new Intent(), null);
        ((rd5.t0) rd5.t0.f344539d).g(new c1(1L));
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$updateNewFriendData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
