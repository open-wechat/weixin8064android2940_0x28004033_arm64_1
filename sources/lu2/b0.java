package lu2;

import android.view.View;
import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import dl.d2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300612d;

    public b0(x xVar) {
        this.f300612d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null && (view.getTag() instanceof Integer)) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue == this.f300612d.X) {
                ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
            d2 d2Var = chatRoomLocateInfoEvent.f51385g;
            d2Var.f212546a = iIntValue;
            d2Var.f212549d = true;
            chatRoomLocateInfoEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
