package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.TranslateMsgStruct;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class xj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kk f188350d;

    public xj(kk kkVar) {
        this.f188350d = kkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$initControllerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk kkVar = this.f188350d;
        androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) ((oh5.n) kkVar.f187680n).getValue()).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        if (kkVar.f187688v > 0) {
            ((n8) ((hx4.k0) kkVar.f186947d.f315255c.a(hx4.k0.class))).f187816e.h0();
            kkVar.f187689w.add(new fk(kkVar));
        } else {
            ((com.tencent.mm.ui.widget.dialog.o3) ((oh5.n) kkVar.f187682p).getValue()).A();
        }
        String strV = kkVar.f186947d.v();
        TranslateMsgStruct translateMsgStruct = new TranslateMsgStruct();
        if (ha4.v.f260367a.length() == 0) {
            string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ha4.v.f260367a = string;
        } else {
            string = ha4.v.f260367a;
        }
        translateMsgStruct.r(string);
        translateMsgStruct.f58429f = 2;
        translateMsgStruct.p("4");
        translateMsgStruct.q(strV);
        translateMsgStruct.k();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$initControllerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
