package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class zc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ long f188406d;

    /* renamed from: e */
    public final /* synthetic */ cd f188407e;

    public zc(cd cdVar, long j16) {
        this.f188407e = cdVar;
        this.f188406d = j16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cd cdVar = this.f188407e;
        cdVar.f187177h = 2;
        cdVar.f187184r = false;
        hx4.l0 l0Var = (hx4.l0) cdVar.f186947d.f315255c.a(hx4.l0.class);
        cdVar.f186947d.v();
        l0Var.getClass();
        String strV = cdVar.f186947d.v();
        long j16 = this.f188406d;
        ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cdVar.f186947d.f315255c.a(hx4.w.class))).O0(strV, j16, false, true, false, 0, false, hy4.m.ACTION_POSITION);
        cdVar.m0(true);
        ArrayList arrayList2 = cdVar.f187185s;
        if (arrayList2 != null) {
            long j17 = this.f188406d;
            if (arrayList2.contains(Long.valueOf(j17))) {
                cdVar.f187185s.remove(Long.valueOf(j17));
                cdVar.k0(true, false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
