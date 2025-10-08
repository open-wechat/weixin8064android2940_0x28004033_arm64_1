package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ub implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSelectConversationUI f194262d;

    public ub(SnsSelectConversationUI snsSelectConversationUI) {
        this.f194262d = snsSelectConversationUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SnsSelectConversationUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsSelectConversationUI.P;
        this.f194262d.o7();
        ie0.a.h(this, "com/tencent/mm/ui/contact/SnsSelectConversationUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
