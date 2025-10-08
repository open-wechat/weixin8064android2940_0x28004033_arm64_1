package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f151408d;

    public b4(SelfQRCodeUI selfQRCodeUI) {
        this.f151408d = selfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rg0.j1.u().d().w(143618, 0);
        SelfQRCodeUI selfQRCodeUI = this.f151408d;
        oq4.l.j(selfQRCodeUI.getContext(), "subapp", ".ui.friend.FMessageConversationUI", new Intent(), null);
        ((rd5.t0) rd5.t0.f344539d).g(new t3(selfQRCodeUI, 1L));
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
