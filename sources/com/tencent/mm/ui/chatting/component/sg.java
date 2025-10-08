package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class sg implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ tg f188087d;

    public sg(tg tgVar) {
        this.f188087d = tgVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/SearchComponent$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        tg tgVar = this.f188087d;
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) tgVar.f188153s.getItem(i16);
        if (i8Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(i8Var.V0())) {
            tgVar.k0();
            e5 e5Var = (e5) ((hx4.x) tgVar.f186947d.f315255c.a(hx4.x.class));
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class));
            if (kVar.S0(p53.k1.a(i8Var))) {
                e5Var.f187305e.c(kVar.G0());
                e5Var.f187305e.setVisibility(0);
                e5Var.f187306f.b();
            }
            if (!tgVar.f188149o) {
                tgVar.f188149o = true;
                ((ChattingUIFragment) tgVar.f186947d.f315266n).M0(true);
                ((ChattingUIFragment) tgVar.f186947d.f315265m).f186640t.setTranscriptMode(0);
            }
            ((ChattingUIFragment) tgVar.f186947d.f315266n).A.setIsTopShowAll(false);
            ((ChattingUIFragment) tgVar.f186947d.f315266n).N0(false);
            ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) tgVar.f186947d.f315255c.a(hx4.w.class))).O0(i8Var.V0(), i8Var.getMsgId(), false, false, false, 0, false, hy4.m.ACTION_POSITION);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/SearchComponent$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
