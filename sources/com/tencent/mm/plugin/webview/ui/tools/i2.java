package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f174775d;

    public i2(SDKOAuthUI sDKOAuthUI) {
        this.f174775d = sDKOAuthUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "showQRCodeOauthExceptionConfirm, cancel login", null);
        int i16 = SDKOAuthUI.K;
        SDKOAuthUI sDKOAuthUI = this.f174775d;
        sDKOAuthUI.L6(-4);
        sDKOAuthUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
