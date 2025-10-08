package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ba implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193687d;

    public ba(SelectContactUI selectContactUI) {
        this.f193687d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[1];
        SelectContactUI selectContactUI = this.f193687d;
        String str = selectContactUI.f193625u1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "click selectRecordMsgBt %s", objArr);
        selectContactUI.hideVKB();
        Intent intentPutExtra = new Intent().putExtra("Chat_User", selectContactUI.f193625u1).putExtra("finish_direct", true).putExtra("key_record_msg_select", true).putExtra("key_record_select_min_msg_id", selectContactUI.f193631y1).putExtra("key_record_select_msg_num", selectContactUI.f193626v1);
        ArrayList<String> arrayList2 = selectContactUI.f193629x1;
        if (arrayList2 != null) {
            intentPutExtra.putStringArrayListExtra("key_record_selected_msg_list", arrayList2);
        }
        oq4.l.v(selectContactUI, ".ui.chatting.ChattingUI", intentPutExtra, 6);
        cp3.a.a().f205209a.f57441f = 1;
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
