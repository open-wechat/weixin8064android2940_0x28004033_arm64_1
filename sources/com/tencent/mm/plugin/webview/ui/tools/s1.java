package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthGetA8KeyUI f176683d;

    public s1(SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI) {
        this.f176683d = sDKOAuthGetA8KeyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthGetA8KeyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SDKOAuthGetA8KeyUI.f173635o;
        SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI = this.f176683d;
        sDKOAuthGetA8KeyUI.L6();
        sDKOAuthGetA8KeyUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthGetA8KeyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
