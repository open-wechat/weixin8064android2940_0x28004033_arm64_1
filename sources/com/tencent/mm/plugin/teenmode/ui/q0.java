package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianMsgUI f163203d;

    public q0(BindGuardianMsgUI bindGuardianMsgUI) {
        this.f163203d = bindGuardianMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/BindGuardianMsgUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BindGuardianMsgUI.f162916r;
        BindGuardianMsgUI bindGuardianMsgUI = this.f163203d;
        bindGuardianMsgUI.getClass();
        if (bindGuardianMsgUI != null) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://help.wechat.com/cgi-bin/newreadtemplate?t=help_center/feedback_form&plat=&Channel=TeenExpired");
            if (!com.tencent.mm.sdk.platformtools.a3.q() || !rg0.j1.a()) {
                intent.putExtra("neverGetA8Key", true);
            }
            oq4.l.j(bindGuardianMsgUI, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/BindGuardianMsgUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
