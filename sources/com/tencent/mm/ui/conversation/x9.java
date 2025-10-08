package com.tencent.mm.ui.conversation;

import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class x9 implements com.tencent.mm.ui.q9 {

    /* renamed from: a */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195300a;

    public x9(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f195300a = openImKefuServiceConversationFmUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f195300a;
        y8 y8Var = openImKefuServiceConversationFmUI.f194482g;
        if ((y8Var != null ? y8Var.getCount() : 0) <= 0) {
            TextView textView = openImKefuServiceConversationFmUI.f194480e;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ListView listView = openImKefuServiceConversationFmUI.f194481f;
            if (listView == null) {
                return;
            }
            listView.setVisibility(8);
            return;
        }
        TextView textView2 = openImKefuServiceConversationFmUI.f194480e;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ListView listView2 = openImKefuServiceConversationFmUI.f194481f;
        if (listView2 == null) {
            return;
        }
        listView2.setVisibility(0);
    }
}
