package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.viewitems.pi;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ob implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f195067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifyConversationUI f195068e;

    public ob(ServiceNotifyConversationUI serviceNotifyConversationUI, String str) {
        this.f195068e = serviceNotifyConversationUI;
        this.f195067d = str;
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
        ie0.a.b("com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ServiceNotifyConversationUI serviceNotifyConversationUI = this.f195068e;
        serviceNotifyConversationUI.f194497h = (com.tencent.mm.storage.p3) serviceNotifyConversationUI.f194496g.getItem(i16);
        serviceNotifyConversationUI.f194500n = serviceNotifyConversationUI.f194497h.l1();
        com.tencent.mm.storage.p3 p3Var = serviceNotifyConversationUI.f194497h;
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServiceNotifyConversationUI", "user should not be null. position:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(serviceNotifyConversationUI.f194496g.getCount()));
            serviceNotifyConversationUI.f194496g.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        Intent intent = new Intent(serviceNotifyConversationUI, (Class<?>) ChattingUI.class);
        if (pz4.l0.f331997a.a()) {
            String string = view.getTag() instanceof n2 ? ((n2) view.getTag()).f194986c.getText().toString() : null;
            if (TextUtils.isEmpty(string)) {
                string = w55.j.b(p3Var.l1(), p3Var.j(), view.getContext());
            }
            intent.putExtra("key_notify_message_title", string);
        }
        intent.putExtra("Chat_User", com.tencent.mm.sdk.platformtools.x8.K0(p3Var.Z0()) ? p3Var.l1() : p3Var.Z0());
        intent.putExtra("key_notify_message_real_username", p3Var.l1());
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", serviceNotifyConversationUI.f194497h.g1());
        intent.putExtra("biz_click_item_position", i16 + 1);
        intent.putExtra("KOpenArticleSceneFromScene", 92);
        intent.putExtra("specific_chat_from_scene", 6);
        intent.putExtra("service_notify_session_id", this.f195067d);
        ServiceNotifyConversationUI serviceNotifyConversationUI2 = this.f195068e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(serviceNotifyConversationUI2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$9", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        serviceNotifyConversationUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(serviceNotifyConversationUI2, "com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$9", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        serviceNotifyConversationUI.f194496g.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21825, 5, p3Var.l1(), Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, null, 0, 0, 0, Integer.valueOf(pi.c(p3Var.l1())), pz4.o0.f332003b);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/ServiceNotifyConversationUI$9", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
