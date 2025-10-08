package com.tencent.mm.ui.chatting.view;

import android.view.View;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h0 f190330d;

    /* renamed from: e */
    public final /* synthetic */ List f190331e;

    /* renamed from: f */
    public final /* synthetic */ WeButton f190332f;

    public c0(h0 h0Var, List list, WeButton weButton) {
        this.f190330d = h0Var;
        this.f190331e = list;
        this.f190332f = weButton;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/view/MMRemindDatePickerRemake$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h0 h0Var = this.f190330d;
        h0Var.f190360n.f56292g = 3L;
        h0Var.e(this.f190331e, this.f190332f, 1, 3);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/view/MMRemindDatePickerRemake$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
