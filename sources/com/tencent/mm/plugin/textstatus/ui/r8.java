package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164298d;

    public r8(TextStatusEditActivity textStatusEditActivity) {
        this.f164298d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$initSmileyPanel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusEditActivity textStatusEditActivity = this.f164298d;
        if (textStatusEditActivity.N1 == j7.f164084e) {
            EmojiPanelInputComponent emojiPanelInputComponent = textStatusEditActivity.f163640f;
            if (emojiPanelInputComponent != null && emojiPanelInputComponent.getVisibility() == 0) {
                EmojiPanelInputComponent emojiPanelInputComponent2 = textStatusEditActivity.f163640f;
                if (emojiPanelInputComponent2 != null) {
                    emojiPanelInputComponent2.setVisibility(4);
                }
                textStatusEditActivity.C2(false, 0);
                textStatusEditActivity.hideVKB();
            } else {
                textStatusEditActivity.showVKB();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$initSmileyPanel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
