package com.tencent.mm.ui.chatting;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class f2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooterCustom f188518d;

    public f2(ChatFooterCustom chatFooterCustom) {
        this.f188518d = chatFooterCustom;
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
        ie0.a.b("com/tencent/mm/ui/chatting/ChatFooterCustom$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ChatFooterCustom chatFooterCustom = this.f188518d;
        chatFooterCustom.onClick(view);
        if (com.tencent.mm.storage.d3.G3(chatFooterCustom.f186551r)) {
            HashMap map = new HashMap();
            map.put("chat_name", chatFooterCustom.f186551r);
            map.put("enter_type", Integer.valueOf(bw.f0.a(chatFooterCustom.D)));
            map.put("enter_sessionid", chatFooterCustom.C);
            map.put("item_index", Integer.valueOf(i16));
            map.put("view_id", "yuanbao_menu_item");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChatFooterCustom$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
