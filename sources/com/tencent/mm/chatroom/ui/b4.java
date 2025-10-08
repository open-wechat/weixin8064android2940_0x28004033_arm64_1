package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ManagerRoomByWeworkUI f61113d;

    public b4(ManagerRoomByWeworkUI managerRoomByWeworkUI) {
        this.f61113d = managerRoomByWeworkUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "select_group_ll click", null);
        ManagerRoomByWeworkUI managerRoomByWeworkUI = this.f61113d;
        managerRoomByWeworkUI.I = 1;
        if (managerRoomByWeworkUI.G.f61233h == 5) {
            tw4.u7.makeText(managerRoomByWeworkUI, R.string.k4w, 0).show();
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(managerRoomByWeworkUI, "com.tencent.mm.ui.contact.GroupCardSelectUI");
        intent.putExtra("grou_order_by_conversation_time", true);
        intent.putExtra("group_select_type", true);
        intent.putExtra("group_select_need_result", true);
        intent.putExtra("group_select_only_need_self_owner", true);
        intent.putExtra("group_select_filter_associate_chat_room", true);
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it = ((ArrayList) managerRoomByWeworkUI.f60870i).iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.tencent.mm.storage.d3) it.next()).h1());
        }
        intent.putStringArrayListExtra("group_select_block_chatroom", arrayList2);
        intent.putExtra("group_select_chatroom_max_num", nt0.s1.q());
        managerRoomByWeworkUI.startActivityForResult(intent, 0);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
