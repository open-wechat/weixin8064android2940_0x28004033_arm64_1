package com.tencent.mm.ui.chatting.view;

import android.view.View;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h0 f190321d;

    /* renamed from: e */
    public final /* synthetic */ List f190322e;

    /* renamed from: f */
    public final /* synthetic */ WeButton f190323f;

    public a0(h0 h0Var, List list, WeButton weButton) {
        this.f190321d = h0Var;
        this.f190322e = list;
        this.f190323f = weButton;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/view/MMRemindDatePickerRemake$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h0 h0Var = this.f190321d;
        h0Var.f190360n.f56292g = 1L;
        h0Var.e(this.f190322e, this.f190323f, 1, 10);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/view/MMRemindDatePickerRemake$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
