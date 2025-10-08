package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public class a4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ManagerRoomByWeworkUI f61087d;

    public a4(ManagerRoomByWeworkUI managerRoomByWeworkUI) {
        this.f61087d = managerRoomByWeworkUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        km.d0 d0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "click use", null);
        ManagerRoomByWeworkUI managerRoomByWeworkUI = this.f61087d;
        if (managerRoomByWeworkUI.f60867f == 3) {
            StringBuilder sb6 = new StringBuilder();
            managerRoomByWeworkUI.P6(null, false);
            managerRoomByWeworkUI.f60874p = 0;
            managerRoomByWeworkUI.f60875q = 0;
            for (Map.Entry entry : managerRoomByWeworkUI.f60872n.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    managerRoomByWeworkUI.f60875q++;
                    sb6.append((String) entry.getKey());
                    sb6.append(",");
                    if (((ArrayList) managerRoomByWeworkUI.f60869h).contains(entry.getKey())) {
                        String str = (String) entry.getKey();
                        String str2 = managerRoomByWeworkUI.f60868g;
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        d0Var = new km.d0(str, str2, 1);
                    } else {
                        String str3 = (String) entry.getKey();
                        String str4 = managerRoomByWeworkUI.f60868g;
                        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        if (str4 == null) {
                            str4 = "";
                        }
                        d0Var = new km.d0(str3, str4, 2);
                    }
                    managerRoomByWeworkUI.f60873o.put((String) entry.getKey(), Boolean.FALSE);
                    rg0.j1.d().g(d0Var);
                }
            }
            managerRoomByWeworkUI.M6(1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "doUpgradeAssociateChatRooms() :%s", sb6);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManagerRoomByWeworkUI", "doUpgradeAssociateChatRoom() roomId:%s", managerRoomByWeworkUI.f60866e);
            String str5 = managerRoomByWeworkUI.f60866e;
            String str6 = managerRoomByWeworkUI.f60868g;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            km.d0 d0Var2 = new km.d0(str5, str6 != null ? str6 : "", 0);
            rg0.j1.d().g(d0Var2);
            managerRoomByWeworkUI.P6(d0Var2, true);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
