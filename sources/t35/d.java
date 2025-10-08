package t35;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.chatroom.ui.RoomAccessVerifyApplicationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f360662d;

    /* renamed from: e */
    public final /* synthetic */ u35.b f360663e;

    public d(f fVar, u35.b bVar) {
        this.f360662d = fVar;
        this.f360663e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/ChatRoomInviteTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nm.i iVar = (nm.i) n0.c(nm.i.class);
        f fVar = this.f360662d;
        Activity activityG = fVar.f360670e.g();
        String strV = fVar.f360670e.v();
        ((nm.j) iVar).getClass();
        Intent intent = new Intent(activityG, (Class<?>) RoomAccessVerifyApplicationUI.class);
        intent.putExtra("intent_chatroom_username", strV);
        intent.putExtra("intent_from_chattingui", true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activityG, arrayList2.toArray(), "com/tencent/mm/chatroom/plugin/PluginChatroomUI", "gotoRoomAccessVerifyApplicationUI", "(Landroid/content/Context;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activityG, "com/tencent/mm/chatroom/plugin/PluginChatroomUI", "gotoRoomAccessVerifyApplicationUI", "(Landroid/content/Context;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f360663e.f369713e = 1;
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/ChatRoomInviteTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
