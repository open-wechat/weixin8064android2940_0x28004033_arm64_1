package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f61642d;

    public z(a0 a0Var) {
        this.f61642d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ChatroomInfoUI$25$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = view instanceof CheckBox;
        a0 a0Var = this.f61642d;
        if (z16) {
            a0Var.f61082b.f60766h = ((CheckBox) view).isChecked();
        }
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) a0Var.f61082b.f60767i).h("room_clear_chatting_history");
        if (preferenceH instanceof RoomClearHistoryPreference) {
            ((RoomClearHistoryPreference) preferenceH).K = !a0Var.f61082b.f60766h;
        }
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) a0Var.f61082b.f60767i).h("room_del_quit");
        if (preferenceH2 instanceof RoomButtonPreference) {
            ((RoomButtonPreference) preferenceH2).V = !a0Var.f61082b.f60766h;
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ChatroomInfoUI$25$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
