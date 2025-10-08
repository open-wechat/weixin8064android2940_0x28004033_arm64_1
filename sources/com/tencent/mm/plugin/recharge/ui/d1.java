package com.tencent.mm.plugin.recharge.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.w1;

/* loaded from: classes9.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f145934d;

    public d1(RechargeUI rechargeUI) {
        this.f145934d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RechargeUI rechargeUI = this.f145934d;
        if (!x8.K0(rechargeUI.f145918u.f169797o.f169807m)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", rechargeUI.f145918u.f169797o.f169807m);
            intent.putExtra("geta8key_username", w1.s());
            oq4.l.j(rechargeUI, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
