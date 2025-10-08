package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f61570d;

    public v1(w1 w1Var) {
        this.f61570d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/DelChatroomMemberUI$DelChatroomMemberAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        w1 w1Var = this.f61570d;
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) w1Var.getItem(iIntValue);
        DelChatroomMemberUI delChatroomMemberUI = w1Var.f61593e;
        String string = delChatroomMemberUI.f60810q ? delChatroomMemberUI.getString(R.string.i4f, w1Var.a(d3Var)) : delChatroomMemberUI.getString(R.string.i4e, w1Var.a(d3Var));
        DelChatroomMemberUI delChatroomMemberUI2 = w1Var.f61593e;
        String string2 = delChatroomMemberUI2.f60810q ? delChatroomMemberUI2.getString(R.string.i4n) : delChatroomMemberUI2.getString(R.string.i4m);
        DelChatroomMemberUI delChatroomMemberUI3 = w1Var.f61593e;
        tw4.e1.B(delChatroomMemberUI3, string, null, string2, delChatroomMemberUI3.getString(R.string.sg), true, new t1(this, d3Var), new u1(this, d3Var));
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/DelChatroomMemberUI$DelChatroomMemberAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
