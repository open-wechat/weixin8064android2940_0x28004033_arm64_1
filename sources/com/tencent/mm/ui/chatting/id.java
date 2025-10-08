package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class id implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f189635d;

    public id(TextPreviewUI textPreviewUI) {
        this.f189635d = textPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextPreviewUI textPreviewUI = this.f189635d;
        r55.t tVar = textPreviewUI.f186695m;
        if (tVar == null) {
            textPreviewUI.finish();
        } else if (tVar.H && tVar.I) {
            textPreviewUI.finish();
        } else {
            TextPreviewUI.O6(textPreviewUI);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
