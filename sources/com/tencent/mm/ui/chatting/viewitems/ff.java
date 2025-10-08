package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class ff implements h0 {

    /* renamed from: a */
    public final /* synthetic */ nx4.c f191028a;

    /* renamed from: b */
    public final /* synthetic */ CharSequence f191029b;

    public ff(nx4.c cVar, CharSequence charSequence) {
        this.f191028a = cVar;
        this.f191029b = charSequence;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.h0
    public void a(SpannableString spannableString) {
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.h0
    public void b(View view) {
        nx4.c cVar = this.f191028a;
        Intent intent = new Intent(cVar.g(), (Class<?>) TextPreviewUI.class);
        intent.addFlags(67108864);
        gt gtVar = (gt) view.getTag();
        if (gtVar != null) {
            intent.putExtra("Chat_Msg_Id", gtVar.f180291a.getMsgId());
            intent.putExtra("Chat_User", gtVar.f180291a.V0());
            intent.putExtra("key_chat_from", view.getContext().getClass().getName());
            intent.putExtra("key_chat_text", this.f191029b);
        }
        intent.putExtra("is_group_chat", cVar.B());
        Activity activityG = cVar.g();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(view.getContext());
    }
}
