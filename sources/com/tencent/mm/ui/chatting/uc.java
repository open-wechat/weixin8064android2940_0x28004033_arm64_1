package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class uc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f190235d;

    public uc(TextPreviewUI textPreviewUI) {
        this.f190235d = textPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.chatting.manager.z.a(this.f190235d.f186704v, view.getContext(), new Runnable() { // from class: com.tencent.mm.ui.chatting.uc$$a
            @Override // java.lang.Runnable
            public final void run() {
                TextPreviewUI textPreviewUI = this.f190236d.f190235d;
                if (textPreviewUI.f186704v != null) {
                    TextPreviewUI.L6(textPreviewUI, textPreviewUI.getContext(), textPreviewUI.f186692g.toString());
                }
            }
        });
        ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
