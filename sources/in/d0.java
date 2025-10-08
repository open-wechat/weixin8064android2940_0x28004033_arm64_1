package in;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hl.n0 f271141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kz4.a f271142e;

    public d0(hl.n0 n0Var, kz4.a aVar) {
        this.f271141d = n0Var;
        this.f271142e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingTextForwardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f271141d.f262810a.getContext();
        Intent intent = new Intent();
        intent.putExtra("key_chat_from", context.getClass().getName());
        kz4.a aVar = this.f271142e;
        intent.putExtra("key_chat_text", aVar.k());
        intent.putExtra("Chat_Msg_Id", aVar.getLong(aVar.f25376d + 0));
        intent.putExtra("Chat_User", aVar.getString(aVar.f25376d + 1));
        intent.putExtra("key_chat_preview_hide_toolbar", true);
        intent.putExtra("is_group_chat", d3.E4(aVar.getString(aVar.f25376d + 1)));
        oq4.l.u(context, ".ui.chatting.TextPreviewUI", intent, null);
        tw4.f.h(context);
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingTextForwardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
