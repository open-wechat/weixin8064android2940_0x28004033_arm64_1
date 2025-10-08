package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class of implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qf f187903d;

    public of(qf qfVar) {
        this.f187903d = qfVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/RecordSelectComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qf qfVar = this.f187903d;
        if (!qfVar.f188017m && !qfVar.j0()) {
            cp3.a.a().f205209a.f57443h = qfVar.i0();
        }
        qfVar.f188017m = true;
        hx4.w wVar = (hx4.w) qfVar.f186947d.f315255c.a(hx4.w.class);
        g73.a aVar = (g73.a) view.getTag();
        if (((com.tencent.mm.ui.chatting.adapter.k) wVar).U.contains(aVar)) {
            cp3.a.a().f205213e++;
        } else {
            cp3.a.a().f205212d++;
        }
        if (!((com.tencent.mm.ui.chatting.adapter.k) wVar).S0(aVar)) {
            cp3.a.a().f205210b++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "setOnEditModeItemClickListener msgId:%s", aVar);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/RecordSelectComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
