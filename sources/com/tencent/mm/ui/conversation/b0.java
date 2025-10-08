package com.tencent.mm.ui.conversation;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f194549d;

    public b0(BaseConversationUI baseConversationUI) {
        this.f194549d = baseConversationUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/BaseConversationUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseConversationUI baseConversationUI = this.f194549d;
        if (baseConversationUI.isAnimating) {
            ie0.a.h(this, "com/tencent/mm/ui/conversation/BaseConversationUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.l(baseConversationUI.startChattingRunnable);
        baseConversationUI.finish();
        ie0.a.h(this, "com/tencent/mm/ui/conversation/BaseConversationUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
