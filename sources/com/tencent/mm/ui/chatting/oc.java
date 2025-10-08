package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class oc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f189817d;

    public oc(TextPreviewUI textPreviewUI) {
        this.f189817d = textPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextPreviewUI textPreviewUI = this.f189817d;
        Intent intent = new Intent(textPreviewUI, (Class<?>) WebViewUI.class);
        intent.putExtra("rawUrl", nt0.s9.t(textPreviewUI.f186704v));
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        TextPreviewUI textPreviewUI2 = this.f189817d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(textPreviewUI2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/TextPreviewUI$11", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        textPreviewUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(textPreviewUI2, "com/tencent/mm/ui/chatting/TextPreviewUI$11", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
