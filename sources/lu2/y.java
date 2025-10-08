package lu2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f300736d;

    public y(z zVar) {
        this.f300736d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f300736d.f300739e.f300668a.v(view);
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
