package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.d45;

/* loaded from: classes6.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d45 f174804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f174805e;

    public j2(SDKOAuthUI sDKOAuthUI, d45 d45Var) {
        this.f174805e = sDKOAuthUI;
        this.f174804d = d45Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "showQRCodeOauthExceptionConfirm, continue login", null);
        SDKOAuthUI sDKOAuthUI = this.f174805e;
        View view2 = sDKOAuthUI.f173672q;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        sDKOAuthUI.V6(0, 0, "", com.tencent.mm.plugin.webview.model.f3.c(this.f174804d));
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
