package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class e4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f61214d;

    public e4(f4 f4Var) {
        this.f61214d = f4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$ChatroomAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) view.getTag();
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManagerRoomByWeworkUI", "click:contact is nul", null);
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$ChatroomAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f4 f4Var = this.f61214d;
        Boolean bool = (Boolean) f4Var.f61232g.get(d3Var.h1());
        if (!bool.booleanValue() && f4Var.f61233h == 5) {
            tw4.u7.makeText(f4Var.f61229d, R.string.k4w, 0).show();
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$ChatroomAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f4Var.f61232g.put(d3Var.h1(), Boolean.valueOf(bool.booleanValue() ? false : true));
        if (bool.booleanValue()) {
            f4Var.f61233h--;
            if (f4Var.f61231f.contains(d3Var.h1())) {
                f4Var.f61235m--;
            } else {
                f4Var.f61236n--;
            }
        } else {
            f4Var.f61233h++;
            if (f4Var.f61231f.contains(d3Var.h1())) {
                f4Var.f61235m++;
            } else {
                f4Var.f61236n++;
            }
        }
        f4Var.notifyDataSetChanged();
        h4 h4Var = f4Var.f61234i;
        if (h4Var != null) {
            c4 c4Var = (c4) h4Var;
            c4Var.getClass();
            int i16 = ManagerRoomByWeworkUI.f60865J;
            c4Var.f61165a.Q6();
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$ChatroomAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
