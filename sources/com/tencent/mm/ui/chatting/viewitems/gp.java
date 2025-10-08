package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class gp implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191131a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ iq f191132b;

    public gp(nx4.c cVar, iq iqVar) {
        this.f191131a = cVar;
        this.f191132b = iqVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.h0
    public void a(SpannableString spannableString) {
        this.f191132b.S = spannableString;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.h0
    public void b(View view) {
        nx4.c cVar = this.f191131a;
        Intent intent = new Intent(cVar.g(), (Class<?>) TextPreviewUI.class);
        intent.addFlags(67108864);
        iq iqVar = (iq) view.getTag();
        if (iqVar != null) {
            intent.putExtra("Chat_Msg_Id", iqVar.f180291a.getMsgId());
            intent.putExtra("Chat_User", iqVar.f180291a.V0());
            intent.putExtra("key_chat_from", view.getContext().getClass().getName());
            intent.putExtra("key_chat_text", ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) cVar.f315255c.a(hx4.z1.class))).l0(iqVar.f180291a, false));
            dq.a(iqVar.f180291a, 1, 0);
        }
        intent.putExtra("is_group_chat", cVar.B());
        Activity activityG = cVar.g();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase$6", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase$6", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(view.getContext());
    }
}
