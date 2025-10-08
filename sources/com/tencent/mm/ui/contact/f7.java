package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f193775d;

    public f7(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f193775d = onlyChatContactMgrUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/OnlyChatContactMgrUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = OnlyChatContactMgrUI.f193576v;
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f193775d;
        onlyChatContactMgrUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) onlyChatContactMgrUI, 1, true);
        i1Var.f198461i = new p6(onlyChatContactMgrUI);
        i1Var.q(onlyChatContactMgrUI.getString(R.string.f45858eg), 17, is4.a.b(onlyChatContactMgrUI, 14));
        i1Var.f198469q = new q6(onlyChatContactMgrUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
