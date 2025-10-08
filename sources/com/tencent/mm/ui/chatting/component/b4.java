package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e5 f187031d;

    public b4(e5 e5Var) {
        this.f187031d = e5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChattingMoreComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e5 e5Var = this.f187031d;
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class));
        if (kVar.G0() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingMoreBtnBarHelper", "ignore click del btn, selected items count is 0", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            Activity activityG = e5Var.f186947d.g();
            tw4.e1.A(activityG, activityG.getString(R.string.bav), "", activityG.getString(R.string.boo), activityG.getString(R.string.sg), new a4(this, kVar, activityG), null, R.color.ch);
            ix4.f0.f274998a.b(e5Var.k0(), "del", e5Var.f186947d.v());
            ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
