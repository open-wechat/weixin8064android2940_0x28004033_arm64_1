package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f173830d;

    public a3(SDKOAuthWechatUI sDKOAuthWechatUI) {
        this.f173830d = sDKOAuthWechatUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI$initMyView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f173830d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI$initMyView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
