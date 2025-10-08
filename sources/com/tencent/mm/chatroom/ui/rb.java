package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class rb implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectedMemberChattingRecordUI f61504d;

    public rb(SelectedMemberChattingRecordUI selectedMemberChattingRecordUI) {
        this.f61504d = selectedMemberChattingRecordUI;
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
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectedMemberChattingRecordUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SelectedMemberChattingRecordUI selectedMemberChattingRecordUI = this.f61504d;
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) selectedMemberChattingRecordUI.f61062h.getItem(i16);
        if (i8Var != null) {
            long msgId = i8Var.getMsgId();
            selectedMemberChattingRecordUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectedMemberChattingRecordUI", "[goToChattingUI] msgLocalId:%s", Long.valueOf(msgId));
            oq4.l.u(selectedMemberChattingRecordUI, ".ui.chatting.ChattingUI", new Intent().putExtra("Chat_User", selectedMemberChattingRecordUI.f61063i).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", msgId), null);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectedMemberChattingRecordUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
