package lu2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300737d;

    public y0(x xVar) {
        this.f300737d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f300737d.v(view);
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
