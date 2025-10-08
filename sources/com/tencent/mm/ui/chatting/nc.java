package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class nc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f189800d;

    public nc(TextPreviewUI textPreviewUI) {
        this.f189800d = textPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextPreviewUI textPreviewUI = this.f189800d;
        r55.t tVar = textPreviewUI.f186695m;
        if (tVar != null) {
            if (!tVar.H || !tVar.I) {
                TextPreviewUI.O6(textPreviewUI);
            } else {
                if (textPreviewUI.D) {
                    textPreviewUI.D = false;
                    ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                textPreviewUI.finish();
            }
        } else {
            if (textPreviewUI.D) {
                textPreviewUI.D = false;
                ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            textPreviewUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
