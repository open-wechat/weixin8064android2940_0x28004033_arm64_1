package um;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f374196d;

    public l0(w0 w0Var) {
        this.f374196d = w0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/uic/SelectWxChatRoomAddMemberUIC$onCreate$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w0 w0Var = this.f374196d;
        m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "click selectRecordMsgBt %s", w0Var.I3());
        w0Var.E3();
        Intent intentPutExtra = new Intent().putExtra("Chat_User", w0Var.I3()).putExtra("finish_direct", true).putExtra("key_record_msg_select", true).putExtra("key_record_select_min_msg_id", w0Var.f374230h).putExtra("key_record_select_msg_num", w0Var.f374227e);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        ArrayList<String> arrayList2 = w0Var.f374229g;
        if (arrayList2 != null) {
            intentPutExtra.putStringArrayListExtra("key_record_selected_msg_list", arrayList2);
        }
        oq4.l.v(w0Var.getActivity(), ".ui.chatting.ChattingUI", intentPutExtra, 10001);
        cp3.a.a().f205209a.f57441f = 1;
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/uic/SelectWxChatRoomAddMemberUIC$onCreate$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
