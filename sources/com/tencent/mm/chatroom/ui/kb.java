package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class kb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mb f61346d;

    public kb(mb mbVar) {
        this.f61346d = mbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ob obVar = (ob) view.getTag();
        SelectServiceNotifySenderUI selectServiceNotifySenderUI = this.f61346d.f61396n;
        int i16 = obVar.f61445e;
        view.getId();
        selectServiceNotifySenderUI.f61049f.clearFocus();
        com.tencent.mm.sdk.platformtools.x8.s0(view);
        List list = selectServiceNotifySenderUI.f61052i.f61393h;
        if (list == null || list.size() < i16) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Integer.valueOf(list != null ? list.size() : 0);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectServiceNotifySenderUI", "user should not be null. position:%d, size:%d", objArr);
        } else {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", "notifymessage");
            intent.putExtra("key_notify_message_real_username", ((nb) list.get(i16)).f61422b);
            intent.putExtra("finish_direct", true);
            intent.putExtra("chat_from_scene", 6);
            oq4.l.u(selectServiceNotifySenderUI.getContext(), ".ui.chatting.ChattingUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
