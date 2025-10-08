package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197088d;

    public d9(ShowImageUI showImageUI) {
        this.f197088d = showImageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ShowImageUI showImageUI = this.f197088d;
        if (itemId == 2) {
            int i17 = ShowImageUI.f196944u;
            showImageUI.N6();
            return;
        }
        if (itemId != 4) {
            return;
        }
        int i18 = ShowImageUI.f196944u;
        long longExtra = showImageUI.getIntent().getLongExtra("key_message_id", -1L);
        String stringExtra = showImageUI.getIntent().getStringExtra("key_message_talker");
        Intent intent = new Intent();
        intent.setClassName(showImageUI, "com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI");
        intent.putExtra("Retr_Msg_Id", longExtra);
        intent.putExtra("Retr_MsgTalker", stringExtra);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(showImageUI, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowImageUI", "doSendMsgToDevice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        showImageUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(showImageUI, "com/tencent/mm/ui/tools/ShowImageUI", "doSendMsgToDevice", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
