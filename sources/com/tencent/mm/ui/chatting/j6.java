package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t6 f189644d;

    public j6(t6 t6Var) {
        this.f189644d = t6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        new Intent().putExtra("composeType", 1);
        oq4.l.h(this.f189644d.f190178b, "qqmail", ".ui.ComposeUI");
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
