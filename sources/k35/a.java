package k35;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f286079d;

    public a(f fVar) {
        this.f286079d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/createchatroom/CreateChatroomSelectContactBottomMenuUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f286079d;
        String stringExtra = fVar.getIntent().getStringExtra("key_create_chatroom_from_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        m2.j("MicroMsg.CreateChatroomSelectContactBottomMenuUIC", "click selectRecordMsgBt %s", stringExtra);
        fVar.E3();
        Intent intent = new Intent();
        String stringExtra2 = fVar.getIntent().getStringExtra("key_create_chatroom_from_username");
        Intent intentPutExtra = intent.putExtra("Chat_User", stringExtra2 != null ? stringExtra2 : "").putExtra("finish_direct", true).putExtra("key_record_msg_select", true).putExtra("key_record_select_min_msg_id", fVar.f286087s).putExtra("key_record_select_msg_num", fVar.f286084p);
        o.f(intentPutExtra, "putExtra(...)");
        ArrayList<String> arrayList2 = fVar.f286086r;
        if (arrayList2 != null) {
            intentPutExtra.putStringArrayListExtra("key_record_selected_msg_list", arrayList2);
        }
        l.v(fVar.getActivity(), ".ui.chatting.ChattingUI", intentPutExtra, 1000001001);
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/createchatroom/CreateChatroomSelectContactBottomMenuUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
