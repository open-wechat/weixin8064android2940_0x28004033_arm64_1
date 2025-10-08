package uw0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgDetailUI f376377d;

    public r(SubscribeMsgDetailUI subscribeMsgDetailUI) {
        this.f376377d = subscribeMsgDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        SubscribeMsgDetailUI subscribeMsgDetailUI = this.f376377d;
        intent.putExtra("Chat_User", subscribeMsgDetailUI.f67742i);
        intent.putExtra("key_biz_half_screen_chat_style", true);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("key_template_msg_username", subscribeMsgDetailUI.f67742i);
        intent.putExtra("key_template_history_msg", true);
        intent.putExtra("finish_direct", true);
        intent.putExtra("key_template_msg_id", subscribeMsgDetailUI.f67743m);
        oq4.l.u(subscribeMsgDetailUI, "com.tencent.mm.ui.chatting.BizHalfScreenChattingUI", intent, null);
        rw0.e.d(4, subscribeMsgDetailUI.f67744n);
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
