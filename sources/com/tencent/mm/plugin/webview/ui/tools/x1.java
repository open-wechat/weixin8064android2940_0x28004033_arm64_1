package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthOtherUI f177467d;

    public x1(SDKOAuthOtherUI sDKOAuthOtherUI, int i16, int i17) {
        this.f177467d = sDKOAuthOtherUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vk4.b bVar = vk4.b.INSTANCE;
        SDKOAuthOtherUI sDKOAuthOtherUI = this.f177467d;
        bVar.a(sDKOAuthOtherUI.f173646h, sDKOAuthOtherUI.f173651p, 1, sDKOAuthOtherUI.f173654s, 4, 1, 0);
        sDKOAuthOtherUI.K6(true);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
