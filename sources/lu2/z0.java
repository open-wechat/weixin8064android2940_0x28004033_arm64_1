package lu2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes9.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300740d;

    public z0(x xVar) {
        this.f300740d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f300740d;
        if (xVar.D.getTag() instanceof bu2.j) {
            bu2.j jVar = (bu2.j) xVar.D.getTag();
            m2.j("GameChatRoom.GameChatItemVH", "retry send msg, cliMsgId:%s", jVar.f18054d);
            xVar.D.setVisibility(8);
            xVar.C.setVisibility(0);
            j1.d().g(new eu2.t(jVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
