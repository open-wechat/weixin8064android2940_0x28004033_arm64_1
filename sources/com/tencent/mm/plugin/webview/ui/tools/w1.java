package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthOtherUI f176814d;

    public w1(SDKOAuthOtherUI sDKOAuthOtherUI) {
        this.f176814d = sDKOAuthOtherUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vk4.b bVar = vk4.b.INSTANCE;
        SDKOAuthOtherUI sDKOAuthOtherUI = this.f176814d;
        bVar.a(sDKOAuthOtherUI.f173646h, sDKOAuthOtherUI.f173651p, 0, sDKOAuthOtherUI.f173654s, 4, 1, 0);
        sDKOAuthOtherUI.f173643e.d(-2, sDKOAuthOtherUI.f173656u, sDKOAuthOtherUI.f173658w, sDKOAuthOtherUI.f173660y, sDKOAuthOtherUI.f173657v);
        sDKOAuthOtherUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
