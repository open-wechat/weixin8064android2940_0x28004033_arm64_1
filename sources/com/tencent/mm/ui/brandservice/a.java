package com.tencent.mm.ui.brandservice;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes7.dex */
public class a implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceNotifyUI f186424d;

    public a(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186424d = brandServiceNotifyUI;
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
        ie0.a.b("com/tencent/mm/ui/brandservice/BrandServiceNotifyUI$11", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        BrandServiceNotifyUI brandServiceNotifyUI = this.f186424d;
        brandServiceNotifyUI.f186409h = (p3) brandServiceNotifyUI.f186408g.getItem(i16);
        brandServiceNotifyUI.f186414p = brandServiceNotifyUI.f186409h.l1();
        p3 p3Var = brandServiceNotifyUI.f186409h;
        if (p3Var == null) {
            m2.e("MicroMsg.BrandServiceConversationUI", "user should not be null. position:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(brandServiceNotifyUI.f186408g.getCount()));
            brandServiceNotifyUI.f186408g.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/ui/brandservice/BrandServiceNotifyUI$11", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        Intent intent = new Intent(brandServiceNotifyUI, (Class<?>) ChattingUI.class);
        intent.putExtra("Chat_User", p3Var.l1());
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", brandServiceNotifyUI.f186409h.g1());
        intent.putExtra("biz_click_item_position", i16 + 1);
        intent.putExtra("KOpenArticleSceneFromScene", 287);
        intent.putExtra("specific_chat_from_scene", 14);
        BrandServiceNotifyUI brandServiceNotifyUI2 = this.f186424d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(brandServiceNotifyUI2, arrayList2.toArray(), "com/tencent/mm/ui/brandservice/BrandServiceNotifyUI$11", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        brandServiceNotifyUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(brandServiceNotifyUI2, "com/tencent/mm/ui/brandservice/BrandServiceNotifyUI$11", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        l lVar = brandServiceNotifyUI.f186408g;
        lVar.getClass();
        lVar.x(p3Var, ((q3) n8.b().s()).L(p3Var), i16, true, view);
        ie0.a.h(this, "com/tencent/mm/ui/brandservice/BrandServiceNotifyUI$11", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
