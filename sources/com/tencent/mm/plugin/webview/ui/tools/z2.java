package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f177503d;

    public z2(SDKOAuthWechatUI sDKOAuthWechatUI) {
        this.f177503d = sDKOAuthWechatUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI$initMyView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SDKOAuthWechatUI sDKOAuthWechatUI = this.f177503d;
        Bundle extras = sDKOAuthWechatUI.getIntent().getExtras();
        Intent intentPutExtras = extras != null ? new Intent().putExtras(extras) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthWechatUI", "click agree!", null);
        oq4.l.j(sDKOAuthWechatUI, "webview", ".ui.tools.SDKOAuthUI", intentPutExtras, null);
        sDKOAuthWechatUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI$initMyView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
