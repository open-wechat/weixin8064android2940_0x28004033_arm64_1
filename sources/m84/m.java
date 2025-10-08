package m84;

import android.view.View;
import com.tencent.mm.plugin.ting.playapp.chatroom.TingChatRoomFloatBallView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TingChatRoomFloatBallView f303576d;

    public m(TingChatRoomFloatBallView tingChatRoomFloatBallView) {
        this.f303576d = tingChatRoomFloatBallView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/playapp/chatroom/TingChatRoomFloatBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f303576d.f164746e;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ting/playapp/chatroom/TingChatRoomFloatBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
