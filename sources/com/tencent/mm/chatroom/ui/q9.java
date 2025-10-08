package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class q9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f61490d;

    public q9(s9 s9Var) {
        this.f61490d = s9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SeeRoomMemberUI$ChatroomMemberAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "onItemClick %s%s", view, view.getTag());
        if (view.getTag() != null) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            SeeRoomMemberUI seeRoomMemberUI = this.f61490d.f61527m;
            ((j9) seeRoomMemberUI.f61013y).onItemClick(seeRoomMemberUI.f60996e, view, iIntValue, iIntValue);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomMemberUI$ChatroomMemberAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
