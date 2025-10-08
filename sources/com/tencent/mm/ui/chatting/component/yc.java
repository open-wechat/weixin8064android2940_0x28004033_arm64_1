package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class yc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f188374d;

    /* renamed from: e */
    public final /* synthetic */ cd f188375e;

    public yc(cd cdVar, int i16) {
        this.f188375e = cdVar;
        this.f188374d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cd cdVar = this.f188375e;
        cdVar.f187177h = 2;
        cdVar.f187184r = false;
        hx4.l0 l0Var = (hx4.l0) cdVar.f186947d.f315255c.a(hx4.l0.class);
        cdVar.f186947d.v();
        l0Var.getClass();
        cd.i0(cdVar, this.f188374d);
        cdVar.q0();
        cdVar.n0();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
